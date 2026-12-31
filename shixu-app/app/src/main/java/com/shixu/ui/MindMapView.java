package com.shixu.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

import com.shixu.data.ActivitySum;
import com.shixu.data.Goal;
import com.shixu.data.Period;
import com.shixu.data.Store;

import java.time.LocalDate;
import java.util.ArrayList;

/** 目标思维导图：中心 → 目标 → 预设事情，支持拖动与缩放。 */
public final class MindMapView extends View {

    private final Store store;
    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final ArrayList<MindMapNode> nodes = new ArrayList<>();
    private final ScaleGestureDetector scaleDetector;

    private int filter;
    private final java.util.HashSet<String> collapsedGoals = new java.util.HashSet<>();

    private float scale = 1.0f;
    private float offsetX;
    private float offsetY;

    private float downX;
    private float downY;
    private float lastX;
    private float lastY;
    private boolean dragging;

    private float contentWidth;
    private float contentHeight;
    private boolean centered;

    public MindMapView(Context context, Store store) {
        super(context);
        this.store = store;
        setBackground(Ui.shape(Theme.SURFACE, Theme.R_CARD, context));
        setClipToOutline(true);
        setContentDescription("目标与事情的思维导图");
        this.scaleDetector = new ScaleGestureDetector(context,
                new ScaleGestureDetector.SimpleOnScaleGestureListener() {
                    @Override
                    public boolean onScale(ScaleGestureDetector detector) {
                        float previous = scale;
                        scale = Math.max(0.45f, Math.min(2.2f, detector.getScaleFactor() * previous));
                        float ratio = scale / previous;
                        offsetX = detector.getFocusX() - (detector.getFocusX() - offsetX) * ratio;
                        offsetY = detector.getFocusY() - (detector.getFocusY() - offsetY) * ratio;
                        clampOffset();
                        invalidate();
                        return true;
                    }
                });
        layoutNodes();
    }

    public void setFilter(int filter) {
        this.filter = filter;
        layoutNodes();
        centerView();
    }

    public void reset() {
        collapsedGoals.clear();
        layoutNodes();
        centerView();
    }

    private float px(float value) {
        return Ui.dp(getContext(), value);
    }

    /** 重新计算节点位置。 */
    private void layoutNodes() {
        nodes.clear();
        long from;
        long to;
        if (filter == 0) {
            from = 0L;
            to = Long.MAX_VALUE;
        } else {
            int tab = filter == 1 ? Periods.DAY : filter == 2 ? Periods.WEEK
                    : filter == 3 ? Periods.MONTH : Periods.YEAR;
            Period period = Periods.of(tab, LocalDate.now());
            from = period.from;
            to = period.to;
        }

        float rootWidth = px(116);
        float rootHeight = px(58);
        float goalWidth = px(126);
        float goalHeight = px(54);
        float activityWidth = px(134);
        float activityHeight = px(44);
        float goalX = px(210);
        float activityX = px(420);
        float cursor = px(28);

        MindMapNode root = new MindMapNode(MindMapNode.ROOT, "root", "我的时间",
                store.total(from, to), Theme.ACCENT, null);
        nodes.add(root);

        for (Goal goal : store.activeGoals()) {
            // 默认全部展开，仅用户手动收起的才折叠
            boolean expanded = !collapsedGoals.contains(goal.id);
            ArrayList<ActivitySum> activities = expanded
                    ? store.activities(goal.id, from, to) : new ArrayList<>();
            float block = expanded ? px(60) * Math.max(1, activities.size()) : goalHeight;

            MindMapNode goalNode = new MindMapNode(MindMapNode.GOAL, goal.id, goal.name,
                    store.totalFor(goal.id, from, to), goal.color, root);
            float goalY = expanded ? cursor + (block - goalHeight) / 2.0f : cursor;
            goalNode.rect = new RectF(goalX, goalY, goalX + goalWidth, goalY + goalHeight);
            nodes.add(goalNode);

            if (expanded) {
                if (activities.isEmpty()) {
                    MindMapNode empty = new MindMapNode(MindMapNode.ACTIVITY, goal.id + "-empty",
                            "暂无预设事情", 0L, goal.color, goalNode);
                    empty.rect = new RectF(activityX, cursor, activityX + activityWidth,
                            cursor + activityHeight);
                    nodes.add(empty);
                } else {
                    for (int i = 0; i < activities.size(); i++) {
                        ActivitySum item = activities.get(i);
                        MindMapNode node = new MindMapNode(MindMapNode.ACTIVITY,
                                goal.id + "-" + item.name, item.name, item.millis, goal.color, goalNode);
                        float top = cursor + px(60) * i;
                        node.rect = new RectF(activityX, top, activityX + activityWidth,
                                top + activityHeight);
                        nodes.add(node);
                    }
                }
                cursor += block + px(25);
            } else {
                cursor += goalHeight + px(24);
            }
        }

        contentHeight = Math.max(px(360), px(10) + cursor);
        contentWidth = px(580);
        float centerY = contentHeight / 2.0f;
        root.rect = new RectF(px(18), centerY - rootHeight / 2.0f, px(18) + rootWidth,
                centerY + rootHeight / 2.0f);
        invalidate();
    }

    /** 铺满视图的初始缩放与居中。 */
    private void centerView() {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        scale = Math.max(0.45f, Math.min(1.0f, (getWidth() - px(8)) / contentWidth));
        offsetX = px(4);
        float scaledHeight = contentHeight * scale;
        offsetY = scaledHeight < getHeight() ? (getHeight() - scaledHeight) / 2.0f : px(8);
        invalidate();
    }

    private void clampOffset() {
        float margin = px(8);
        float scaledWidth = contentWidth * scale;
        float scaledHeight = contentHeight * scale;
        offsetX = Math.max(scaledWidth <= getWidth() ? margin : (getWidth() - scaledWidth) - margin,
                Math.min(scaledWidth <= getWidth() ? (getWidth() - scaledWidth) - margin : margin, offsetX));
        offsetY = Math.max(scaledHeight <= getHeight() ? margin : (getHeight() - scaledHeight) - margin,
                Math.min(scaledHeight <= getHeight() ? (getHeight() - scaledHeight) - margin : margin, offsetY));
    }

    private String ellipsize(String text, float sizeSp, float maxWidth) {
        textPaint.setTextSize(Ui.sp(getContext(), sizeSp));
        if (textPaint.measureText(text) <= maxWidth) {
            return text;
        }
        int length = text.length();
        while (length > 1 && textPaint.measureText(text.substring(0, length) + "…") > maxWidth) {
            length--;
        }
        return text.substring(0, length) + "…";
    }

    private void drawLabel(Canvas canvas, String text, float x, float y, float sizeSp,
                           int color, boolean bold) {
        textPaint.setTextSize(Ui.sp(getContext(), sizeSp));
        textPaint.setColor(color);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        Paint.FontMetrics metrics = textPaint.getFontMetrics();
        canvas.drawText(text, x, y - (metrics.ascent + metrics.descent) / 2.0f, textPaint);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(offsetX, offsetY);
        canvas.scale(scale, scale);

        for (MindMapNode node : nodes) {
            if (node.parent == null) {
                continue;
            }
            fill.setColor(Ui.alpha(node.color, 0.35f));
            fill.setStrokeWidth(px(node.type == MindMapNode.GOAL ? 1.8f : 1.3f));
            fill.setStyle(Paint.Style.STROKE);
            RectF from = node.parent.rect;
            RectF to = node.rect;
            float midX = (from.right + to.left) / 2.0f;
            Path path = new Path();
            path.moveTo(from.right, from.centerY());
            path.cubicTo(midX, from.centerY(), midX, to.centerY(), to.left, to.centerY());
            canvas.drawPath(path, fill);
        }

        for (MindMapNode node : nodes) {
            RectF rect = node.rect;
            fill.setStyle(Paint.Style.FILL);
            if (node.type == MindMapNode.ROOT) {
                fill.setColor(Theme.ACCENT);
                canvas.drawRoundRect(rect, px(14), px(14), fill);
                drawLabel(canvas, node.label, rect.centerX(), rect.centerY() - px(7), 15f,
                        Color.WHITE, true);
                drawLabel(canvas, Ui.shortDuration(node.millis), rect.centerX(),
                        rect.centerY() + px(12), 9.5f, Theme.ON_ACCENT_MUTED, false);
            } else if (node.type == MindMapNode.GOAL) {
                fill.setColor(Theme.SURFACE);
                canvas.drawRoundRect(rect, px(12), px(12), fill);
                fill.setStyle(Paint.Style.STROKE);
                fill.setStrokeWidth(px(1.4f));
                fill.setColor(Ui.alpha(node.color, 0.55f));
                canvas.drawRoundRect(rect, px(12), px(12), fill);
                fill.setStyle(Paint.Style.FILL);
                fill.setColor(node.color);
                canvas.drawCircle(rect.left + px(12), rect.centerY(), px(3.5f), fill);
                drawLabel(canvas, ellipsize(node.label, 13f, rect.width() - px(34)),
                        rect.centerX() + px(4), rect.centerY() - px(7), 13f, Theme.INK, true);
                String hint = Ui.shortDuration(node.millis)
                        + (collapsedGoals.contains(node.id) ? "  ·  展开" : "  ·  收起");
                drawLabel(canvas, hint, rect.centerX() + px(4), rect.centerY() + px(9), 9f,
                        node.color, false);
            } else {
                fill.setColor(Ui.alpha(node.color, 0.09f));
                canvas.drawRoundRect(rect, px(10), px(10), fill);
                drawLabel(canvas, ellipsize(node.label, 11.5f, rect.width() - px(18)),
                        rect.centerX(), rect.centerY() - px(5), 11.5f, Theme.INK, false);
                drawLabel(canvas, node.millis == 0 ? "尚未记录" : Ui.shortDuration(node.millis),
                        rect.centerX(), rect.centerY() + px(10), 9f, Theme.MUTED, false);
            }
        }
        canvas.restore();
    }

    @Override
    protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        if (centered || width <= 0 || height <= 0) {
            return;
        }
        centered = true;
        centerView();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        scaleDetector.onTouchEvent(event);
        int action = event.getActionMasked();
        if (action == MotionEvent.ACTION_DOWN) {
            downX = event.getX();
            lastX = downX;
            downY = event.getY();
            lastY = downY;
            dragging = false;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            return true;
        }
        if (action == MotionEvent.ACTION_POINTER_DOWN) {
            dragging = true;
            return true;
        }
        if (action == MotionEvent.ACTION_MOVE && !scaleDetector.isInProgress()) {
            float x = event.getX();
            float y = event.getY();
            if (Math.abs(x - downX) > px(6) || Math.abs(y - downY) > px(6)) {
                dragging = true;
            }
            if (dragging && event.getPointerCount() == 1) {
                offsetX += x - lastX;
                offsetY += y - lastY;
                clampOffset();
                invalidate();
            }
            lastX = x;
            lastY = y;
            return true;
        }
        if (action == MotionEvent.ACTION_CANCEL) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            return true;
        }
        if (action == MotionEvent.ACTION_UP) {
            if (!dragging && !scaleDetector.isInProgress()) {
                tap(event.getX(), event.getY());
            }
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            performClick();
            return true;
        }
        return true;
    }

    private void tap(float screenX, float screenY) {
        float x = (screenX - offsetX) / scale;
        float y = (screenY - offsetY) / scale;
        for (int i = nodes.size() - 1; i >= 0; i--) {
            MindMapNode node = nodes.get(i);
            if (!node.rect.contains(x, y)) {
                continue;
            }
            if (node.type == MindMapNode.GOAL) {
                if (collapsedGoals.contains(node.id)) {
                    collapsedGoals.remove(node.id);
                    layoutNodes();
                    centerView();
                } else {
                    collapsedGoals.add(node.id);
                    layoutNodes();
                    scale = Math.max(0.78f, Math.min(0.9f, getWidth() / px(400)));
                    offsetX = -px(160) * scale;
                    float scaledHeight = contentHeight * scale;
                    offsetY = scaledHeight < getHeight()
                            ? (getHeight() - scaledHeight) / 2.0f : px(8);
                    clampOffset();
                    invalidate();
                }
            } else if (node.type == MindMapNode.ACTIVITY && node.millis > 0) {
                Ui.toast(getContext(), node.label + " · " + Ui.duration(node.millis));
            } else if (node.type == MindMapNode.ROOT) {
                collapsedGoals.clear();
                layoutNodes();
                centerView();
            }
            return;
        }
    }

    @Override
    public boolean performClick() {
        super.performClick();
        return true;
    }
}
