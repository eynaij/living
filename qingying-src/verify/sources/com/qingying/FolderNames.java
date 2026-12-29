package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class FolderNames {
    private static final String PREFS = "folder_names";

    private FolderNames() {
    }

    public static String get(Context context, String str) {
        if (str == null) {
            return "";
        }
        return context.getSharedPreferences(Space.of(context, PREFS), 0).getString(str, "");
    }

    public static boolean has(Context context, String str) {
        return !get(context, str).isEmpty();
    }

    public static void set(Context context, String str, String str2) {
        if (str == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences(Space.of(context, PREFS), 0).edit();
        if (str2 != null && !str2.trim().isEmpty()) {
            edit.putString(str, str2.trim());
        } else {
            edit.remove(str);
        }
        edit.apply();
    }
}
