package com.shixu.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

/** 大类分布的环形图。 */
public final class PieChartView extends View {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF ring = new RectF();
    private final ArrayList<Long> values = new ArrayList<>();
    private final ArrayList<Integer> colors = new ArrayList<>();
    private String title = "";
    private String value = "";

    public PieChartView(Context context) {
        super(context);
    }

    public void setData(List<Long> values, List<Integer> colors, String title, String value) {
        this.values.clear();
        this.values.addAll(values);
        this.colors.clear();
        this.colors.addAll(colors);
        this.title = title;
        this.value = value;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        float size = Math.min(width, height) - Ui.dp(getContext(), 8);
        float centerX = width / 2f;
        float centerY = height / 2f;
        float outer = size / 2f;
        float thickness = Math.max(Ui.dp(getContext(), 16), outer * 0.30f);
        float radius = outer - thickness / 2f;
        ring.set(centerX - radius, centerY - radius, centerX + radius, centerY + radius);

        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(thickness);
        paint.setColor(0xFFF0F2EE);
        canvas.drawCircle(centerX, centerY, radius, paint);

        long total = 0L;
        for (Long item : values) {
            if (item != null && item > 0) {
                total += item;
            }
        }
        if (total > 0) {
            float start = -90f;
            float gap = values.size() > 1 ? 1.5f : 0f;
            for (int i = 0; i < values.size(); i++) {
                long item = values.get(i);
                if (item <= 0) {
                    continue;
                }
                float sweep = 360f * item / total;
                paint.setColor(colors.get(i));
                canvas.drawArc(ring, start + gap / 2f, Math.max(sweep - gap, 0.5f), false, paint);
                start += sweep;
            }
        }

        paint.setStyle(Paint.Style.FILL);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        paint.setColor(Theme.MUTED);
        paint.setTextSize(Ui.sp(getContext(), 10f));
        canvas.drawText(title, centerX, centerY - Ui.dp(getContext(), 3), paint);

        paint.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        paint.setColor(Theme.INK);
        paint.setTextSize(Ui.sp(getContext(), 14f));
        canvas.drawText(value, centerX, centerY + Ui.dp(getContext(), 16), paint);
    }
}
