package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** 轻影内的“移动视频到文件夹”映射：只改变视频在轻影里的归属，不移动手机里的真实文件。 */
final class VideoFolders {

    private static final String PREFS = "video_folder_moves";
    private static final String KEY_MOVES = "moves";

    static final class Move {
        final String bucketId;
        final String name;

        Move(String bucketId, String name) {
            this.bucketId = bucketId == null ? "" : bucketId;
            this.name = name == null ? "" : name;
        }
    }

    private VideoFolders() { }

    private static synchronized JSONObject read(Context context) {
        String raw = context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE)
                .getString(KEY_MOVES, "");
        if (raw == null || raw.isEmpty()) return new JSONObject();
        try {
            return new JSONObject(raw);
        } catch (Exception ignored) {
            return new JSONObject();
        }
    }

    private static synchronized void write(Context context, JSONObject object) {
        context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE)
                .edit().putString(KEY_MOVES, object.toString()).apply();
    }

    static synchronized String targetOf(Context context, long videoId) {
        JSONObject o = read(context).optJSONObject(String.valueOf(videoId));
        if (o == null) return null;
        String bucketId = o.optString("bucketId", "");
        return bucketId.isEmpty() ? null : bucketId;
    }

    static synchronized String targetNameOf(Context context, long videoId) {
        JSONObject o = read(context).optJSONObject(String.valueOf(videoId));
        return o == null ? "" : o.optString("name", "");
    }

    static synchronized void setOverride(Context context, long videoId, String bucketId, String bucketName) {
        JSONObject root = read(context);
        try {
            JSONObject o = new JSONObject();
            o.put("bucketId", bucketId);
            o.put("name", bucketName == null ? "" : bucketName);
            root.put(String.valueOf(videoId), o);
            write(context, root);
        } catch (Exception ignored) {
        }
    }

    static synchronized void clearOverride(Context context, long videoId) {
        JSONObject root = read(context);
        if (root.has(String.valueOf(videoId))) {
            root.remove(String.valueOf(videoId));
            write(context, root);
        }
    }

    static synchronized List<String> idsTargeting(Context context, String bucketId) {
        List<String> result = new ArrayList<>();
        JSONObject root = read(context);
        Iterator<String> keys = root.keys();
        while (keys.hasNext()) {
            String videoId = keys.next();
            JSONObject o = root.optJSONObject(videoId);
            if (o != null && bucketId.equals(o.optString("bucketId", ""))) {
                result.add(videoId);
            }
        }
        return result;
    }
}
