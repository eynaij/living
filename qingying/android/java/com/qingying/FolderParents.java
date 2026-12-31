package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/** 文件夹层级（childBucketId → parentBucketId）：仅在轻影内生效，不移动手机里的真实文件。 */
final class FolderParents {

    private static final String PREFS = "folder_parents";
    private static final String KEY = "parents";

    private FolderParents() { }

    static synchronized Map<String, String> map(Context context) {
        Map<String, String> result = new HashMap<>();
        String raw = context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE)
                .getString(KEY, "");
        if (raw == null || raw.isEmpty()) return result;
        try {
            JSONObject o = new JSONObject(raw);
            Iterator<String> keys = o.keys();
            while (keys.hasNext()) {
                String child = keys.next();
                String parent = o.optString(child, "");
                if (!child.isEmpty() && !parent.isEmpty()) result.put(child, parent);
            }
        } catch (Exception ignored) {
        }
        return result;
    }

    static synchronized void set(Context context, String child, String parent) {
        if (child == null || parent == null || child.isEmpty()
                || parent.isEmpty() || child.equals(parent)) return;
        Map<String, String> parents = map(context);
        parents.put(child, parent);
        write(context, parents);
    }

    static synchronized void clear(Context context, String child) {
        Map<String, String> parents = map(context);
        if (parents.remove(child) != null) write(context, parents);
    }

    /** 删除文件夹时：清掉它的父级记录，并把它的子级一并提到顶层。 */
    static synchronized void deleteFolder(Context context, String bucketId) {
        if (bucketId == null) return;
        Map<String, String> parents = map(context);
        parents.remove(bucketId);
        for (Map.Entry<String, String> e : new HashMap<>(parents).entrySet()) {
            if (bucketId.equals(e.getValue())) parents.remove(e.getKey());
        }
        write(context, parents);
    }

    /** 判断把 childBucket 移入 parentBucket 是否会成环（或就是它自己）。 */
    static synchronized boolean wouldCycle(Context context, String parentBucket, String childBucket) {
        if (parentBucket == null || childBucket == null || parentBucket.equals(childBucket)) {
            return true;
        }
        Map<String, String> parents = map(context);
        String cur = parentBucket;
        int guard = 0;
        while (cur != null && !cur.isEmpty() && guard++ < 64) {
            if (cur.equals(childBucket)) return true;
            cur = parents.get(cur);
        }
        return false;
    }

    private static synchronized void write(Context context, Map<String, String> parents) {
        JSONObject o = new JSONObject();
        try {
            for (Map.Entry<String, String> e : parents.entrySet()) o.put(e.getKey(), e.getValue());
        } catch (Exception ignored) {
        }
        context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE)
                .edit().putString(KEY, o.toString()).apply();
    }
}
