package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** 轻影内的自建文件夹：仅保存名称与视频 ID 列表，不移动手机里的真实文件。 */
final class CustomFolders {

    private static final String PREFS = "custom_folders";
    private static final String KEY_DATA = "folders";

    static final class CustomFolder {
        String id = "";
        String name = "";
        final List<String> videoIds = new ArrayList<>();

        String bucketId() {
            return VideoStore.CUSTOM_PREFIX + id;
        }
    }

    private CustomFolders() { }

    static synchronized List<CustomFolder> list(Context context) {
        List<CustomFolder> result = new ArrayList<>();
        String raw = context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE)
                .getString(KEY_DATA, "");
        if (raw == null || raw.isEmpty()) return result;
        try {
            JSONArray array = new JSONArray(raw);
            for (int i = 0; i < array.length(); i++) {
                JSONObject o = array.optJSONObject(i);
                if (o == null) continue;
                CustomFolder folder = new CustomFolder();
                folder.id = o.optString("id", "");
                folder.name = o.optString("name", "");
                if (folder.id.isEmpty() || folder.name.isEmpty()) continue;
                JSONArray videos = o.optJSONArray("videos");
                if (videos != null) {
                    for (int j = 0; j < videos.length(); j++) {
                        String vid = videos.optString(j, "");
                        if (!vid.isEmpty() && !folder.videoIds.contains(vid)) {
                            folder.videoIds.add(vid);
                        }
                    }
                }
                result.add(folder);
            }
        } catch (Exception ignored) {
        }
        return result;
    }

    private static void write(Context context, List<CustomFolder> folders) {
        JSONArray array = new JSONArray();
        try {
            for (CustomFolder folder : folders) {
                JSONObject o = new JSONObject();
                o.put("id", folder.id);
                o.put("name", folder.name);
                o.put("videos", new JSONArray(folder.videoIds));
                array.put(o);
            }
        } catch (Exception ignored) {
        }
        context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE)
                .edit().putString(KEY_DATA, array.toString()).apply();
    }

    static synchronized CustomFolder create(Context context, String name) {
        List<CustomFolder> folders = list(context);
        CustomFolder folder = new CustomFolder();
        folder.id = "cf_" + UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        folder.name = name;
        folders.add(folder);
        write(context, folders);
        return folder;
    }

    static synchronized boolean delete(Context context, String id) {
        List<CustomFolder> folders = list(context);
        boolean removed = false;
        for (int i = folders.size() - 1; i >= 0; i--) {
            if (folders.get(i).id.equals(id)) {
                folders.remove(i);
                removed = true;
            }
        }
        if (removed) write(context, folders);
        return removed;
    }

    static synchronized boolean addVideos(Context context, String id, List<String> ids) {
        List<CustomFolder> folders = list(context);
        for (CustomFolder folder : folders) {
            if (!folder.id.equals(id)) continue;
            int before = folder.videoIds.size();
            for (String vid : ids) {
                if (vid != null && !vid.isEmpty() && !folder.videoIds.contains(vid)) {
                    folder.videoIds.add(vid);
                }
            }
            if (folder.videoIds.size() != before) {
                write(context, folders);
                return true;
            }
            return false;
        }
        return false;
    }

    static synchronized boolean removeVideo(Context context, String id, String videoId) {
        List<CustomFolder> folders = list(context);
        for (CustomFolder folder : folders) {
            if (!folder.id.equals(id)) continue;
            if (folder.videoIds.remove(videoId)) {
                write(context, folders);
                return true;
            }
            return false;
        }
        return false;
    }

    static CustomFolder find(Context context, String bucketId) {
        if (bucketId == null || !bucketId.startsWith(VideoStore.CUSTOM_PREFIX)) return null;
        String id = bucketId.substring(VideoStore.CUSTOM_PREFIX.length());
        for (CustomFolder folder : list(context)) {
            if (folder.id.equals(id)) return folder;
        }
        return null;
    }

    static String idOf(String bucketId) {
        if (bucketId == null || !bucketId.startsWith(VideoStore.CUSTOM_PREFIX)) return "";
        return bucketId.substring(VideoStore.CUSTOM_PREFIX.length());
    }
}
