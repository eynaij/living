package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class Space {
    private static final String[] BASES = {"folder_order", "favorites", "play_history", "folder_names", "pinned_folders", "video_folder_moves", "folder_parents", "custom_folders", "qingying_prefs"};
    static final String GUEST = "guest";

    private Space() {
    }

    private static void copy(SharedPreferences.Editor editor, Map.Entry<String, ?> entry) {
        String key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof String) {
            editor.putString(key, (String) value);
            return;
        }
        if (value instanceof Integer) {
            editor.putInt(key, ((Integer) value).intValue());
            return;
        }
        if (value instanceof Long) {
            editor.putLong(key, ((Long) value).longValue());
            return;
        }
        if (value instanceof Float) {
            editor.putFloat(key, ((Float) value).floatValue());
        } else if (value instanceof Boolean) {
            editor.putBoolean(key, ((Boolean) value).booleanValue());
        } else if (value instanceof Set) {
            editor.putStringSet(key, (Set) value);
        }
    }

    public static String key(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(str.trim().toLowerCase().getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append(String.format("%02x", Byte.valueOf(digest[i])));
            }
            return sb.toString();
        } catch (Exception unused) {
            return String.valueOf(str.hashCode());
        }
    }

    public static boolean migrateGuestData(Context context, String str) {
        String str2 = "#" + key(str);
        SharedPreferences sharedPreferences = context.getSharedPreferences("qingying_accounts", 0);
        String str3 = "migrated_" + key(str);
        if (sharedPreferences.getBoolean(str3, false)) {
            return false;
        }
        boolean z = false;
        for (String str4 : BASES) {
            Map<String, ?> all = context.getSharedPreferences(str4, 0).getAll();
            if (!all.isEmpty()) {
                SharedPreferences sharedPreferences2 = context.getSharedPreferences(str4 + str2, 0);
                if (sharedPreferences2.getAll().isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences2.edit();
                    Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                    while (it.hasNext()) {
                        copy(edit, it.next());
                    }
                    edit.apply();
                    z = true;
                }
            }
        }
        sharedPreferences.edit().putBoolean(str3, true).apply();
        return z;
    }

    public static String of(Context context, String str) {
        String currentEmail = AccountStore.currentEmail(context);
        if (currentEmail != null && !currentEmail.isEmpty()) {
            return str + "#" + key(currentEmail);
        }
        return str;
    }
}
