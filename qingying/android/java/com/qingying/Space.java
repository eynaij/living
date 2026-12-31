package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;

import java.security.MessageDigest;
import java.util.Map;
import java.util.Set;

/** 账号数据空间：不同邮箱各自读写独立的偏好文件，切换账号后数据互不影响。 */
final class Space {

    private Space() { }

    /** 未登录时的空间，保证升级后老用户仍能读到原有数据。 */
    static final String GUEST = "guest";

    /** 需要按账号隔离的本地存储。 */
    private static final String[] BASES = {
            "folder_order", "favorites", "play_history", "folder_names", "pinned_folders",
            "video_folder_moves", "folder_parents", "custom_folders", "qingying_prefs"
    };

    static String of(Context context, String base) {
        String email = AccountStore.currentEmail(context);
        if (email == null || email.isEmpty()) return base;
        return base + "#" + key(email);
    }

    /** 升级用户原本没有账号：首次登录时把旧数据带到这个账号下，只搬一次。 */
    static boolean migrateGuestData(Context context, String email) {
        String suffix = "#" + key(email);
        SharedPreferences flag = context.getSharedPreferences(AccountStore.SESSION_PREFS, Context.MODE_PRIVATE);
        String migratedKey = "migrated_" + key(email);
        if (flag.getBoolean(migratedKey, false)) return false;

        boolean moved = false;
        for (String base : BASES) {
            SharedPreferences guest = context.getSharedPreferences(base, Context.MODE_PRIVATE);
            Map<String, ?> values = guest.getAll();
            if (values.isEmpty()) continue;
            SharedPreferences target = context.getSharedPreferences(base + suffix, Context.MODE_PRIVATE);
            if (!target.getAll().isEmpty()) continue;
            SharedPreferences.Editor editor = target.edit();
            for (Map.Entry<String, ?> entry : values.entrySet()) {
                copy(editor, entry);
            }
            editor.apply();
            moved = true;
        }
        flag.edit().putBoolean(migratedKey, true).apply();
        return moved;
    }

    @SuppressWarnings("unchecked")
    private static void copy(SharedPreferences.Editor editor, Map.Entry<String, ?> entry) {
        String key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof String) {
            editor.putString(key, (String) value);
        } else if (value instanceof Integer) {
            editor.putInt(key, (Integer) value);
        } else if (value instanceof Long) {
            editor.putLong(key, (Long) value);
        } else if (value instanceof Float) {
            editor.putFloat(key, (Float) value);
        } else if (value instanceof Boolean) {
            editor.putBoolean(key, (Boolean) value);
        } else if (value instanceof Set) {
            editor.putStringSet(key, (Set<String>) value);
        }
    }

    /** 邮箱转成安全的空间标识，避免特殊字符进入偏好文件名。 */
    static String key(String email) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(email.trim().toLowerCase().getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append(String.format("%02x", digest[i]));
            }
            return sb.toString();
        } catch (Exception e) {
            return String.valueOf(email.hashCode());
        }
    }
}
