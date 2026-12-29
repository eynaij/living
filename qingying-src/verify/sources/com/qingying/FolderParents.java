package com.qingying;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class FolderParents {
    private static final String KEY = "parents";
    private static final String PREFS = "folder_parents";

    private FolderParents() {
    }

    public static synchronized void clear(Context context, String str) {
        synchronized (FolderParents.class) {
            Map<String, String> map = map(context);
            if (map.remove(str) != null) {
                write(context, map);
            }
        }
    }

    public static synchronized void deleteFolder(Context context, String str) {
        synchronized (FolderParents.class) {
            if (str == null) {
                return;
            }
            try {
                Map<String, String> map = map(context);
                map.remove(str);
                for (Map.Entry entry : new HashMap(map).entrySet()) {
                    if (str.equals(entry.getValue())) {
                        map.remove(entry.getKey());
                    }
                }
                write(context, map);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized Map<String, String> map(Context context) {
        synchronized (FolderParents.class) {
            HashMap hashMap = new HashMap();
            String string = context.getSharedPreferences(Space.of(context, PREFS), 0).getString(KEY, "");
            if (string != null && !string.isEmpty()) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String optString = jSONObject.optString(next, "");
                        if (!next.isEmpty() && !optString.isEmpty()) {
                            hashMap.put(next, optString);
                        }
                    }
                } catch (Exception unused) {
                }
                return hashMap;
            }
            return hashMap;
        }
    }

    public static synchronized void set(Context context, String str, String str2) {
        synchronized (FolderParents.class) {
            if (str != null && str2 != null) {
                if (!str.isEmpty() && !str2.isEmpty() && !str.equals(str2)) {
                    Map<String, String> map = map(context);
                    map.put(str, str2);
                    write(context, map);
                }
            }
        }
    }

    public static synchronized boolean wouldCycle(Context context, String str, String str2) {
        synchronized (FolderParents.class) {
            if (str != null && str2 != null) {
                if (!str.equals(str2)) {
                    Map<String, String> map = map(context);
                    int i = 0;
                    while (str != null) {
                        if (!str.isEmpty()) {
                            int i2 = i + 1;
                            if (i >= 64) {
                                break;
                            }
                            if (str.equals(str2)) {
                                return true;
                            }
                            str = map.get(str);
                            i = i2;
                        } else {
                            break;
                        }
                    }
                    return false;
                }
            }
            return true;
        }
    }

    private static synchronized void write(Context context, Map<String, String> map) {
        synchronized (FolderParents.class) {
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Exception unused) {
            }
            context.getSharedPreferences(Space.of(context, PREFS), 0).edit().putString(KEY, jSONObject.toString()).apply();
        }
    }
}
