package com.lianqu.app;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

final class HistoryStore {
    private static final String PREFS = "download_history";
    private static final String KEY_ITEMS = "items";
    private static final int MAX_ITEMS = 30;

    private HistoryStore() {
    }

    static synchronized List<DownloadRecord> list(Context context) {
        ArrayList<DownloadRecord> records = new ArrayList<>();
        String raw = preferences(context).getString(KEY_ITEMS, "[]");
        try {
            JSONArray array = new JSONArray(raw);
            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.optJSONObject(i);
                if (object != null) {
                    DownloadRecord record = DownloadRecord.fromJson(object);
                    if (!record.uri.isEmpty()) {
                        records.add(record);
                    }
                }
            }
        } catch (JSONException error) {
            preferences(context).edit().remove(KEY_ITEMS).apply();
        }
        return records;
    }

    static synchronized void add(Context context, DownloadRecord record) {
        List<DownloadRecord> records = list(context);
        records.add(0, record);
        JSONArray array = new JSONArray();
        int count = Math.min(records.size(), MAX_ITEMS);
        for (int i = 0; i < count; i++) {
            try {
                array.put(records.get(i).toJson());
            } catch (JSONException ignored) {
                // 字段均为平台基础类型，正常不会进入此分支。
            }
        }
        preferences(context).edit().putString(KEY_ITEMS, array.toString()).apply();
    }

    static synchronized void clear(Context context) {
        preferences(context).edit().remove(KEY_ITEMS).apply();
    }

    private static SharedPreferences preferences(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
