package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;

import java.util.ArrayList;
import java.util.List;

/** 文件夹拖动排序后的自定义顺序（最近播放、收藏夹固定在顶部，不在此列表中）。 */
final class FolderOrder {

    private static final String PREFS = "folder_order";
    private static final String KEY_IDS = "ids";

    private FolderOrder() { }

    static List<String> get(Context context) {
        List<String> result = new ArrayList<>();
        String raw = context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE)
                .getString(KEY_IDS, "");
        if (raw == null || raw.isEmpty()) return result;
        try {
            JSONArray array = new JSONArray(raw);
            for (int i = 0; i < array.length(); i++) {
                String id = array.optString(i, "");
                if (!id.isEmpty() && !result.contains(id)) result.add(id);
            }
        } catch (Exception ignored) {
        }
        return result;
    }

    static void save(Context context, List<String> ids) {
        JSONArray array = new JSONArray();
        for (String id : ids) {
            if (id != null && !id.isEmpty()) array.put(id);
        }
        context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE)
                .edit().putString(KEY_IDS, array.toString()).apply();
    }

    static void moveToFront(Context context, String id) {
        if (id == null || id.isEmpty()) return;
        List<String> ids = get(context);
        ids.remove(id);
        ids.add(0, id);
        save(context, ids);
    }

    static void remove(Context context, String id) {
        List<String> ids = get(context);
        if (ids.remove(id)) save(context, ids);
    }
}
