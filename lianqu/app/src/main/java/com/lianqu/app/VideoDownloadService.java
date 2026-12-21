package com.lianqu.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.provider.MediaStore;
import android.util.Log;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class VideoDownloadService extends Service {
    static final String ACTION_UPDATE = "com.lianqu.app.DOWNLOAD_UPDATE";
    static final String EXTRA_STATUS = "status";
    static final String EXTRA_PROGRESS = "progress";
    static final String EXTRA_BYTES = "bytes";
    static final String EXTRA_TOTAL = "total";
    static final String EXTRA_TITLE = "title";
    static final String EXTRA_MESSAGE = "message";
    static final String EXTRA_URI = "uri";
    static final int STATUS_RUNNING = 1;
    static final int STATUS_SUCCESS = 2;
    static final int STATUS_ERROR = 3;

    private static final String EXTRA_VIDEO_URLS = "video_urls";
    private static final String EXTRA_VIDEO_URL = "video_url";
    private static final String EXTRA_REFERER = "referer";
    private static final String EXTRA_AUTHOR = "author";
    private static final String CHANNEL_ID = "video_downloads";
    private static final int NOTIFICATION_ID = 4101;
    private static final String TAG = "VideoDownload";

    private static volatile boolean running;
    private static volatile Intent lastUpdate;

    private ExecutorService executor;
    private NotificationManager notificationManager;
    private String activeTitle = "";
    private String activeAuthor = "";
    private Uri activeOutput;
    private String savedHint = "已保存到 视频 / 链取";
    private String referer = "https://www.xiaohongshu.com/";

    static void start(Context context, String title, String author, ArrayList<String> urls, String referer) {
        Intent intent = new Intent(context, VideoDownloadService.class);
        intent.putExtra(EXTRA_TITLE, title);
        intent.putExtra(EXTRA_AUTHOR, author);
        intent.putStringArrayListExtra(EXTRA_VIDEO_URLS, urls);
        intent.putExtra(EXTRA_REFERER, referer);
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    static boolean isRunning() {
        return running;
    }

    static Intent getLastUpdate() {
        Intent value = lastUpdate;
        return value == null ? null : new Intent(value);
    }

    @Override
    public void onCreate() {
        super.onCreate();
        executor = Executors.newSingleThreadExecutor();
        notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, getString(R.string.notification_channel), NotificationManager.IMPORTANCE_LOW);
            channel.setDescription("显示视频下载进度和完成状态");
            notificationManager.createNotificationChannel(channel);
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (running) {
            return START_NOT_STICKY;
        }
        ArrayList<String> urls = new ArrayList<>();
        if (intent != null) {
            ArrayList<String> provided = intent.getStringArrayListExtra(EXTRA_VIDEO_URLS);
            if (provided != null) {
                urls.addAll(provided);
            }
            String single = intent.getStringExtra(EXTRA_VIDEO_URL);
            if (single != null && !single.trim().isEmpty()) {
                urls.add(single);
            }
            String providedReferer = intent.getStringExtra(EXTRA_REFERER);
            if (providedReferer != null && !providedReferer.trim().isEmpty()) {
                referer = providedReferer;
            }
            activeTitle = intent.getStringExtra(EXTRA_TITLE);
            String providedAuthor = intent.getStringExtra(EXTRA_AUTHOR);
            activeAuthor = providedAuthor == null ? "" : providedAuthor.trim();
        }
        if (activeTitle == null || activeTitle.trim().isEmpty()) {
            activeTitle = "小红书视频";
        }
        if (urls.isEmpty()) {
            running = false;
            publish(STATUS_ERROR, 0, 0, 0, null, "下载地址为空，请重新解析");
            stopSelf(startId);
            return START_NOT_STICKY;
        }
        running = true;
        savedHint = "已保存到 视频 / 链取";
        startDownloadForeground();
        publish(STATUS_RUNNING, 0, 0, -1, null, "正在连接视频源…");
        final ArrayList<String> tasks = urls;
        final int taskStartId = startId;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                downloadAll(tasks, taskStartId);
            }
        });
        return START_NOT_STICKY;
    }

    private void downloadAll(ArrayList<String> urls, int startId) {
        String lastError = "下载失败，请重新解析后重试";
        for (int index = 0; index < urls.size(); index++) {
            String url = urls.get(index);
            String label = urls.size() > 1 && index > 0
                    ? "正在尝试备用线路 " + (index + 1) + "/" + urls.size() + "…" : "正在连接视频源…";
            publish(STATUS_RUNNING, 0, 0, -1, null, label);
            try {
                saveToMediaStore(url);
                return;
            } catch (DownloadException error) {
                lastError = error.getMessage();
                Log.w(TAG, "Attempt " + (index + 1) + " failed: " + lastError);
                removePartial();
            } catch (SecurityException error) {
                lastError = "没有存储权限，无法保存视频";
                Log.w(TAG, "Storage permission failed", error);
                removePartial();
                break;
            } catch (IOException error) {
                lastError = "网络中断（" + describe(error) + "）";
                Log.w(TAG, "Attempt " + (index + 1) + " io failed", error);
                removePartial();
            } catch (Exception error) {
                lastError = "保存视频时出现问题：" + describe(error);
                Log.w(TAG, "Attempt " + (index + 1) + " unexpected", error);
                removePartial();
            }
        }
        fail(startId, lastError);
    }

    private void saveToMediaStore(String initialUrl) throws IOException, DownloadException {
        String mediaUrl = initialUrl;
        HttpURLConnection connection = null;
        long downloaded = 0;
        try {
            connection = openMedia(mediaUrl);
            int status = connection.getResponseCode();
            if (status == 403 || status == 404 || status == 410) {
                throw new DownloadException("视频地址已失效（HTTP " + status + "），已自动换用备用线路");
            }
            if (status != 200) {
                throw new DownloadException("视频源返回异常（HTTP " + status + "）");
            }
            long total = connection.getContentLengthLong();
            String fileName = makeFileName(activeTitle, activeAuthor);
            Uri outputUri = createOutput(fileName);
            activeOutput = outputUri;
            ContentResolver resolver = getContentResolver();
            OutputStream rawOutput = resolver.openOutputStream(outputUri, "w");
            if (rawOutput == null) {
                throw new DownloadException("无法在系统视频目录创建文件");
            }

            try (InputStream input = connection.getInputStream(); OutputStream output = rawOutput) {
                byte[] buffer = new byte[64 * 1024];
                long lastPublish = 0;
                long lastNotification = 0;
                int count;
                while ((count = input.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                    downloaded += count;
                    long now = System.currentTimeMillis();
                    if (now - lastPublish >= 250) {
                        int progress = total > 0 ? (int) Math.min(1000, downloaded * 1000 / total) : 0;
                        publish(STATUS_RUNNING, progress, downloaded, total, outputUri, "正在保存视频…");
                        lastPublish = now;
                    }
                    if (now - lastNotification >= 1000) {
                        int progress = total > 0 ? (int) Math.min(100, downloaded * 100 / total) : 0;
                        showProgressNotification(progress, total <= 0);
                        lastNotification = now;
                    }
                }
                output.flush();
            }
            if (downloaded <= 0) {
                throw new DownloadException("视频源没有返回内容");
            }
            if (total > 0 && downloaded + 1024 < total) {
                throw new DownloadException("连接提前中断（" + formatSize(downloaded) + "/" + formatSize(total) + "）");
            }
            completeOutput(outputUri, downloaded);
            DownloadRecord record = new DownloadRecord(activeTitle, activeAuthor, fileName,
                    outputUri.toString(), downloaded, System.currentTimeMillis());
            HistoryStore.add(this, record);
            activeOutput = null;
            running = false;
            publish(STATUS_SUCCESS, 1000, downloaded, total, outputUri, savedHint);
            stopForeground(false);
            showFinalNotification(true, "下载完成", displayTitle() + " " + savedHint);
            stopSelf();
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private void fail(int startId, String message) {
        running = false;
        removePartial();
        publish(STATUS_ERROR, 0, 0, -1, null, message);
        stopForeground(false);
        showFinalNotification(false, "下载失败", message);
        stopSelf(startId);
    }

    private void removePartial() {
        Uri uri = activeOutput;
        activeOutput = null;
        if (uri == null) {
            return;
        }
        try {
            getContentResolver().delete(uri, null, null);
        } catch (Exception error) {
            Log.d(TAG, "Unable to remove partial download");
        }
    }

    private HttpURLConnection openMedia(String initialUrl) throws IOException, DownloadException {
        String current = initialUrl;
        for (int redirect = 0; redirect <= 5; redirect++) {
            URL url = new URL(Net.asHttps(current));
            if (!"https".equalsIgnoreCase(url.getProtocol())) {
                throw new DownloadException("视频地址不是安全连接，已停止下载");
            }
            HttpURLConnection connection = Net.open(url.toString(), false, referer);
            int status = connection.getResponseCode();
            if (status >= 300 && status < 400) {
                String location = connection.getHeaderField("Location");
                connection.disconnect();
                if (location == null || location.isEmpty()) {
                    throw new DownloadException("视频源跳转失败（HTTP " + status + "）");
                }
                current = new URL(url, location).toString();
                continue;
            }
            return connection;
        }
        throw new DownloadException("视频源跳转次数过多");
    }

    private Uri createOutput(String fileName) throws DownloadException {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Video.Media.MIME_TYPE, "video/mp4");
        values.put(MediaStore.Video.Media.TITLE, mediaTitle());
        Uri collection;
        if (Build.VERSION.SDK_INT >= 29) {
            values.put(MediaStore.Video.Media.DISPLAY_NAME, fileName);
            values.put(MediaStore.Video.Media.RELATIVE_PATH, Environment.DIRECTORY_MOVIES + "/链取");
            values.put(MediaStore.Video.Media.IS_PENDING, 1);
            collection = MediaStore.Video.Media.getContentUri(MediaStore.VOLUME_EXTERNAL);
        } else {
            File directory = new File(Environment.getExternalStoragePublicDirectory(
                    Environment.DIRECTORY_MOVIES), "链取");
            if (!directory.exists() && !directory.mkdirs()) {
                throw new DownloadException("无法创建视频保存目录");
            }
            File file = new File(directory, fileName);
            values.put(MediaStore.Video.Media.DATA, file.getAbsolutePath());
            collection = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        }
        Uri uri = getContentResolver().insert(collection, values);
        if (uri != null) {
            savedHint = "已保存到 视频 / 链取";
            return uri;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues fallback = new ContentValues();
            fallback.put(MediaStore.Downloads.MIME_TYPE, "video/mp4");
            fallback.put(MediaStore.Downloads.TITLE, mediaTitle());
            fallback.put(MediaStore.Downloads.DISPLAY_NAME, fileName);
            fallback.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/链取");
            fallback.put(MediaStore.Downloads.IS_PENDING, 1);
            Uri downloadUri = getContentResolver().insert(
                    MediaStore.Downloads.EXTERNAL_CONTENT_URI, fallback);
            if (downloadUri != null) {
                savedHint = "已保存到 下载 / 链取";
                return downloadUri;
            }
        }
        throw new DownloadException("无法在系统视频目录中创建文件，请检查存储空间");
    }

    private void completeOutput(Uri uri, long size) {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Video.Media.SIZE, size);
        values.put(MediaStore.Video.Media.DATE_ADDED, System.currentTimeMillis() / 1000);
        if (Build.VERSION.SDK_INT >= 29) {
            values.put(MediaStore.Video.Media.IS_PENDING, 0);
        }
        getContentResolver().update(uri, values, null, null);
    }

    private String mediaTitle() {
        if (activeAuthor.isEmpty()) {
            return activeTitle;
        }
        return activeTitle + " - " + activeAuthor;
    }

    private String displayTitle() {
        if (activeAuthor.isEmpty()) {
            return activeTitle;
        }
        return activeTitle + " @" + activeAuthor;
    }

    private static String sanitizeNamePart(String value) {
        if (value == null) {
            return "";
        }
        String clean = value.replaceAll("\\s+", " ").trim();
        return clean.replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "_").trim();
    }

    private static String makeFileName(String title, String author) {
        String cleanTitle = sanitizeNamePart(title);
        String cleanAuthor = sanitizeNamePart(author);
        while (cleanAuthor.startsWith("@")) {
            cleanAuthor = cleanAuthor.substring(1).trim();
        }
        if (cleanTitle.isEmpty()) {
            cleanTitle = "小红书视频";
        }
        if (cleanTitle.length() > 40) {
            cleanTitle = cleanTitle.substring(0, 40).trim();
        }
        if (cleanAuthor.length() > 20) {
            cleanAuthor = cleanAuthor.substring(0, 20).trim();
        }
        String base = cleanAuthor.isEmpty() ? cleanTitle : cleanTitle + "-" + cleanAuthor;
        if (base.length() > 64) {
            base = base.substring(0, 64).trim();
        }
        return String.format(Locale.US, "%s-%d.mp4", base, System.currentTimeMillis());
    }

    private void startDownloadForeground() {
        Notification notification = buildNotification("正在下载", displayTitle(), 0, true, true);
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC);
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }
    }

    private void showProgressNotification(int progress, boolean indeterminate) {
        notificationManager.notify(NOTIFICATION_ID,
                buildNotification("正在下载视频", displayTitle(), progress, indeterminate, true));
    }

    private void showFinalNotification(boolean success, String title, String message) {
        notificationManager.notify(NOTIFICATION_ID,
                buildNotification(title, message, 0, false, false));
    }

    private Notification buildNotification(String title, String message, int progress,
                                           boolean indeterminate, boolean ongoing) {
        Intent openIntent = new Intent(this, MainActivity.class);
        openIntent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification.Builder builder = Build.VERSION.SDK_INT >= 26
                ? new Notification.Builder(this, CHANNEL_ID) : new Notification.Builder(this);
        builder.setSmallIcon(R.drawable.ic_download)
                .setContentTitle(title)
                .setContentText(message)
                .setContentIntent(pendingIntent)
                .setOnlyAlertOnce(true)
                .setOngoing(ongoing)
                .setAutoCancel(!ongoing)
                .setVisibility(Notification.VISIBILITY_PRIVATE)
                .setCategory(Notification.CATEGORY_PROGRESS);
        if (ongoing) {
            builder.setProgress(100, progress, indeterminate);
        }
        return builder.build();
    }

    private void publish(int status, int progress, long bytes, long total, Uri uri, String message) {
        Intent update = new Intent(ACTION_UPDATE);
        update.setPackage(getPackageName());
        update.putExtra(EXTRA_STATUS, status);
        update.putExtra(EXTRA_PROGRESS, progress);
        update.putExtra(EXTRA_BYTES, bytes);
        update.putExtra(EXTRA_TOTAL, total);
        update.putExtra(EXTRA_TITLE, activeTitle);
        update.putExtra(EXTRA_MESSAGE, message);
        if (uri != null) {
            update.putExtra(EXTRA_URI, uri.toString());
        }
        lastUpdate = update;
        sendBroadcast(update);
    }

    private static String describe(Exception error) {
        String message = error.getMessage();
        if (message == null || message.trim().isEmpty()) {
            return error.getClass().getSimpleName();
        }
        return message.length() > 120 ? message.substring(0, 120) : message;
    }

    private static String formatSize(long bytes) {
        if (bytes <= 0) {
            return "0 MB";
        }
        if (bytes >= 1024 * 1024) {
            return String.format(Locale.US, "%.1f MB", bytes / 1024d / 1024d);
        }
        return Math.max(1, bytes / 1024) + " KB";
    }

    @Override
    public void onDestroy() {
        running = false;
        if (executor != null) {
            executor.shutdownNow();
        }
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private static final class DownloadException extends Exception {
        DownloadException(String message) {
            super(message);
        }
    }
}
