package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;

import org.json.JSONObject;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * 本机邮箱账号：注册、登录、退出与会话保持。
 * 密码只保存 PBKDF2 加盐散列，明文不会落盘；账号数据全部留在本机，不需要联网。
 */
final class AccountStore {

    private static final String PREFS = "qingying_accounts";
    static final String SESSION_PREFS = PREFS;
    private static final String KEY_USERS = "users";
    private static final String KEY_CURRENT = "current";

    private static final int ITERATIONS = 12000;
    private static final int KEY_BITS = 256;

    private AccountStore() { }

    static final class Result {
        final boolean ok;
        final String message;
        final boolean migrated;

        Result(boolean ok, String message) {
            this(ok, message, false);
        }

        Result(boolean ok, String message, boolean migrated) {
            this.ok = ok;
            this.message = message;
            this.migrated = migrated;
        }
    }

    static final class Account {
        final String email;
        final long lastUsed;

        Account(String email, long lastUsed) {
            this.email = email;
            this.lastUsed = lastUsed;
        }
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    static String currentEmail(Context context) {
        String email = prefs(context).getString(KEY_CURRENT, "");
        return email == null || email.isEmpty() ? null : email;
    }

    static boolean isLoggedIn(Context context) {
        return currentEmail(context) != null;
    }

    static String nickname(String email) {
        if (email == null) return "";
        int at = email.indexOf('@');
        return at > 0 ? email.substring(0, at) : email;
    }

    /** 本机已注册的账号，最近登录的排在前面。 */
    static List<Account> knownAccounts(Context context) {
        List<Account> list = new ArrayList<>();
        JSONObject users = users(context);
        Iterator<String> keys = users.keys();
        while (keys.hasNext()) {
            String email = keys.next();
            JSONObject user = users.optJSONObject(email);
            long last = user == null ? 0L : user.optLong("last", 0L);
            list.add(new Account(email, last));
        }
        Collections.sort(list, new Comparator<Account>() {
            @Override
            public int compare(Account a, Account b) {
                return Long.compare(b.lastUsed, a.lastUsed);
            }
        });
        return list;
    }

    static Result register(Context context, String rawEmail, String password, String confirm) {
        String email = normalize(rawEmail);
        String emailError = checkEmail(email);
        if (emailError != null) return new Result(false, emailError);
        if (password == null || password.length() < 6) {
            return new Result(false, "密码至少 6 位");
        }
        if (!password.equals(confirm)) {
            return new Result(false, "两次输入的密码不一致");
        }
        JSONObject users = users(context);
        if (users.has(email)) {
            return new Result(false, "这个邮箱已经注册过，请直接登录");
        }
        try {
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);
            String hash = hash(password, salt);
            long now = System.currentTimeMillis();
            JSONObject user = new JSONObject();
            user.put("salt", Base64.encodeToString(salt, Base64.NO_WRAP));
            user.put("hash", hash);
            user.put("created", now);
            user.put("last", now);
            users.put(email, user);
            writeUsers(context, users);
            prefs(context).edit().putString(KEY_CURRENT, email).apply();
            boolean migrated = Space.migrateGuestData(context, email);
            return new Result(true, "注册成功，已自动登录", migrated);
        } catch (Exception e) {
            return new Result(false, "注册失败，请重试");
        }
    }

    static Result login(Context context, String rawEmail, String password) {
        String email = normalize(rawEmail);
        String emailError = checkEmail(email);
        if (emailError != null) return new Result(false, emailError);
        if (password == null || password.isEmpty()) return new Result(false, "请输入密码");

        JSONObject users = users(context);
        JSONObject user = users.optJSONObject(email);
        if (user == null) return new Result(false, "这个邮箱还没有注册");
        try {
            byte[] salt = Base64.decode(user.optString("salt"), Base64.NO_WRAP);
            String expected = user.optString("hash");
            if (!hash(password, salt).equals(expected)) {
                return new Result(false, "邮箱或密码不正确");
            }
            user.put("last", System.currentTimeMillis());
            users.put(email, user);
            writeUsers(context, users);
            prefs(context).edit().putString(KEY_CURRENT, email).apply();
            boolean migrated = Space.migrateGuestData(context, email);
            return new Result(true, "登录成功", migrated);
        } catch (Exception e) {
            return new Result(false, "登录失败，请重试");
        }
    }

    static void logout(Context context) {
        prefs(context).edit().remove(KEY_CURRENT).apply();
    }

    static String normalize(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }

    private static String checkEmail(String email) {
        if (email.isEmpty()) return "请输入邮箱";
        int at = email.indexOf('@');
        if (at <= 0 || at == email.length() - 1) return "邮箱格式不正确";
        if (email.indexOf('.', at) <= at + 1) return "邮箱格式不正确";
        if (email.contains(" ") || email.contains("..")) return "邮箱格式不正确";
        return null;
    }

    private static JSONObject users(Context context) {
        try {
            String raw = prefs(context).getString(KEY_USERS, "");
            if (raw != null && !raw.isEmpty()) return new JSONObject(raw);
        } catch (Exception ignored) {
        }
        return new JSONObject();
    }

    private static void writeUsers(Context context, JSONObject users) {
        prefs(context).edit().putString(KEY_USERS, users.toString()).apply();
    }

    private static String hash(String password, byte[] salt) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_BITS);
        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            byte[] encoded = factory.generateSecret(spec).getEncoded();
            return Base64.encodeToString(encoded, Base64.NO_WRAP);
        } finally {
            spec.clearPassword();
        }
    }
}
