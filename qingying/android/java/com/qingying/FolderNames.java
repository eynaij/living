package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;

/** 文件夹自定义显示名称：bucketId → 自定义名称，存在 SharedPreferences，不改动真实文件夹。 */
final class FolderNames {

    private static final String PREFS = "folder_names";

    private FolderNames() { }

    static String get(Context context, String bucketId) {
        if (bucketId == null) return "";
        return context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE)
                .getString(bucketId, "");
    }

    static void set(Context context, String bucketId, String name) {
        if (bucketId == null) return;
        SharedPreferences.Editor editor = context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE).edit();
        if (name == null || name.trim().isEmpty()) {
            editor.remove(bucketId);
        } else {
            editor.putString(bucketId, name.trim());
        }
        editor.apply();
    }

    static boolean has(Context context, String bucketId) {
        return !get(context, bucketId).isEmpty();
    }
}
