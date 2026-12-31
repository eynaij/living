package com.shixu.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.shixu.data.Event;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Locale;

/** 视图与格式化工具，所有界面共用的最小实现。 */
public final class Ui {

    private Ui() {
    }

    public static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    public static float sp(Context context, float value) {
        return value * context.getResources().getDisplayMetrics().scaledDensity;
    }

    public static LinearLayout column(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        return layout;
    }

    public static LinearLayout row(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setGravity(Gravity.CENTER_VERTICAL);
        return layout;
    }

    public static TextView text(Context context, CharSequence value, float size, int color) {
        TextView view = new TextView(context);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER_VERTICAL);
        view.setLineSpacing(0.0f, 1.12f);
        return view;
    }

    public static TextView strong(Context context, CharSequence value, float size, int color) {
        TextView view = text(context, value, size, color);
        view.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        return view;
    }

    public static void add(ViewGroup parent, View child, int width, int height,
                           float left, float top, float right, float bottom) {
        Context context = parent.getContext();
        if (height >= 0) {
            height = dp(context, height);
        }
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(width, height);
        params.setMargins(dp(context, left), dp(context, top), dp(context, right), dp(context, bottom));
        parent.addView(child, params);
    }

    public static LinearLayout card(Context context) {
        LinearLayout layout = column(context);
        int padding = dp(context, 16);
        layout.setPadding(padding, padding, padding, padding);
        layout.setBackground(shape(Theme.SURFACE, Theme.R_CARD, context));
        return layout;
    }

    public static GradientDrawable shape(int color, float radius, Context context) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(context, radius));
        return drawable;
    }

    public static GradientDrawable outlined(int fill, int strokeColor, float radius, Context context) {
        GradientDrawable drawable = shape(fill, radius, context);
        drawable.setStroke(dp(context, 1f), strokeColor);
        return drawable;
    }

    /** 主按钮：实底，深色文字或白字。 */
    public static TextView button(Activity activity, CharSequence label, int background, int foreground) {
        TextView view = strong(activity, label, Theme.BODY + 0.5f, foreground);
        view.setGravity(Gravity.CENTER);
        view.setClickable(true);
        view.setFocusable(true);
        view.setSingleLine(true);
        view.setEllipsize(TextUtils.TruncateAt.END);
        view.setPadding(dp(activity, 14), 0, dp(activity, 14), 0);
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(0x1F1C2B27),
                shape(background, Theme.R_CONTROL, activity), null));
        return view;
    }

    /** 字段式按钮：浅底、左对齐，用于选择时间等。 */
    public static TextView field(Activity activity, CharSequence label) {
        TextView view = text(activity, label, Theme.ITEM, Theme.INK);
        view.setClickable(true);
        view.setFocusable(true);
        view.setSingleLine(true);
        view.setPadding(dp(activity, 14), 0, dp(activity, 14), 0);
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(0x1F1C2B27),
                shape(Theme.FIELD, Theme.R_INNER, activity), null));
        return view;
    }

    /** 小标签：淡绿底、圆角，用于预设事情等轻量信息。 */
    public static TextView pill(Context context, CharSequence label) {
        TextView view = text(context, label, Theme.META, Theme.ACCENT);
        view.setGravity(Gravity.CENTER);
        view.setSingleLine(true);
        view.setPadding(dp(context, 10), dp(context, 5), dp(context, 10), dp(context, 5));
        view.setBackground(shape(Theme.ACCENT_SOFT, 20f, context));
        return view;
    }

    public static EditText input(Context context, String hint) {
        EditText view = new EditText(context);
        view.setTextSize(Theme.ITEM);
        view.setTextColor(Theme.INK);
        view.setHintTextColor(Theme.HINT);
        view.setHint(hint);
        view.setSingleLine(true);
        view.setPadding(dp(context, 12), 0, dp(context, 12), 0);
        view.setBackground(shape(Theme.FIELD, Theme.R_INNER, context));
        view.setMinHeight(dp(context, 46));
        return view;
    }

    /** 联想输入框：补录时直接列出已创建的事件。 */
    public static AutoCompleteTextView autocomplete(Context context, String hint) {
        AutoCompleteTextView view = new AutoCompleteTextView(context);
        view.setTextSize(Theme.ITEM);
        view.setTextColor(Theme.INK);
        view.setHintTextColor(Theme.HINT);
        view.setHint(hint);
        view.setSingleLine(true);
        view.setThreshold(1);
        view.setPadding(dp(context, 12), 0, dp(context, 12), 0);
        view.setBackground(shape(Theme.FIELD, Theme.R_INNER, context));
        view.setMinHeight(dp(context, 46));
        return view;
    }

    public static EditText textArea(Context context, String hint) {
        EditText view = input(context, hint);
        view.setSingleLine(false);
        view.setMinLines(4);
        view.setMaxLines(8);
        view.setGravity(Gravity.TOP | Gravity.START);
        view.setPadding(dp(context, 12), dp(context, 12), dp(context, 12), dp(context, 12));
        view.setInputType(android.text.InputType.TYPE_CLASS_TEXT
                | android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        return view;
    }

    public static Spinner spinner(Context context, List<String> items) {
        final Context ctx = context;
        Spinner spinner = new Spinner(context);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(context,
                android.R.layout.simple_spinner_item, items) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView view = (TextView) super.getView(position, convertView, parent);
                view.setTextSize(Theme.ITEM);
                view.setTextColor(Theme.INK);
                view.setPadding(dp(ctx, 12), 0, 0, 0);
                return view;
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                TextView view = (TextView) super.getDropDownView(position, convertView, parent);
                view.setTextSize(Theme.ITEM);
                view.setTextColor(Theme.INK);
                view.setPadding(dp(ctx, 14), dp(ctx, 8), dp(ctx, 14), dp(ctx, 8));
                return view;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setBackground(outlined(Theme.SURFACE, Theme.LINE, Theme.R_INNER, context));
        spinner.setPadding(dp(context, 10), 0, dp(context, 10), 0);
        return spinner;
    }

    /** 输入框联想列表：与正文字号保持一致。 */
    public static ArrayAdapter<String> dropdown(Context context, List<String> items) {
        final Context ctx = context;
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(context,
                android.R.layout.simple_dropdown_item_1line, items) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView view = (TextView) super.getView(position, convertView, parent);
                view.setTextSize(13.5f);
                view.setTextColor(Theme.INK);
                view.setPadding(dp(ctx, 14), dp(ctx, 10), dp(ctx, 14), dp(ctx, 10));
                return view;
            }
        };
        return adapter;
    }

    /** 事件联想列表：每一项用其所属大类的颜色显示。 */
    public static ArrayAdapter<Event> eventDropdown(Context context, List<Event> events,
                                                    final Map<String, Integer> colors) {
        final Context ctx = context;
        ArrayAdapter<Event> adapter = new ArrayAdapter<Event>(context,
                android.R.layout.simple_dropdown_item_1line, events) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView view = (TextView) super.getView(position, convertView, parent);
                Event item = getItem(position);
                Integer color = item == null ? null : colors.get(item.goalId);
                view.setTextSize(13.5f);
                view.setTextColor(color == null ? Theme.INK : color);
                view.setPadding(dp(ctx, 14), dp(ctx, 10), dp(ctx, 14), dp(ctx, 10));
                return view;
            }
        };
        return adapter;
    }

    public static String dateTimeCn(long millis) {
        return new SimpleDateFormat("yyyy年M月d日 HH:mm", Locale.CHINA).format(new Date(millis));
    }

    public static ProgressBar progress(Context context, int color) {
        ProgressBar bar = new ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal);
        bar.setMax(100);
        bar.setProgressTintList(ColorStateList.valueOf(color));
        bar.setProgressBackgroundTintList(ColorStateList.valueOf(Theme.LINE));
        return bar;
    }

    public static View divider(Context context) {
        View view = new View(context);
        view.setBackgroundColor(Theme.LINE);
        return view;
    }

    public static int alpha(int color, float factor) {
        return android.graphics.Color.argb(Math.round(factor * 255.0f),
                android.graphics.Color.red(color),
                android.graphics.Color.green(color),
                android.graphics.Color.blue(color));
    }

    public static String clock(long millis) {
        long seconds = Math.max(0L, millis / 1000);
        return String.format(Locale.US, "%02d:%02d:%02d",
                seconds / 3600, (seconds / 60) % 60, seconds % 60);
    }

    public static String dateTime(long millis) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(new Date(millis));
    }

    public static String duration(long millis) {
        long minutes = millis / 60000;
        if (minutes <= 0) {
            return millis > 0 ? "不足1分钟" : "0分钟";
        }
        long hours = minutes / 60;
        long rest = minutes % 60;
        if (hours == 0) {
            return rest + "分钟";
        }
        if (rest == 0) {
            return hours + "小时";
        }
        return hours + "小时" + rest + "分";
    }

    public static String shortDuration(long millis) {
        long minutes = millis / 60000;
        if (minutes >= 60) {
            return String.format(Locale.CHINA, "%.1f小时", minutes / 60.0d);
        }
        return minutes + "分钟";
    }

    public static void toast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }
}
