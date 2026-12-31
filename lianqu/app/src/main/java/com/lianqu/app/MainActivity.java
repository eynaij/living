package com.lianqu.app;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class MainActivity extends Activity {
    private static final int REQUEST_STORAGE = 5101;

    private final ExecutorService resolverExecutor = Executors.newSingleThreadExecutor();
    private final ExecutorService imageExecutor = Executors.newSingleThreadExecutor();

    private VideoResolver resolver;

    private ScrollView scrollView;
    private EditText linkInput;
    private Button pasteButton;
    private Button parseButton;
    private Button downloadButton;
    private Button playButton;
    private Button clearHistoryButton;
    private TextView statusText;
    private TextView progressText;
    private ProgressBar progressBar;
    private LinearLayout progressGroup;
    private LinearLayout resultCard;
    private ImageView coverImage;
    private TextView videoTitle;
    private TextView videoMeta;
    private TextView emptyHistoryText;
    private LinearLayout historyContainer;

    private ResolvedVideo currentVideo;
    private Uri completedUri;
    private String lastAutoLink = "";
    private boolean resolving;
    private boolean receiverRegistered;
    private int resolveGeneration;

    private final BroadcastReceiver downloadReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            applyDownloadUpdate(intent);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        resolver = new VideoResolver(this);
        Window window = getWindow();
        window.setStatusBarColor(getColor(R.color.background));
        window.setNavigationBarColor(getColor(R.color.background));
        window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        setContentView(R.layout.activity_main);
        bindViews();
        applySystemInsets();
        bindActions();
        renderHistory();
        handleIncomingIntent(getIntent());
    }

    private void bindViews() {
        scrollView = findViewById(R.id.scrollView);
        linkInput = findViewById(R.id.linkInput);
        pasteButton = findViewById(R.id.pasteButton);
        parseButton = findViewById(R.id.parseButton);
        downloadButton = findViewById(R.id.downloadButton);
        playButton = findViewById(R.id.playButton);
        clearHistoryButton = findViewById(R.id.clearHistoryButton);
        statusText = findViewById(R.id.statusText);
        progressText = findViewById(R.id.progressText);
        progressBar = findViewById(R.id.progressBar);
        progressGroup = findViewById(R.id.progressGroup);
        resultCard = findViewById(R.id.resultCard);
        coverImage = findViewById(R.id.coverImage);
        videoTitle = findViewById(R.id.videoTitle);
        videoMeta = findViewById(R.id.videoMeta);
        emptyHistoryText = findViewById(R.id.emptyHistoryText);
        historyContainer = findViewById(R.id.historyContainer);
        TextView versionText = findViewById(R.id.versionText);
        try {
            versionText.setText("v" + getPackageManager()
                    .getPackageInfo(getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException ignored) {
            // 保留布局中的默认版本号。
        }
    }

    private void applySystemInsets() {
        if (Build.VERSION.SDK_INT >= 35) {
            scrollView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public WindowInsets onApplyWindowInsets(View view, WindowInsets insets) {
                    view.setPadding(0, insets.getSystemWindowInsetTop(), 0,
                            insets.getSystemWindowInsetBottom());
                    return insets;
                }
            });
        }
    }

    private void bindActions() {
        pasteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = readClipboard();
                String link = VideoResolver.extractLink(text);
                if (link == null) {
                    toast("剪贴板中没有小红书或 B站链接");
                    return;
                }
                linkInput.setText(link);
                linkInput.setSelection(linkInput.length());
                lastAutoLink = link;
                toast("链接已粘贴");
            }
        });
        parseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hideKeyboard();
                startResolve(linkInput.getText().toString());
            }
        });
        downloadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                requestDownload();
            }
        });
        statusText.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                if (clipboard == null) {
                    return false;
                }
                clipboard.setPrimaryClip(ClipData.newPlainText("链取提示", statusText.getText()));
                toast("提示内容已复制");
                return true;
            }
        });
        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (completedUri != null) {
                    openVideo(completedUri);
                }
            }
        });
        clearHistoryButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("清空下载记录？")
                        .setMessage("仅清空链取内的记录，不会删除已经保存到手机的视频。")
                        .setNegativeButton("取消", null)
                        .setPositiveButton("清空", (dialog, which) -> {
                            HistoryStore.clear(MainActivity.this);
                            renderHistory();
                            toast("记录已清空，视频文件仍保留");
                        })
                        .show();
            }
        });
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIncomingIntent(intent);
    }

    private void handleIncomingIntent(Intent intent) {
        if (intent == null || !Intent.ACTION_SEND.equals(intent.getAction())) {
            return;
        }
        CharSequence shared = intent.getCharSequenceExtra(Intent.EXTRA_TEXT);
        String link = VideoResolver.extractLink(shared == null ? null : shared.toString());
        intent.setAction(Intent.ACTION_MAIN);
        intent.removeExtra(Intent.EXTRA_TEXT);
        if (link == null) {
            toast("分享内容中没有小红书或 B站链接");
            return;
        }
        linkInput.setText(link);
        lastAutoLink = link;
        startResolve(link);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!resolving && !VideoDownloadService.isRunning()) {
            String link = VideoResolver.extractLink(readClipboard());
            if (link != null && !link.equals(lastAutoLink)) {
                lastAutoLink = link;
                linkInput.setText(link);
                startResolve(link);
            }
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        IntentFilter filter = new IntentFilter(VideoDownloadService.ACTION_UPDATE);
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(downloadReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(downloadReceiver, filter);
        }
        receiverRegistered = true;
        Intent last = VideoDownloadService.getLastUpdate();
        if (last != null && (VideoDownloadService.isRunning() || (!resolving && currentVideo == null))) {
            applyDownloadUpdate(last);
        }
    }

    @Override
    protected void onStop() {
        if (receiverRegistered) {
            unregisterReceiver(downloadReceiver);
            receiverRegistered = false;
        }
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        resolveGeneration++;
        resolverExecutor.shutdownNow();
        imageExecutor.shutdownNow();
        super.onDestroy();
    }

    private void startResolve(String text) {
        if (resolving) {
            return;
        }
        if (VideoDownloadService.isRunning()) {
            toast("当前视频下载完成后即可解析新链接");
            return;
        }
        final String link = VideoResolver.extractLink(text);
        if (link == null) {
            resultCard.setVisibility(View.GONE);
            progressGroup.setVisibility(View.GONE);
            setStatus("没有找到小红书或 B站链接，请重新复制完整分享文字", true);
            return;
        }
        final int generation = ++resolveGeneration;
        resolving = true;
        currentVideo = null;
        completedUri = null;
        resultCard.setVisibility(View.GONE);
        playButton.setVisibility(View.GONE);
        downloadButton.setText("下载并保存到视频目录");
        parseButton.setEnabled(false);
        parseButton.setText("正在解析…");
        pasteButton.setEnabled(false);
        progressGroup.setVisibility(View.VISIBLE);
        progressBar.setIndeterminate(true);
        progressText.setText("···");
        setStatus("正在读取小红书公开页面…", false);

        resolverExecutor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    final ResolvedVideo video = resolver.resolve(link);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (generation == resolveGeneration && !isDestroyed()) {
                                showResolvedVideo(video);
                            }
                        }
                    });
                } catch (final XhsResolver.ResolveException error) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (generation == resolveGeneration && !isDestroyed()) {
                                showResolveError(error.getMessage());
                            }
                        }
                    });
                }
            }
        });
    }

    private void showResolvedVideo(ResolvedVideo video) {
        resolving = false;
        currentVideo = video;
        parseButton.setEnabled(true);
        parseButton.setText("重新解析");
        pasteButton.setEnabled(true);
        progressGroup.setVisibility(View.GONE);
        resultCard.setVisibility(View.VISIBLE);
        videoTitle.setText(video.title);
        videoMeta.setText(buildVideoMeta(video));
        downloadButton.setEnabled(true);
        playButton.setVisibility(View.GONE);
        setStatus("解析成功，视频地址已就绪", false);
        statusText.setTextColor(getColor(R.color.success));
        loadCover(video.coverUrl);
        scrollView.post(new Runnable() {
            @Override
            public void run() {
                scrollView.smoothScrollTo(0, resultCard.getTop());
            }
        });
    }

    private void showResolveError(String message) {
        resolving = false;
        currentVideo = null;
        parseButton.setEnabled(true);
        parseButton.setText("重新解析");
        pasteButton.setEnabled(true);
        progressGroup.setVisibility(View.GONE);
        resultCard.setVisibility(View.GONE);
        setStatus(message, true);
    }

    private String buildVideoMeta(ResolvedVideo video) {
        StringBuilder meta = new StringBuilder();
        if (!video.platform.isEmpty()) {
            meta.append(video.platform).append("  ·  ");
        }
        int shortSide = Math.min(video.width, video.height);
        if (shortSide >= 2160) {
            meta.append("4K 视频");
        } else if (shortSide >= 1080) {
            meta.append("1080P 视频");
        } else if (shortSide >= 720) {
            meta.append("720P 视频");
        } else if (shortSide > 0) {
            meta.append(shortSide).append("P 视频");
        } else {
            meta.append("公开视频");
        }
        if (video.durationMs > 0) {
            long seconds = video.durationMs / 1000;
            meta.append("  ·  ").append(String.format(Locale.US, "%02d:%02d",
                    seconds / 60, seconds % 60));
        }
        if (!video.author.isEmpty()) {
            meta.append("  ·  @").append(video.author);
        }
        if (video.videoUrls.size() > 1) {
            meta.append("  ·  ").append(video.videoUrls.size()).append(" 条备用线路");
        }
        return meta.toString();
    }

    private void loadCover(final String coverUrl) {
        coverImage.setImageBitmap(null);
        if (coverUrl == null || coverUrl.isEmpty()) {
            coverImage.setVisibility(View.GONE);
            return;
        }
        coverImage.setVisibility(View.VISIBLE);
        coverImage.setTag(coverUrl);
        imageExecutor.execute(new Runnable() {
            @Override
            public void run() {
                Bitmap bitmap = null;
                HttpURLConnection connection = null;
                try {
                    connection = Net.open(coverUrl, false);
                    if (connection.getResponseCode() == 200) {
                        bitmap = decodeCover(connection.getInputStream());
                    }
                } catch (Exception ignored) {
                    // 封面加载失败不影响视频下载。
                } finally {
                    if (connection != null) {
                        connection.disconnect();
                    }
                }
                final Bitmap result = bitmap;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (isDestroyed() || !coverUrl.equals(coverImage.getTag())) {
                            return;
                        }
                        if (result != null) {
                            coverImage.setImageBitmap(result);
                        } else {
                            coverImage.setVisibility(View.GONE);
                        }
                    }
                });
            }
        });
    }

    private static Bitmap decodeCover(InputStream input) throws Exception {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int count;
        int total = 0;
        while ((count = input.read(buffer)) != -1) {
            total += count;
            if (total > 10 * 1024 * 1024) {
                return null;
            }
            output.write(buffer, 0, count);
        }
        byte[] bytes = output.toByteArray();
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bytes, 0, bytes.length, bounds);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 1;
        while (bounds.outWidth / options.inSampleSize > 1600
                || bounds.outHeight / options.inSampleSize > 1600) {
            options.inSampleSize *= 2;
        }
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
    }

    private void requestDownload() {
        if (currentVideo == null) {
            return;
        }
        if (VideoDownloadService.isRunning()) {
            toast("已有视频正在下载");
            return;
        }
        if (Build.VERSION.SDK_INT <= 28
                && checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_STORAGE);
            return;
        }
        startDownload();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != REQUEST_STORAGE) {
            return;
        }
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            startDownload();
        } else {
            setStatus("未获得存储权限，暂时无法保存视频", true);
            toast("可在系统设置中允许存储权限后重试");
        }
    }

    private void startDownload() {
        if (currentVideo == null) {
            return;
        }
        completedUri = null;
        playButton.setVisibility(View.GONE);
        downloadButton.setEnabled(false);
        parseButton.setEnabled(false);
        progressGroup.setVisibility(View.VISIBLE);
        progressBar.setIndeterminate(true);
        progressText.setText("0%");
        setStatus("正在启动后台下载…", false);
        try {
            VideoDownloadService.start(this, currentVideo.title, currentVideo.author,
                    currentVideo.videoUrls, currentVideo.referer);
        } catch (RuntimeException error) {
            downloadButton.setEnabled(true);
            parseButton.setEnabled(true);
            progressGroup.setVisibility(View.GONE);
            setStatus("无法启动后台下载，请在应用前台重试", true);
        }
    }

    private void applyDownloadUpdate(Intent intent) {
        int status = intent.getIntExtra(VideoDownloadService.EXTRA_STATUS, 0);
        String message = intent.getStringExtra(VideoDownloadService.EXTRA_MESSAGE);
        if (status == VideoDownloadService.STATUS_RUNNING) {
            long bytes = intent.getLongExtra(VideoDownloadService.EXTRA_BYTES, 0);
            long total = intent.getLongExtra(VideoDownloadService.EXTRA_TOTAL, -1);
            int progress = intent.getIntExtra(VideoDownloadService.EXTRA_PROGRESS, 0);
            progressGroup.setVisibility(View.VISIBLE);
            downloadButton.setEnabled(false);
            parseButton.setEnabled(false);
            progressBar.setIndeterminate(total <= 0);
            if (total > 0) {
                progressBar.setProgress(progress);
                progressText.setText(String.format(Locale.US, "%d%%", progress / 10));
                setStatus(message + "  " + formatSize(bytes) + " / " + formatSize(total), false);
            } else {
                progressText.setText("···");
                setStatus(bytes > 0 ? message + "  " + formatSize(bytes) : message, false);
            }
        } else if (status == VideoDownloadService.STATUS_SUCCESS) {
            progressGroup.setVisibility(View.GONE);
            parseButton.setEnabled(!resolving);
            pasteButton.setEnabled(!resolving);
            downloadButton.setEnabled(currentVideo != null);
            downloadButton.setText("再次下载");
            String uri = intent.getStringExtra(VideoDownloadService.EXTRA_URI);
            completedUri = uri == null ? null : Uri.parse(uri);
            playButton.setVisibility(completedUri != null && resultCard.getVisibility() == View.VISIBLE
                    ? View.VISIBLE : View.GONE);
            setStatus(message, false);
            statusText.setTextColor(getColor(R.color.success));
            renderHistory();
            toast("下载完成，已保存到系统视频目录");
        } else if (status == VideoDownloadService.STATUS_ERROR) {
            progressGroup.setVisibility(View.GONE);
            parseButton.setEnabled(!resolving);
            pasteButton.setEnabled(!resolving);
            downloadButton.setEnabled(currentVideo != null);
            setStatus(message == null ? "下载失败，请重试" : message, true);
            toast(message == null ? "下载失败，请重试" : message);
        }
    }

    private void renderHistory() {
        List<DownloadRecord> records = HistoryStore.list(this);
        historyContainer.removeAllViews();
        emptyHistoryText.setVisibility(records.isEmpty() ? View.VISIBLE : View.GONE);
        clearHistoryButton.setVisibility(records.isEmpty() ? View.GONE : View.VISIBLE);
        LayoutInflater inflater = LayoutInflater.from(this);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA);
        for (final DownloadRecord record : records) {
            View row = inflater.inflate(R.layout.row_history, historyContainer, false);
            TextView title = row.findViewById(R.id.historyTitle);
            TextView meta = row.findViewById(R.id.historyMeta);
            Button open = row.findViewById(R.id.historyOpen);
            title.setText(record.title);
            String authorPart = record.author == null || record.author.isEmpty()
                    ? "" : "  ·  @" + record.author;
            meta.setText(formatSize(record.size) + authorPart + "  ·  "
                    + dateFormat.format(new Date(record.downloadedAt)));
            open.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openVideo(Uri.parse(record.uri));
                }
            });
            historyContainer.addView(row);
        }
    }

    private void openVideo(Uri uri) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setDataAndType(uri, "video/mp4");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException error) {
            toast("没有找到可播放视频的应用");
        } catch (SecurityException error) {
            toast("视频可能已被移动或删除，请在系统相册中查看");
        }
    }

    private String readClipboard() {
        try {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            if (clipboard == null || !clipboard.hasPrimaryClip()) {
                return "";
            }
            ClipData clip = clipboard.getPrimaryClip();
            if (clip == null || clip.getItemCount() == 0) {
                return "";
            }
            CharSequence text = clip.getItemAt(0).coerceToText(this);
            return text == null ? "" : text.toString();
        } catch (SecurityException error) {
            return "";
        }
    }

    private void hideKeyboard() {
        InputMethodManager manager = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        if (manager != null) {
            manager.hideSoftInputFromWindow(linkInput.getWindowToken(), 0);
        }
        linkInput.clearFocus();
    }

    private void setStatus(String message, boolean error) {
        statusText.setText(message == null ? "" : message);
        statusText.setTextColor(getColor(error ? R.color.primary_dark : R.color.secondary));
    }

    private static String formatSize(long bytes) {
        if (bytes <= 0) {
            return "0 MB";
        }
        DecimalFormat format = new DecimalFormat("0.0");
        if (bytes >= 1024 * 1024 * 1024) {
            return format.format(bytes / 1024d / 1024d / 1024d) + " GB";
        }
        if (bytes >= 1024 * 1024) {
            return format.format(bytes / 1024d / 1024d) + " MB";
        }
        return Math.max(1, bytes / 1024) + " KB";
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
