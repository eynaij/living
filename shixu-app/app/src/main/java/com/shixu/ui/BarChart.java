package com.shixu.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** 轻量柱状图：投入节奏与目标分布共用。 */
public final class BarChart extends View {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final ArrayList<Long> values = new ArrayList<>();
    private final ArrayList<String> labels = new ArrayList<>();
    private final ArrayList<Integer> colors = new ArrayList<>();
    private long total;
    private boolean goalMode;
    private boolean hours;

    public BarChart(Context context) {
        super(context);
        paint.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
    }

    public void setGoalMode(boolean goalMode) {
        this.goalMode = goalMode;
    }

    public void setUnitHours(boolean hours) {
        this.hours = hours;
    }

    public void setData(List<Long> values, List<String> labels, List<Integer> colors, long total) {
        this.values.clear();
        this.values.addAll(values);
        this.labels.clear();
        this.labels.addAll(labels);
        this.colors.clear();
        this.colors.addAll(colors);
        this.total = total;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int count = values.size();
        if (count == 0) {
            return;
        }
        Context context = getContext();
        float bottom = getHeight() - Ui.dp(context, 16);
        float top = Ui.dp(context, 14);
        float slot = getWidth() / (float) count;
        float barWidth = Math.min(Ui.dp(context, 16), slot * 0.52f);

        long max = 1L;
        for (Long value : values) {
            max = Math.max(max, value);
        }

        paint.setColor(Theme.LINE);
        canvas.drawRect(0, bottom, getWidth(), bottom + 1f, paint);

        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));

        int every = count > 14 ? 3 : 1;
        for (int i = 0; i < count; i++) {
            long value = values.get(i);
            float centerX = slot * i + slot / 2.0f;
            float height = (bottom - top) * ((float) value / max);
            if (value > 0) {
                height = Math.max(height, Ui.dp(context, 2));
            }
            RectF bar = new RectF(centerX - barWidth / 2.0f, bottom - height,
                    centerX + barWidth / 2.0f, bottom);
            paint.setColor(goalMode && i < colors.size() ? colors.get(i) : Theme.ACCENT);
            canvas.drawRoundRect(bar, Ui.dp(context, 3), Ui.dp(context, 3), paint);

            paint.setColor(Theme.MUTED);
            paint.setTextSize(Ui.sp(context, 9f));
            if (value > 0 && (count <= 12 || i % every == 0)) {
                canvas.drawText(valueText(value), centerX, bottom - height - Ui.dp(context, 4), paint);
            }
            if (i % every == 0) {
                String label = fit(labels.size() > i ? labels.get(i) : "", slot - Ui.dp(context, 2));
                canvas.drawText(label, centerX, bottom + Ui.dp(context, 12), paint);
            }
        }
    }

    private String valueText(long value) {
        if (goalMode) {
            return total == 0 ? "" : Math.round(value * 100.0f / total) + "%";
        }
        if (hours) {
            return String.format(Locale.CHINA, "%.1f", value / 3600000.0f);
        }
        return String.valueOf(value / 60000L);
    }

    private String fit(String text, float maxWidth) {
        if (text.isEmpty() || paint.measureText(text) <= maxWidth) {
            return text;
        }
        int length = text.length();
        while (length > 1 && paint.measureText(text.substring(0, length) + "…") > maxWidth) {
            length--;
        }
        return text.substring(0, length) + "…";
    }
}
