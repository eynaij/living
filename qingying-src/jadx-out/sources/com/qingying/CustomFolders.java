package com.qingying;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class CustomFolders {
    private static final String KEY_DATA = "folders";
    private static final String PREFS = "custom_folders";

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public static final class CustomFolder {
        String id = "";
        String name = "";
        final List<String> videoIds = new ArrayList();

        public String bucketId() {
            return "__custom__" + this.id;
        }
    }

    private CustomFolders() {
    }

    public static synchronized boolean addVideos(Context context, String str, List<String> list) {
        synchronized (CustomFolders.class) {
            try {
                List<CustomFolder> list2 = list(context);
                for (CustomFolder customFolder : list2) {
                    if (customFolder.id.equals(str)) {
                        int size = customFolder.videoIds.size();
                        for (String str2 : list) {
                            if (str2 != null && !str2.isEmpty() && !customFolder.videoIds.contains(str2)) {
                                customFolder.videoIds.add(str2);
                            }
                        }
                        if (customFolder.videoIds.size() == size) {
                            return false;
                        }
                        write(context, list2);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized CustomFolder create(Context context, String str) {
        CustomFolder customFolder;
        synchronized (CustomFolders.class) {
            List<CustomFolder> list = list(context);
            customFolder = new CustomFolder();
            customFolder.id = "cf_" + UUID.randomUUID().toString().replace("-", "").substring(0, 8);
            customFolder.name = str;
            list.add(customFolder);
            write(context, list);
        }
        return customFolder;
    }

    public static synchronized boolean delete(Context context, String str) {
        boolean z;
        synchronized (CustomFolders.class) {
            try {
                List<CustomFolder> list = list(context);
                z = false;
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (list.get(size).id.equals(str)) {
                        list.remove(size);
                        z = true;
                    }
                }
                if (z) {
                    write(context, list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static CustomFolder find(Context context, String str) {
        if (str != null && str.startsWith("__custom__")) {
            String substring = str.substring(10);
            for (CustomFolder customFolder : list(context)) {
                if (customFolder.id.equals(substring)) {
                    return customFolder;
                }
            }
        }
        return null;
    }

    public static String idOf(String str) {
        if (str != null && str.startsWith("__custom__")) {
            return str.substring(10);
        }
        return "";
    }

    public static synchronized List<CustomFolder> list(Context context) {
        synchronized (CustomFolders.class) {
            try {
                ArrayList arrayList = new ArrayList();
                String string = context.getSharedPreferences(Space.of(context, PREFS), 0).getString(KEY_DATA, "");
                if (string != null && !string.isEmpty()) {
                    try {
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject optJSONObject = jSONArray.optJSONObject(i);
                            if (optJSONObject != null) {
                                CustomFolder customFolder = new CustomFolder();
                                customFolder.id = optJSONObject.optString("id", "");
                                customFolder.name = optJSONObject.optString("name", "");
                                if (!customFolder.id.isEmpty() && !customFolder.name.isEmpty()) {
                                    JSONArray optJSONArray = optJSONObject.optJSONArray("videos");
                                    if (optJSONArray != null) {
                                        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                            String optString = optJSONArray.optString(i2, "");
                                            if (!optString.isEmpty() && !customFolder.videoIds.contains(optString)) {
                                                customFolder.videoIds.add(optString);
                                            }
                                        }
                                    }
                                    arrayList.add(customFolder);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    return arrayList;
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized boolean removeVideo(Context context, String str, String str2) {
        synchronized (CustomFolders.class) {
            List<CustomFolder> list = list(context);
            for (CustomFolder customFolder : list) {
                if (customFolder.id.equals(str)) {
                    if (!customFolder.videoIds.remove(str2)) {
                        return false;
                    }
                    write(context, list);
                    return true;
                }
            }
            return false;
        }
    }

    private static void write(Context context, List<CustomFolder> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (CustomFolder customFolder : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", customFolder.id);
                jSONObject.put("name", customFolder.name);
                jSONObject.put("videos", new JSONArray((Collection) customFolder.videoIds));
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        context.getSharedPreferences(Space.of(context, PREFS), 0).edit().putString(KEY_DATA, jSONArray.toString()).apply();
    }
}
