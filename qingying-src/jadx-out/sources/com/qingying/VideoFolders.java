package com.qingying;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class VideoFolders {
    private static final String KEY_MOVES = "moves";
    private static final String PREFS = "video_folder_moves";

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public static final class Move {
        final String bucketId;
        final String name;

        public Move(String str, String str2) {
            this.bucketId = str == null ? "" : str;
            this.name = str2 == null ? "" : str2;
        }
    }

    private VideoFolders() {
    }

    public static synchronized void clearOverride(Context context, long j) {
        synchronized (VideoFolders.class) {
            JSONObject read = read(context);
            if (read.has(String.valueOf(j))) {
                read.remove(String.valueOf(j));
                write(context, read);
            }
        }
    }

    public static synchronized List<String> idsTargeting(Context context, String str) {
        ArrayList arrayList;
        synchronized (VideoFolders.class) {
            arrayList = new ArrayList();
            JSONObject read = read(context);
            Iterator<String> keys = read.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = read.optJSONObject(next);
                if (optJSONObject != null && str.equals(optJSONObject.optString("bucketId", ""))) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    private static synchronized JSONObject read(Context context) {
        synchronized (VideoFolders.class) {
            String string = context.getSharedPreferences(Space.of(context, PREFS), 0).getString(KEY_MOVES, "");
            if (string != null && !string.isEmpty()) {
                try {
                    return new JSONObject(string);
                } catch (Exception unused) {
                    return new JSONObject();
                }
            }
            return new JSONObject();
        }
    }

    public static synchronized void setOverride(Context context, long j, String str, String str2) {
        synchronized (VideoFolders.class) {
            try {
                JSONObject read = read(context);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("bucketId", str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put("name", str2);
                    read.put(String.valueOf(j), jSONObject);
                    write(context, read);
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized String targetNameOf(Context context, long j) {
        String optString;
        synchronized (VideoFolders.class) {
            try {
                JSONObject optJSONObject = read(context).optJSONObject(String.valueOf(j));
                if (optJSONObject == null) {
                    optString = "";
                } else {
                    optString = optJSONObject.optString("name", "");
                }
            } finally {
            }
        }
        return optString;
    }

    public static synchronized String targetOf(Context context, long j) {
        synchronized (VideoFolders.class) {
            JSONObject optJSONObject = read(context).optJSONObject(String.valueOf(j));
            String str = null;
            if (optJSONObject == null) {
                return null;
            }
            String optString = optJSONObject.optString("bucketId", "");
            if (!optString.isEmpty()) {
                str = optString;
            }
            return str;
        }
    }

    private static synchronized void write(Context context, JSONObject jSONObject) {
        synchronized (VideoFolders.class) {
            context.getSharedPreferences(Space.of(context, PREFS), 0).edit().putString(KEY_MOVES, jSONObject.toString()).apply();
        }
    }
}
