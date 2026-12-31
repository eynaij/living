package com.shixiang.app;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.InputType;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public final class Ui {
    public static final int BG = 0xFFF5F6FA;
    public static final int CARD = 0xFFFFFFFF;
    public static final int INK = 0xFF1B1D2A;
    public static final int SUB = 0xFF7A7E8C;
    public static final int MUTED = 0xFFA4A8B5;
    public static final int LINE = 0xFFE8EAF2;
    public static final int SOFT = 0xFFF7F8FC;

    public static final int PRIMARY = 0xFF4F46E5;
    public static final int PRIMARY_DARK = 0xFF4338CA;
    public static final int PRIMARY_SOFT = 0xFFEEF0FF;

    public static final int RED = 0xFFE5484D;
    public static final int RED_SOFT = 0xFFFDECEC;
    public static final int GREEN = 0xFF0E9F6E;
    public static final int GREEN_SOFT = 0xFFE6F6F0;
    public static final int AMBER = 0xFFD97706;
    public static final int AMBER_SOFT = 0xFFFEF3E2;
    public static final int SLATE = 0xFF64748B;
    public static final int SLATE_SOFT = 0xFFEEF1F5;
    public static final int PURPLE = 0xFF7C3AED;
    public static final int PURPLE_DARK = 0xFF5B21B6;
    public static final int PURPLE_SOFT = 0xFFF1ECFF;
    public static final int SKY = 0xFF0EA5E9;
    public static final int SKY_DARK = 0xFF075985;
    public static final int SKY_SOFT = 0xFFE6F5FE;

    public static final int[] Q_COLORS = {RED, GREEN, AMBER, SLATE};
    public static final int[] Q_SOFT = {RED_SOFT, GREEN_SOFT, AMBER_SOFT, SLATE_SOFT};
    public static final String[] Q_NAMES = {"重要且紧急", "重要不紧急", "紧急不重要", "不重要不紧急"};
    public static final String[] Q_HINTS = {"立即去做", "计划去做", "授权去做", "尽量减少"};

    private Ui() {
    }

    public static int dp(Context c, float v) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v,
                c.getResources().getDisplayMetrics()));
    }

    public static GradientDrawable round(Context c, int fill, float radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(fill);
        d.setCornerRadius(dp(c, radiusDp));
        return d;
    }

    public static GradientDrawable roundStroke(Context c, int fill, int stroke, float strokeDp, float radiusDp) {
        GradientDrawable d = round(c, fill, radiusDp);
        d.setStroke(Math.max(1, dp(c, strokeDp)), stroke);
        return d;
    }

    public static void ripple(View v, GradientDrawable base) {
        v.setBackground(new RippleDrawable(ColorStateList.valueOf(0x1F000000), base, base));
    }

    public static Typeface medium() {
        return Typeface.create("sans-serif-medium", Typeface.NORMAL);
    }

    public static TextView tv(Context c, String text, float sp, int color, boolean medium) {
        TextView t = new TextView(c);
        t.setText(text);
        t.setTextSize(sp);
        t.setTextColor(color);
        t.setFontFeatureSettings("normal");
        if (medium) {
            t.setTypeface(medium());
        }
        t.setLineSpacing(dp(c, 2), 1f);
        return t;
    }

    public static TextView pill(Context c, String text, int fill, int textColor, float sp) {
        TextView t = tv(c, text, sp, textColor, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(c, 10), dp(c, 4), dp(c, 10), dp(c, 4));
        t.setBackground(round(c, fill, 100));
        return t;
    }

    public static TextView button(Context c, String text, int fill, int textColor, float sp) {
        TextView t = tv(c, text, sp, textColor, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(c, 14), dp(c, 9), dp(c, 14), dp(c, 9));
        t.setClickable(true);
        t.setFocusable(true);
        ripple(t, round(c, fill, 13));
        return t;
    }

    public static TextView outlineButton(Context c, String text, int textColor, float sp) {
        TextView t = tv(c, text, sp, textColor, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(c, 14), dp(c, 9), dp(c, 14), dp(c, 9));
        t.setClickable(true);
        t.setFocusable(true);
        ripple(t, roundStroke(c, CARD, LINE, 1f, 13));
        return t;
    }

    public static EditText input(Context c, String hint, int inputType) {
        EditText e = new EditText(c);
        e.setHint(hint);
        e.setHintTextColor(MUTED);
        e.setTextColor(INK);
        e.setTextSize(14);
        e.setInputType(inputType);
        e.setBackground(roundStroke(c, SOFT, LINE, 1f, 12));
        e.setPadding(dp(c, 12), dp(c, 10), dp(c, 12), dp(c, 10));
        return e;
    }

    public static View divider(Context c) {
        View v = new View(c);
        v.setBackgroundColor(LINE);
        v.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Math.max(1, dp(c, 0.8f))));
        return v;
    }

    public static View space(Context c, float hDp) {
        View v = new View(c);
        v.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(c, hDp)));
        return v;
    }

    public static LinearLayout.LayoutParams lp(int w, int h) {
        return new LinearLayout.LayoutParams(w, h);
    }

    public static LinearLayout.LayoutParams lp(int w, int h, float weight) {
        return new LinearLayout.LayoutParams(w, h, weight);
    }

    public static LinearLayout.LayoutParams lpMargins(int w, int h, int l, int t, int r, int b) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(w, h);
        p.setMargins(l, t, r, b);
        return p;
    }

    public static String num(double v) {
        if (Math.abs(v - Math.rint(v)) < 1e-6) {
            return String.valueOf((long) Math.rint(v));
        }
        return new java.text.DecimalFormat("0.##").format(v).replace(',', '.');
    }

    public static String dateShort(String yyyyMMdd) {
        if (yyyyMMdd == null || yyyyMMdd.length() < 10) {
            return "";
        }
        return yyyyMMdd.substring(5, 10);
    }

    public static String formatTime(long millis) {
        return new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(new Date(millis));
    }

    public static String todayLabel() {
        Calendar c = Calendar.getInstance();
        String[] weeks = {"周日", "周一", "周二", "周三", "周四", "周五", "周六"};
        return String.format(Locale.CHINA, "%d月%d日 · %s", c.get(Calendar.MONTH) + 1,
                c.get(Calendar.DAY_OF_MONTH), weeks[c.get(Calendar.DAY_OF_WEEK) - 1]);
    }

    public static boolean isOverdue(String due, boolean done) {
        if (done || due == null || due.length() < 10) {
            return false;
        }
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
        try {
            Date d = f.parse(due);
            Calendar end = Calendar.getInstance();
            end.setTime(d);
            end.add(Calendar.DAY_OF_YEAR, 1);
            return Calendar.getInstance().getTimeInMillis() > end.getTimeInMillis();
        } catch (Exception e) {
            return false;
        }
    }

    public static String dueLabel(String due, boolean done) {
        if (due == null || due.isEmpty()) {
            return "";
        }
        String shortDate = dateShort(due);
        if (isOverdue(due, done)) {
            return "已逾期 " + shortDate;
        }
        String today = Store.dateAfterDays(0);
        if (today.equals(due)) {
            return "今天截止";
        }
        if (Store.dateAfterDays(1).equals(due)) {
            return "明天截止";
        }
        return shortDate + " 截止";
    }

    public static String ellipsize(String text, int max) {
        if (text == null) {
            return "";
        }
        if (text.length() <= max) {
            return text;
        }
        return text.substring(0, Math.max(1, max - 1)) + "…";
    }

    public static int parseColor(String color, int fallback) {
        if (TextUtils.isEmpty(color)) {
            return fallback;
        }
        try {
            return android.graphics.Color.parseColor(color);
        } catch (Exception e) {
            return fallback;
        }
    }
}
