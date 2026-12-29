package com.qingying;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class PlayHistoryStore {
    private static final String KEY_JSON = "json";
    private static final int MAX_ENTRIES = 100;
    private static final String PREFS = "play_history";

    private PlayHistoryStore() {
    }

    private static long at(JSONObject jSONObject, String str) {
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            return 0L;
        }
        return optJSONObject.optLong("at");
    }

    public static int count(Context context) {
        return read(context).length();
    }

    public static long[] info(Context context, long j) {
        JSONObject optJSONObject = read(context).optJSONObject(String.valueOf(j));
        if (optJSONObject == null) {
            return null;
        }
        return new long[]{optJSONObject.optLong("pos"), optJSONObject.optLong("dur"), optJSONObject.optLong("at")};
    }

    public static /* synthetic */ int lambda$ordered$0(JSONObject jSONObject, String str, String str2) {
        return Long.compare(at(jSONObject, str2), at(jSONObject, str));
    }

    private static List<String> ordered(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            arrayList.add(keys.next());
        }
        Collections.sort(arrayList, new t(jSONObject, 0));
        return arrayList;
    }

    public static List<String> orderedIds(Context context) {
        return ordered(read(context));
    }

    public static long position(Context context, long j) {
        long[] info = info(context, j);
        if (info == null) {
            return 0L;
        }
        return info[0];
    }

    private static JSONObject read(Context context) {
        try {
            return new JSONObject(context.getSharedPreferences(Space.of(context, PREFS), 0).getString(KEY_JSON, "{}"));
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static synchronized void record(Context context, long j, long j2, long j3) {
        synchronized (PlayHistoryStore.class) {
            try {
                JSONObject read = read(context);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pos", j2);
                jSONObject.put("dur", j3);
                jSONObject.put("at", System.currentTimeMillis());
                read.put(String.valueOf(j), jSONObject);
                trim(read);
                context.getSharedPreferences(Space.of(context, PREFS), 0).edit().putString(KEY_JSON, read.toString()).apply();
            } catch (Exception unused) {
            }
        }
    }

    private static void trim(JSONObject jSONObject) {
        List<String> ordered = ordered(jSONObject);
        for (int i = MAX_ENTRIES; i < ordered.size(); i++) {
            jSONObject.remove(ordered.get(i));
        }
    }
}
