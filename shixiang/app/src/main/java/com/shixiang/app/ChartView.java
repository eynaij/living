package com.shixiang.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class ChartView extends View {
    private static final int BARS = 0;
    private static final int DONUT = 1;
    private int mode = BARS;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final ArrayList<Long> values = new ArrayList<>();
    private final ArrayList<String> labels = new ArrayList<>();
    private final ArrayList<Integer> colors = new ArrayList<>();
    private long totalMs;

    ChartView(Context context) {
        super(context);
        paint.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.NORMAL));
    }

    void setBars(List<Long> durations, List<String> names) {
        mode = BARS;
        values.clear();
        values.addAll(durations);
        labels.clear();
        labels.addAll(names);
        invalidate();
    }

    void setDonut(List<Long> durations, List<Integer> segmentColors, long total) {
        mode = DONUT;
        values.clear();
        values.addAll(durations);
        colors.clear();
        colors.addAll(segmentColors);
        totalMs = total;
        invalidate();
    }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (mode == DONUT) drawDonut(canvas);
        else drawBars(canvas);
    }

    private void drawBars(Canvas canvas) {
        if (values.isEmpty()) return;
        float width = getWidth();
        float height = getHeight();
        float left = TimeUi.dp(getContext(), 4);
        float right = width - TimeUi.dp(getContext(), 4);
        float top = TimeUi.dp(getContext(), 22);
        float baseline = height - TimeUi.dp(getContext(), 28);
        float chartHeight = baseline - top;
        long max = 0;
        for (long value : values) max = Math.max(max, value);
        paint.setStrokeWidth(TimeUi.dp(getContext(), 1));
        paint.setColor(TimeUi.LINE);
        for (int i = 0; i < 3; i++) {
            float y = top + chartHeight * i / 2f;
            canvas.drawLine(left, y, right, y, paint);
        }
        int count = values.size();
        float slot = (right - left) / count;
        float barWidth = Math.min(TimeUi.dp(getContext(), 26), slot * 0.58f);
        for (int i = 0; i < count; i++) {
            float center = left + slot * (i + 0.5f);
            long value = values.get(i);
            float barHeight = max == 0 ? 0 : chartHeight * value / max;
            if (value > 0) barHeight = Math.max(TimeUi.dp(getContext(), 4), barHeight);
            paint.setColor(value > 0 ? TimeUi.PRIMARY : TimeUi.LINE);
            RectF bar = new RectF(center - barWidth / 2, baseline - Math.max(TimeUi.dp(getContext(), 2), barHeight),
                    center + barWidth / 2, baseline);
            canvas.drawRoundRect(bar, barWidth / 2, barWidth / 2, paint);
            if (value > 0 && count <= 12) {
                paint.setColor(TimeUi.MUTED);
                paint.setTextSize(TimeUi.dp(getContext(), 9));
                paint.setTextAlign(Paint.Align.CENTER);
                String valueLabel = value >= 3600000 ? String.format(Locale.CHINA, "%.1f", value / 3600000.0)
                        : String.valueOf(Math.round(value / 60000.0));
                canvas.drawText(valueLabel, center, Math.max(TimeUi.dp(getContext(), 12), baseline - barHeight - TimeUi.dp(getContext(), 5)), paint);
            }
            boolean showLabel = count <= 12 || (count == 24 ? i % 4 == 0 : i % 5 == 0 || i == count - 1);
            if (showLabel && i < labels.size()) {
                paint.setColor(TimeUi.MUTED);
                paint.setTextSize(TimeUi.dp(getContext(), 10));
                paint.setTextAlign(Paint.Align.CENTER);
                canvas.drawText(labels.get(i), center, height - TimeUi.dp(getContext(), 7), paint);
            }
        }
    }

    private void drawDonut(Canvas canvas) {
        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;
        float radius = Math.min(getWidth(), getHeight()) / 2f - TimeUi.dp(getContext(), 25);
        RectF oval = new RectF(centerX - radius, centerY - radius, centerX + radius, centerY + radius);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(TimeUi.dp(getContext(), 24));
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setColor(TimeUi.LINE);
        canvas.drawArc(oval, 0, 360, false, paint);
        if (totalMs > 0) {
            float start = -90;
            for (int i = 0; i < values.size(); i++) {
                long value = values.get(i);
                if (value <= 0) continue;
                float sweep = value * 360f / totalMs;
                paint.setColor(i < colors.size() ? colors.get(i) : TimeUi.PRIMARY);
                canvas.drawArc(oval, start, Math.max(0.5f, sweep - 1.5f), false, paint);
                start += sweep;
            }
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setColor(TimeUi.MUTED);
        paint.setTextSize(TimeUi.dp(getContext(), 12));
        canvas.drawText("总投入", centerX, centerY - TimeUi.dp(getContext(), 12), paint);
        paint.setColor(TimeUi.INK);
        paint.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD));
        paint.setTextSize(TimeUi.dp(getContext(), 21));
        canvas.drawText(TimeUi.shortDuration(totalMs), centerX, centerY + TimeUi.dp(getContext(), 18), paint);
        paint.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.NORMAL));
    }
}
