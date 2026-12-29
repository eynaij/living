package com.qingying;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class FolderOrder {
    private static final String KEY_IDS = "ids";
    private static final String PREFS = "folder_order";

    private FolderOrder() {
    }

    public static List<String> get(Context context) {
        ArrayList arrayList = new ArrayList();
        String string = context.getSharedPreferences(Space.of(context, PREFS), 0).getString(KEY_IDS, "");
        if (string != null && !string.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String optString = jSONArray.optString(i, "");
                    if (!optString.isEmpty() && !arrayList.contains(optString)) {
                        arrayList.add(optString);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public static void moveToFront(Context context, String str) {
        if (str != null && !str.isEmpty()) {
            List<String> list = get(context);
            list.remove(str);
            list.add(0, str);
            save(context, list);
        }
    }

    public static void remove(Context context, String str) {
        List<String> list = get(context);
        if (list.remove(str)) {
            save(context, list);
        }
    }

    public static void save(Context context, List<String> list) {
        JSONArray jSONArray = new JSONArray();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                jSONArray.put(str);
            }
        }
        context.getSharedPreferences(Space.of(context, PREFS), 0).edit().putString(KEY_IDS, jSONArray.toString()).apply();
    }
}
