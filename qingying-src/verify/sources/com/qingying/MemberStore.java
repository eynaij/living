package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;
import com.qingying.MemberCodes;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class MemberStore {
    private static final long DAY_MS = 86400000;
    static final int FREE_CUSTOM_FOLDER_LIMIT = 3;
    private static final String KEY_ACTIVATED = "activated_at";
    private static final String KEY_CODES = "used_codes";
    private static final String KEY_EXPIRE = "expire_at";
    private static final String KEY_PLAN = "plan";
    static final int PLAN_YEAR = 3;
    private static final String PREFS = "membership";
    static final int PLAN_MONTH = 1;
    static final int PLAN_QUARTER = 2;
    static final int PLAN_LIFETIME = 4;
    static final int PLAN_NONE = 0;
    static final Plan[] PLANS = {new Plan(PLAN_MONTH, "月会员", "9.9", 30, "尝鲜"), new Plan(PLAN_QUARTER, "季会员", "19.9", 90, "省 33%"), new Plan(3, "年会员", "59.9", 365, "最划算"), new Plan(PLAN_LIFETIME, "永久会员", "129", PLAN_NONE, "一次买断")};

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public static final class Plan {
        final int days;
        final int id;
        final String name;
        final String price;
        final String tag;

        public Plan(int i, String str, String str2, int i2, String str3) {
            this.id = i;
            this.name = str;
            this.price = str2;
            this.days = i2;
            this.tag = str3;
        }
    }

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public static final class Result {
        final String message;
        final boolean ok;

        public Result(boolean z, String str) {
            this.ok = z;
            this.message = str;
        }
    }

    private MemberStore() {
    }

    public static Result activate(Context context, String str) {
        long max;
        MemberCodes.Payload parse = MemberCodes.parse(str);
        if (parse == null) {
            return new Result(false, "激活码无效，请核对字符是否输错");
        }
        Plan plan = plan(parse.plan);
        if (plan != null && parse.days == plan.days) {
            String replaceAll = str.toUpperCase().replaceAll("[^0-9A-Z]", "");
            if (replaceAll.startsWith("QY")) {
                replaceAll = replaceAll.substring(PLAN_QUARTER);
            }
            HashSet hashSet = new HashSet(prefs(context).getStringSet(KEY_CODES, new HashSet()));
            if (hashSet.contains(replaceAll)) {
                return new Result(false, "这个激活码已经在本账号使用过");
            }
            if (isLifetime(context)) {
                return new Result(false, "当前已是永久会员，无需再激活");
            }
            long currentTimeMillis = System.currentTimeMillis();
            int i = plan.id;
            int i2 = PLAN_LIFETIME;
            if (i == PLAN_LIFETIME) {
                max = 0;
            } else {
                max = (plan.days * DAY_MS) + Math.max(currentTimeMillis, expireAt(context));
                i2 = plan.id;
            }
            hashSet.add(replaceAll);
            prefs(context).edit().putInt(KEY_PLAN, i2).putLong(KEY_EXPIRE, max).putLong(KEY_ACTIVATED, currentTimeMillis).putStringSet(KEY_CODES, hashSet).apply();
            return new Result(true, "已开通「" + plan.name + "」，" + statusText(context));
        }
        return new Result(false, "激活码与套餐不匹配，请联系卖家更换");
    }

    public static boolean customFolderLimitReached(Context context) {
        if (isActive(context) || CustomFolders.list(context).size() < 3) {
            return false;
        }
        return true;
    }

    public static int daysLeft(Context context) {
        if (!isActive(context)) {
            return PLAN_NONE;
        }
        if (isLifetime(context)) {
            return -1;
        }
        return (int) Math.max(1.0d, Math.ceil((expireAt(context) - System.currentTimeMillis()) / 8.64E7d));
    }

    public static long expireAt(Context context) {
        return prefs(context).getLong(KEY_EXPIRE, 0L);
    }

    public static String formatDate(long j) {
        return new SimpleDateFormat("yyyy年M月d日", Locale.CHINA).format(new Date(j));
    }

    public static boolean isActive(Context context) {
        int planId = planId(context);
        if (planId == 0) {
            return false;
        }
        if (planId != PLAN_LIFETIME && expireAt(context) <= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    public static boolean isLifetime(Context context) {
        if (planId(context) == PLAN_LIFETIME) {
            return true;
        }
        return false;
    }

    public static String limitMessage() {
        return "免费版最多创建 3 个自建文件夹，开通会员后不限";
    }

    public static Plan plan(int i) {
        Plan[] planArr = PLANS;
        int length = planArr.length;
        for (int i2 = PLAN_NONE; i2 < length; i2 += PLAN_MONTH) {
            Plan plan = planArr[i2];
            if (plan.id == i) {
                return plan;
            }
        }
        return null;
    }

    public static int planId(Context context) {
        return prefs(context).getInt(KEY_PLAN, PLAN_NONE);
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(Space.of(context, PREFS), PLAN_NONE);
    }

    public static String statusText(Context context) {
        String str;
        if (!isActive(context)) {
            return "尚未开通会员";
        }
        if (isLifetime(context)) {
            return "永久会员 · 长期有效";
        }
        Plan plan = plan(context);
        if (plan == null) {
            str = "会员";
        } else {
            str = plan.name;
        }
        return str + " · 剩余 " + daysLeft(context) + " 天（" + formatDate(expireAt(context)) + " 到期）";
    }

    public static Plan plan(Context context) {
        return plan(planId(context));
    }
}
