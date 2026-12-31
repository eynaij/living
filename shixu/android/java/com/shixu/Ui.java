package com.shixu;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

final class Ui {
    static final int BG = Color.parseColor("#F5F6F2");
    static final int CARD = Color.WHITE;
    static final int INK = Color.parseColor("#17352F");
    static final int MUTED = Color.parseColor("#788680");
    static final int PRIMARY = Color.parseColor("#176B5B");
    static final int PALE = Color.parseColor("#E5F1EC");
    static final int LINE = Color.parseColor("#E8ECE8");
    static final int GOLD = Color.parseColor("#F2B84B");

    private Ui() { }

    static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    static GradientDrawable rounded(int color, float radius, Context context) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(context, radius));
        return drawable;
    }

    static GradientDrawable outlined(int color, int stroke, float radius, Context context) {
        GradientDrawable drawable = rounded(color, radius, context);
        drawable.setStroke(dp(context, 1), stroke);
        return drawable;
    }

    static TextView text(Context context, String value, float size, int color) {
        TextView view = new TextView(context);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER_VERTICAL);
        view.setLineSpacing(0, 1.12f);
        return view;
    }

    static TextView bold(Context context, String value, float size, int color) {
        TextView view = text(context, value, size, color);
        view.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        return view;
    }

    static LinearLayout column(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        return layout;
    }

    static LinearLayout row(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setGravity(Gravity.CENTER_VERTICAL);
        return layout;
    }

    static LinearLayout card(Context context) {
        LinearLayout card = column(context);
        int padding = dp(context, 18);
        card.setPadding(padding, padding, padding, padding);
        card.setBackground(rounded(CARD, 20, context));
        card.setElevation(dp(context, 1));
        return card;
    }

    static TextView button(Context context, String value, int background, int foreground) {
        TextView button = bold(context, value, 15, foreground);
        button.setGravity(Gravity.CENTER);
        button.setMinHeight(dp(context, 48));
        button.setPadding(dp(context, 18), 0, dp(context, 18), 0);
        GradientDrawable content = rounded(background, 14, context);
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(0x22FFFFFF), content, null));
        button.setClickable(true);
        button.setFocusable(true);
        return button;
    }

    static TextView chip(Context context, String value, int color) {
        TextView chip = text(context, value, 12, color);
        chip.setGravity(Gravity.CENTER);
        chip.setSingleLine(true);
        chip.setPadding(dp(context, 11), dp(context, 7), dp(context, 11), dp(context, 7));
        chip.setBackground(rounded(withAlpha(color, 0.10f), 30, context));
        return chip;
    }

    static EditText input(Context context, String hint) {
        EditText input = new EditText(context);
        input.setTextSize(15);
        input.setTextColor(INK);
        input.setHintTextColor(Color.parseColor("#9AA59F"));
        input.setHint(hint);
        input.setSingleLine(true);
        input.setPadding(dp(context, 14), 0, dp(context, 14), 0);
        input.setBackground(rounded(Color.parseColor("#F4F6F3"), 12, context));
        input.setMinHeight(dp(context, 50));
        return input;
    }

    static EditText multiline(Context context, String hint) {
        EditText input = input(context, hint);
        input.setSingleLine(false);
        input.setMinLines(4);
        input.setMaxLines(8);
        input.setGravity(Gravity.TOP | Gravity.START);
        input.setPadding(dp(context, 14), dp(context, 14), dp(context, 14), dp(context, 14));
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        return input;
    }

    static ProgressBar progress(Context context, int color) {
        ProgressBar progress = new ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal);
        progress.setMax(100);
        progress.setProgressTintList(ColorStateList.valueOf(color));
        progress.setProgressBackgroundTintList(ColorStateList.valueOf(LINE));
        return progress;
    }

    static View divider(Context context) {
        View view = new View(context);
        view.setBackgroundColor(LINE);
        return view;
    }

    static int withAlpha(int color, float alpha) {
        return Color.argb(Math.round(255 * alpha), Color.red(color), Color.green(color), Color.blue(color));
    }

    static LinearLayout.LayoutParams params(Context context, int width, int height) {
        return new LinearLayout.LayoutParams(width, height < 0 ? height : dp(context, height));
    }

    static void add(LinearLayout parent, View child, int width, int height,
                    int left, int top, int right, int bottom) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(width,
                height < 0 ? height : dp(parent.getContext(), height));
        params.setMargins(dp(parent.getContext(), left), dp(parent.getContext(), top),
                dp(parent.getContext(), right), dp(parent.getContext(), bottom));
        parent.addView(child, params);
    }

    static void addWeight(LinearLayout parent, View child, float weight, int height) {
        parent.addView(child, new LinearLayout.LayoutParams(0,
                height < 0 ? height : dp(parent.getContext(), height), weight));
    }

    static String duration(long ms) {
        long minutes = ms / 60000L;
        if (minutes <= 0) return ms > 0 ? "不足1分钟" : "0分钟";
        long hours = minutes / 60;
        long rest = minutes % 60;
        if (hours == 0) return rest + "分钟";
        if (rest == 0) return hours + "小时";
        return hours + "小时" + rest + "分";
    }

    static String shortDuration(long ms) {
        long minutes = ms / 60000L;
        if (minutes < 60) return minutes + "分钟";
        return String.format(Locale.CHINA, "%.1f小时", minutes / 60.0);
    }

    static String clock(long ms) {
        long seconds = Math.max(0, ms / 1000);
        return String.format(Locale.US, "%02d:%02d:%02d", seconds / 3600, (seconds / 60) % 60, seconds % 60);
    }

    static String dateTime(long ms) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(new Date(ms));
    }

    static String dayTime(long ms) {
        return new SimpleDateFormat("M月d日 HH:mm", Locale.CHINA).format(new Date(ms));
    }

    static void toast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }
}
