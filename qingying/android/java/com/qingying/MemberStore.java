package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/** 会员套餐、激活状态与激活码核销，全部保存在本机并跟随当前账号。 */
final class MemberStore {

    static final int PLAN_NONE = 0;
    static final int PLAN_MONTH = 1;
    static final int PLAN_QUARTER = 2;
    static final int PLAN_YEAR = 3;
    static final int PLAN_LIFETIME = 4;

    /** 免费版最多能建几个自建文件夹。 */
    static final int FREE_CUSTOM_FOLDER_LIMIT = 3;

    private static final String PREFS = "membership";
    private static final String KEY_PLAN = "plan";
    private static final String KEY_EXPIRE = "expire_at";
    private static final String KEY_ACTIVATED = "activated_at";
    private static final String KEY_CODES = "used_codes";

    private static final long DAY_MS = 24L * 60 * 60 * 1000;

    static final class Plan {
        final int id;
        final String name;
        final String price;
        final int days;
        final String tag;

        Plan(int id, String name, String price, int days, String tag) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.days = days;
            this.tag = tag;
        }
    }

    static final Plan[] PLANS = {
            new Plan(PLAN_MONTH, "月会员", "9.9", 30, "尝鲜"),
            new Plan(PLAN_QUARTER, "季会员", "19.9", 90, "省 33%"),
            new Plan(PLAN_YEAR, "年会员", "59.9", 365, "最划算"),
            new Plan(PLAN_LIFETIME, "永久会员", "129", 0, "一次买断")
    };

    static final class Result {
        final boolean ok;
        final String message;

        Result(boolean ok, String message) {
            this.ok = ok;
            this.message = message;
        }
    }

    private MemberStore() { }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(Space.of(context, PREFS), Context.MODE_PRIVATE);
    }

    static Plan plan(int id) {
        for (Plan plan : PLANS) {
            if (plan.id == id) return plan;
        }
        return null;
    }

    static int planId(Context context) {
        return prefs(context).getInt(KEY_PLAN, PLAN_NONE);
    }

    static long expireAt(Context context) {
        return prefs(context).getLong(KEY_EXPIRE, 0L);
    }

    static boolean isLifetime(Context context) {
        return planId(context) == PLAN_LIFETIME;
    }

    static boolean isActive(Context context) {
        int plan = planId(context);
        if (plan == PLAN_NONE) return false;
        if (plan == PLAN_LIFETIME) return true;
        return expireAt(context) > System.currentTimeMillis();
    }

    /** 剩余天数，向上取整；永久会员返回 -1。 */
    static int daysLeft(Context context) {
        if (!isActive(context)) return 0;
        if (isLifetime(context)) return -1;
        long remain = expireAt(context) - System.currentTimeMillis();
        return (int) Math.max(1, Math.ceil(remain / (double) DAY_MS));
    }

    static String statusText(Context context) {
        if (!isActive(context)) return "尚未开通会员";
        if (isLifetime(context)) return "永久会员 · 长期有效";
        Plan plan = plan(context);
        String name = plan == null ? "会员" : plan.name;
        return name + " · 剩余 " + daysLeft(context) + " 天（"
                + formatDate(expireAt(context)) + " 到期）";
    }

    static Plan plan(Context context) {
        return plan(planId(context));
    }

    static String formatDate(long time) {
        return new SimpleDateFormat("yyyy年M月d日", Locale.CHINA).format(new Date(time));
    }

    /** 核销激活码：校验签名、套餐天数、是否已在本账号用过，并顺延到期时间。 */
    static Result activate(Context context, String code) {
        MemberCodes.Payload payload = MemberCodes.parse(code);
        if (payload == null) {
            return new Result(false, "激活码无效，请核对字符是否输错");
        }
        Plan plan = plan(payload.plan);
        if (plan == null || payload.days != plan.days) {
            return new Result(false, "激活码与套餐不匹配，请联系卖家更换");
        }
        String compact = code.toUpperCase().replaceAll("[^0-9A-Z]", "");
        if (compact.startsWith("QY")) compact = compact.substring(2);
        Set<String> used = new HashSet<>(prefs(context).getStringSet(KEY_CODES, new HashSet<>()));
        if (used.contains(compact)) {
            return new Result(false, "这个激活码已经在本账号使用过");
        }
        if (isLifetime(context)) {
            return new Result(false, "当前已是永久会员，无需再激活");
        }

        long now = System.currentTimeMillis();
        long expire;
        int planId;
        if (plan.id == PLAN_LIFETIME) {
            expire = 0L;
            planId = PLAN_LIFETIME;
        } else {
            long base = Math.max(now, expireAt(context));
            expire = base + plan.days * DAY_MS;
            planId = plan.id;
        }

        used.add(compact);
        prefs(context).edit()
                .putInt(KEY_PLAN, planId)
                .putLong(KEY_EXPIRE, expire)
                .putLong(KEY_ACTIVATED, now)
                .putStringSet(KEY_CODES, used)
                .apply();
        return new Result(true, "已开通「" + plan.name + "」，" + statusText(context));
    }

    /** 免费版自建文件夹已达上限时返回 true。 */
    static boolean customFolderLimitReached(Context context) {
        if (isActive(context)) return false;
        return CustomFolders.list(context).size() >= FREE_CUSTOM_FOLDER_LIMIT;
    }

    static String limitMessage() {
        return "免费版最多创建 " + FREE_CUSTOM_FOLDER_LIMIT + " 个自建文件夹，开通会员后不限";
    }
}
