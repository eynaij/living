package com.qingying;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** 视频查询与按名称排序，列表页和播放页共用。 */
final class VideoStore {

    static final String FAVORITES_BUCKET = "__favorites__";
    static final String HISTORY_BUCKET = "__history__";
    static final String CUSTOM_PREFIX = "__custom__";

    private VideoStore() { }

    static List<Video> queryVideos(Context context, String bucketId) {
        List<Video> result = new ArrayList<>();
        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        String[] projection = {
                MediaStore.Video.Media._ID,
                MediaStore.Video.Media.DISPLAY_NAME,
                MediaStore.Video.Media.DURATION,
                MediaStore.Video.Media.SIZE,
                MediaStore.Video.Media.BUCKET_ID
        };
        String selection;
        String[] args;

        List<String> orderedIds = null;
        boolean isRealBucket = false;
        if (FAVORITES_BUCKET.equals(bucketId)) {
            Set<String> favorites = FavoritesStore.get(context);
            if (favorites.isEmpty()) return result;
            StringBuilder sb = new StringBuilder(MediaStore.Video.Media._ID).append(" IN (");
            args = favorites.toArray(new String[0]);
            for (int i = 0; i < args.length; i++) {
                if (i > 0) sb.append(',');
                sb.append('?');
            }
            selection = sb.append(')').toString();
        } else if (HISTORY_BUCKET.equals(bucketId)) {
            orderedIds = PlayHistoryStore.orderedIds(context);
            if (orderedIds.isEmpty()) return result;
            StringBuilder sb = new StringBuilder(MediaStore.Video.Media._ID).append(" IN (");
            args = orderedIds.toArray(new String[0]);
            for (int i = 0; i < args.length; i++) {
                if (i > 0) sb.append(',');
                sb.append('?');
            }
            selection = sb.append(')').toString();
        } else if (bucketId != null && bucketId.startsWith(CUSTOM_PREFIX)) {
            CustomFolders.CustomFolder custom = CustomFolders.find(context, bucketId);
            if (custom == null || custom.videoIds.isEmpty()) return result;
            orderedIds = new ArrayList<>();
            for (String id : custom.videoIds) {
                try {
                    String target = VideoFolders.targetOf(context, Long.parseLong(id));
                    if (target == null || target.equals(bucketId)) orderedIds.add(id);
                } catch (NumberFormatException ignored) {
                }
            }
            if (orderedIds.isEmpty()) return result;
            args = orderedIds.toArray(new String[0]);
            StringBuilder sb = new StringBuilder(MediaStore.Video.Media._ID).append(" IN (");
            for (int i = 0; i < args.length; i++) {
                if (i > 0) sb.append(',');
                sb.append('?');
            }
            selection = sb.append(')').toString();
        } else if (bucketId == null || "0".equals(bucketId)) {
            selection = MediaStore.Video.Media.BUCKET_ID + " IS NULL";
            args = null;
        } else {
            isRealBucket = true;
            selection = MediaStore.Video.Media.BUCKET_ID + "=?";
            args = new String[]{bucketId};
        }

        String sort = MediaStore.Video.Media.DATE_ADDED + " DESC";
        try (Cursor cursor = context.getContentResolver().query(uri, projection, selection, args, sort)) {
            if (cursor != null) {
                int iId = cursor.getColumnIndexOrThrow(MediaStore.Video.Media._ID);
                int iName = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DISPLAY_NAME);
                int iDuration = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DURATION);
                int iSize = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.SIZE);
                int iBucketId = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.BUCKET_ID);
                while (cursor.moveToNext()) {
                    Video video = new Video();
                    video.id = cursor.getLong(iId);
                    video.name = cursor.isNull(iName) ? "未命名视频" : cursor.getString(iName);
                    video.durationMs = cursor.isNull(iDuration) ? 0 : cursor.getLong(iDuration);
                    video.size = cursor.isNull(iSize) ? 0 : cursor.getLong(iSize);
                    video.bucketId = cursor.isNull(iBucketId) ? "0" : cursor.getString(iBucketId);
                    result.add(video);
                }
            }
        } catch (Exception ignored) {
        }

        if (isRealBucket) {
            // 被用户移动到其他文件夹的视频，不再显示在原文件夹；再补上移动到本文件夹的视频
            List<Video> filtered = new ArrayList<>();
            for (Video v : result) {
                if (VideoFolders.targetOf(context, v.id) == null) filtered.add(v);
            }
            result.clear();
            result.addAll(filtered);

            List<String> movedIn = new ArrayList<>();
            for (String id : VideoFolders.idsTargeting(context, bucketId)) {
                try {
                    Long.parseLong(id);
                    movedIn.add(id);
                } catch (NumberFormatException ignored) {
                }
            }
            if (!movedIn.isEmpty()) {
                StringBuilder sb = new StringBuilder(MediaStore.Video.Media._ID).append(" IN (");
                for (int i = 0; i < movedIn.size(); i++) {
                    if (i > 0) sb.append(',');
                    sb.append('?');
                }
                String idSelection = sb.append(')').toString();
                try (Cursor cursor = context.getContentResolver().query(uri, projection, idSelection,
                        movedIn.toArray(new String[0]), sort)) {
                    if (cursor != null) {
                        int iId = cursor.getColumnIndexOrThrow(MediaStore.Video.Media._ID);
                        int iName = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DISPLAY_NAME);
                        int iDuration = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DURATION);
                        int iSize = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.SIZE);
                        int iBucketId = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.BUCKET_ID);
                        while (cursor.moveToNext()) {
                            Video video = new Video();
                            video.id = cursor.getLong(iId);
                            video.name = cursor.isNull(iName) ? "未命名视频" : cursor.getString(iName);
                            video.durationMs = cursor.isNull(iDuration) ? 0 : cursor.getLong(iDuration);
                            video.size = cursor.isNull(iSize) ? 0 : cursor.getLong(iSize);
                            video.bucketId = cursor.isNull(iBucketId) ? "0" : cursor.getString(iBucketId);
                            result.add(video);
                        }
                    }
                } catch (Exception ignored) {
                }
            }
        }

        if (orderedIds != null) {
            // 播放记录按最近播放时间倒序，自建文件夹按加入顺序，不按名称排序
            Map<Long, Video> byId = new HashMap<>();
            for (Video v : result) byId.put(v.id, v);
            List<Video> ordered = new ArrayList<>();
            for (String id : orderedIds) {
                try {
                    Video v = byId.get(Long.parseLong(id));
                    if (v != null) ordered.add(v);
                } catch (NumberFormatException ignored) {
                }
            }
            return ordered;
        }
        sortByName(result);
        return result;
    }

    /** 查询手机里的全部视频（用于向自建文件夹添加视频）。 */
    static List<Video> queryAllVideos(Context context) {
        List<Video> result = new ArrayList<>();
        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        String[] projection = {
                MediaStore.Video.Media._ID,
                MediaStore.Video.Media.DISPLAY_NAME,
                MediaStore.Video.Media.DURATION,
                MediaStore.Video.Media.SIZE,
                MediaStore.Video.Media.BUCKET_ID,
                MediaStore.Video.Media.BUCKET_DISPLAY_NAME
        };
        String sort = MediaStore.Video.Media.DATE_ADDED + " DESC";
        try (Cursor cursor = context.getContentResolver().query(uri, projection, null, null, sort)) {
            if (cursor != null) {
                int iId = cursor.getColumnIndexOrThrow(MediaStore.Video.Media._ID);
                int iName = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DISPLAY_NAME);
                int iDuration = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DURATION);
                int iSize = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.SIZE);
                int iBucketId = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.BUCKET_ID);
                int iBucket = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.BUCKET_DISPLAY_NAME);
                while (cursor.moveToNext()) {
                    Video video = new Video();
                    video.id = cursor.getLong(iId);
                    video.name = cursor.isNull(iName) ? "未命名视频" : cursor.getString(iName);
                    video.durationMs = cursor.isNull(iDuration) ? 0 : cursor.getLong(iDuration);
                    video.size = cursor.isNull(iSize) ? 0 : cursor.getLong(iSize);
                    video.bucketId = cursor.isNull(iBucketId) ? "0" : cursor.getString(iBucketId);
                    video.folderName = cursor.isNull(iBucket) ? "" : cursor.getString(iBucket);
                    result.add(video);
                }
            }
        } catch (Exception ignored) {
        }
        sortByName(result);
        return result;
    }

    /** 按轻影内的移动记录计算实际显示的真实文件夹列表（不含最近播放、收藏与自建文件夹）。 */
    static List<Folder> effectiveFolders(Context context) {
        List<Video> all = queryAllVideos(context);
        Map<String, Folder> map = new LinkedHashMap<>();
        for (Video video : all) {
            String target = VideoFolders.targetOf(context, video.id);
            String bucketId;
            String defaultName;
            if (target != null) {
                bucketId = target;
                if (bucketId.startsWith(CUSTOM_PREFIX)) continue;
                defaultName = VideoFolders.targetNameOf(context, video.id);
            } else {
                bucketId = video.bucketId == null || video.bucketId.isEmpty() ? "0" : video.bucketId;
                defaultName = video.folderName;
            }
            if (defaultName == null || defaultName.trim().isEmpty()) defaultName = "其他视频";
            Folder folder = map.get(bucketId);
            if (folder == null) {
                folder = new Folder();
                folder.bucketId = bucketId;
                folder.defaultName = defaultName;
                folder.name = defaultName;
                folder.coverId = video.id;
                map.put(bucketId, folder);
            }
            folder.count++;
            folder.totalMs += Math.max(0, video.durationMs);
        }
        return new ArrayList<>(map.values());
    }

    /** 按名称排序，数字按数值比较（第 2 集排在第 10 集前面）。 */
    static void sortByName(List<Video> videos) {
        Collator collator = Collator.getInstance(Locale.CHINA);
        Collections.sort(videos, (a, b) -> compareNatural(a.name, b.name, collator));
    }

    private static int compareNatural(String a, String b, Collator collator) {
        int i = 0;
        int j = 0;
        while (i < a.length() && j < b.length()) {
            char ca = a.charAt(i);
            char cb = b.charAt(j);
            if (Character.isDigit(ca) && Character.isDigit(cb)) {
                int startA = i;
                int startB = j;
                while (i < a.length() && Character.isDigit(a.charAt(i))) i++;
                while (j < b.length() && Character.isDigit(b.charAt(j))) j++;
                String numA = stripZeros(a.substring(startA, i));
                String numB = stripZeros(b.substring(startB, j));
                if (numA.length() != numB.length()) return numA.length() - numB.length();
                int cmp = numA.compareTo(numB);
                if (cmp != 0) return cmp;
            } else {
                int cmp = collator.compare(String.valueOf(ca), String.valueOf(cb));
                if (cmp != 0) return cmp;
                i++;
                j++;
            }
        }
        return (a.length() - i) - (b.length() - j);
    }

    private static String stripZeros(String value) {
        int i = 0;
        while (i < value.length() - 1 && value.charAt(i) == '0') i++;
        return value.substring(i);
    }
}
