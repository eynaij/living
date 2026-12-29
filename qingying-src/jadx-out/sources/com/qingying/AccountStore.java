package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class AccountStore {
    private static final int ITERATIONS = 12000;
    private static final int KEY_BITS = 256;
    private static final String KEY_CURRENT = "current";
    private static final String KEY_USERS = "users";
    private static final String PREFS = "qingying_accounts";
    static final String SESSION_PREFS = "qingying_accounts";

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public static final class Account {
        final String email;
        final long lastUsed;

        public Account(String str, long j) {
            this.email = str;
            this.lastUsed = j;
        }
    }

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public static final class Result {
        final String message;
        final boolean migrated;
        final boolean ok;

        public Result(boolean z, String str) {
            this(z, str, false);
        }

        public Result(boolean z, String str, boolean z2) {
            this.ok = z;
            this.message = str;
            this.migrated = z2;
        }
    }

    private AccountStore() {
    }

    private static String checkEmail(String str) {
        if (str.isEmpty()) {
            return "请输入邮箱";
        }
        int indexOf = str.indexOf(64);
        if (indexOf <= 0 || indexOf == str.length() - 1 || str.indexOf(46, indexOf) <= indexOf + 1 || str.contains(" ") || str.contains("..")) {
            return "邮箱格式不正确";
        }
        return null;
    }

    public static String currentEmail(Context context) {
        String string = prefs(context).getString(KEY_CURRENT, "");
        if (string != null && !string.isEmpty()) {
            return string;
        }
        return null;
    }

    private static String hash(String str, byte[] bArr) {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(str.toCharArray(), bArr, ITERATIONS, KEY_BITS);
        try {
            return Base64.encodeToString(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(pBEKeySpec).getEncoded(), 2);
        } finally {
            pBEKeySpec.clearPassword();
        }
    }

    public static boolean isLoggedIn(Context context) {
        if (currentEmail(context) != null) {
            return true;
        }
        return false;
    }

    public static List<Account> knownAccounts(Context context) {
        ArrayList arrayList = new ArrayList();
        JSONObject users = users(context);
        Iterator<String> keys = users.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = users.optJSONObject(next);
            long j = 0;
            if (optJSONObject != null) {
                j = optJSONObject.optLong("last", 0L);
            }
            arrayList.add(new Account(next, j));
        }
        Collections.sort(arrayList, new Comparator<Account>() { // from class: com.qingying.AccountStore.1
            @Override // java.util.Comparator
            public int compare(Account account, Account account2) {
                return Long.compare(account2.lastUsed, account.lastUsed);
            }
        });
        return arrayList;
    }

    public static Result login(Context context, String str, String str2) {
        String normalize = normalize(str);
        String checkEmail = checkEmail(normalize);
        if (checkEmail != null) {
            return new Result(false, checkEmail);
        }
        if (str2 != null && !str2.isEmpty()) {
            JSONObject users = users(context);
            JSONObject optJSONObject = users.optJSONObject(normalize);
            if (optJSONObject == null) {
                return new Result(false, "这个邮箱还没有注册");
            }
            try {
                byte[] decode = Base64.decode(optJSONObject.optString("salt"), 2);
                if (!hash(str2, decode).equals(optJSONObject.optString("hash"))) {
                    return new Result(false, "邮箱或密码不正确");
                }
                optJSONObject.put("last", System.currentTimeMillis());
                users.put(normalize, optJSONObject);
                writeUsers(context, users);
                prefs(context).edit().putString(KEY_CURRENT, normalize).apply();
                return new Result(true, "登录成功", Space.migrateGuestData(context, normalize));
            } catch (Exception unused) {
                return new Result(false, "登录失败，请重试");
            }
        }
        return new Result(false, "请输入密码");
    }

    public static void logout(Context context) {
        prefs(context).edit().remove(KEY_CURRENT).apply();
    }

    public static String nickname(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(64);
        if (indexOf > 0) {
            return str.substring(0, indexOf);
        }
        return str;
    }

    public static String normalize(String str) {
        if (str == null) {
            return "";
        }
        return str.trim().toLowerCase();
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences("qingying_accounts", 0);
    }

    public static Result register(Context context, String str, String str2, String str3) {
        String normalize = normalize(str);
        String checkEmail = checkEmail(normalize);
        if (checkEmail != null) {
            return new Result(false, checkEmail);
        }
        if (str2 != null && str2.length() >= 6) {
            if (!str2.equals(str3)) {
                return new Result(false, "两次输入的密码不一致");
            }
            JSONObject users = users(context);
            if (users.has(normalize)) {
                return new Result(false, "这个邮箱已经注册过，请直接登录");
            }
            try {
                byte[] bArr = new byte[16];
                new SecureRandom().nextBytes(bArr);
                String hash = hash(str2, bArr);
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("salt", Base64.encodeToString(bArr, 2));
                jSONObject.put("hash", hash);
                jSONObject.put("created", currentTimeMillis);
                jSONObject.put("last", currentTimeMillis);
                users.put(normalize, jSONObject);
                writeUsers(context, users);
                prefs(context).edit().putString(KEY_CURRENT, normalize).apply();
                return new Result(true, "注册成功，已自动登录", Space.migrateGuestData(context, normalize));
            } catch (Exception unused) {
                return new Result(false, "注册失败，请重试");
            }
        }
        return new Result(false, "密码至少 6 位");
    }

    private static JSONObject users(Context context) {
        try {
            String string = prefs(context).getString(KEY_USERS, "");
            if (string != null && !string.isEmpty()) {
                return new JSONObject(string);
            }
        } catch (Exception unused) {
        }
        return new JSONObject();
    }

    private static void writeUsers(Context context, JSONObject jSONObject) {
        prefs(context).edit().putString(KEY_USERS, jSONObject.toString()).apply();
    }
}
