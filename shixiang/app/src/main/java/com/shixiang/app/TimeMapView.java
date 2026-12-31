package com.shixiang.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

final class TimeMapView extends View {
    private static final int ROOT = 0;
    private static final int GOAL = 1;
    private static final int ACTIVITY = 2;

    private static final class Node {
        int type;
        String id;
        String title;
        long duration;
        int color;
        RectF rect;
        Node parent;

        Node(int type, String id, String title, long duration, int color, Node parent) {
            this.type = type;
            this.id = id;
            this.title = title;
            this.duration = duration;
            this.color = color;
            this.parent = parent;
        }
    }

    private final Store store;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final ArrayList<Node> nodes = new ArrayList<>();
    private final ScaleGestureDetector scaleDetector;
    private int period;
    private String expandedGoal;
    private float scale = 1;
    private float offsetX;
    private float offsetY;
    private float downX;
    private float downY;
    private float lastX;
    private float lastY;
    private boolean moved;
    private float contentWidth;
    private float contentHeight;
    private boolean initialized;

    TimeMapView(Context context, Store store) {
        super(context);
        this.store = store;
        setBackground(TimeUi.rounded(Color.WHITE, 20, context));
        setClipToOutline(true);
        setContentDescription("目标与事情的思维导图");
        scaleDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() {
            @Override public boolean onScale(ScaleGestureDetector detector) {
                float old = scale;
                scale = Math.max(0.45f, Math.min(2.2f, scale * detector.getScaleFactor()));
                float ratio = scale / old;
                offsetX = detector.getFocusX() - (detector.getFocusX() - offsetX) * ratio;
                offsetY = detector.getFocusY() - (detector.getFocusY() - offsetY) * ratio;
                clampOffset();
                invalidate();
                return true;
            }
        });
        rebuild();
    }

    void setPeriod(int value) {
        period = value;
        rebuild();
        resetTransform();
    }

    void resetView() {
        expandedGoal = null;
        rebuild();
        resetTransform();
    }

    void refreshData() {
        if (expandedGoal != null && store.findGoal(expandedGoal) == null) {
            expandedGoal = null;
        }
        rebuild();
    }

    private long[] range() {
        if (period == 0) return new long[]{0, Long.MAX_VALUE};
        int type;
        if (period == 1) type = TimeUtil.DAY;
        else if (period == 2) type = TimeUtil.WEEK;
        else if (period == 3) type = TimeUtil.MONTH;
        else type = TimeUtil.YEAR;
        TimeUtil.Range range = TimeUtil.range(type, LocalDate.now());
        return new long[]{range.startMs, range.endMs};
    }

    private void rebuild() {
        nodes.clear();
        long[] range = range();
        long total = store.total(range[0], range[1]);
        List<Goal> goals = store.goals();
        float rootWidth = dp(126);
        float rootHeight = dp(64);
        float goalWidth = dp(136);
        float goalHeight = dp(58);
        float leafWidth = dp(146);
        float leafHeight = dp(48);
        float rootX = dp(22);
        float goalX = dp(228);
        float leafX = dp(458);
        float y = dp(30);
        Node root = new Node(ROOT, "root", "我的时间", total, TimeUi.PRIMARY, null);
        nodes.add(root);

        for (Goal goal : goals) {
            boolean expanded = goal.id.equals(expandedGoal);
            List<Store.ActivityTotal> activities = expanded ? store.activityTotals(goal.id, range[0], range[1]) : new ArrayList<>();
            float groupHeight = expanded ? Math.max(1, activities.size()) * dp(65) : dp(58);
            long goalTotal = store.totalForGoal(goal.id, range[0], range[1]);
            Node goalNode = new Node(GOAL, goal.id, goal.title, goalTotal, goal.color, root);
            float goalY = expanded ? y + (groupHeight - goalHeight) / 2 : y;
            goalNode.rect = new RectF(goalX, goalY, goalX + goalWidth, goalY + goalHeight);
            nodes.add(goalNode);
            if (expanded) {
                if (activities.isEmpty()) {
                    Node empty = new Node(ACTIVITY, goal.id + "-empty", "暂无预设事情", 0, goal.color, goalNode);
                    empty.rect = new RectF(leafX, y, leafX + leafWidth, y + leafHeight);
                    nodes.add(empty);
                } else {
                    for (int i = 0; i < activities.size(); i++) {
                        Store.ActivityTotal activity = activities.get(i);
                        Node leaf = new Node(ACTIVITY, goal.id + "-" + activity.name, activity.name,
                                activity.durationMs, goal.color, goalNode);
                        float leafY = y + i * dp(65);
                        leaf.rect = new RectF(leafX, leafY, leafX + leafWidth, leafY + leafHeight);
                        nodes.add(leaf);
                    }
                }
                y += groupHeight + dp(27);
            } else {
                y += dp(83);
            }
        }
        contentHeight = Math.max(dp(390), y + dp(10));
        contentWidth = expandedGoal == null ? dp(390) : dp(630);
        root.rect = new RectF(rootX, contentHeight / 2 - rootHeight / 2,
                rootX + rootWidth, contentHeight / 2 + rootHeight / 2);
        invalidate();
    }

    @Override protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (!initialized && w > 0 && h > 0) {
            initialized = true;
            resetTransform();
        }
    }

    private void resetTransform() {
        if (getWidth() == 0 || getHeight() == 0) return;
        scale = Math.max(0.45f, Math.min(1f, (getWidth() - dp(8)) / contentWidth));
        offsetX = dp(4);
        float scaledHeight = contentHeight * scale;
        offsetY = scaledHeight < getHeight() ? (getHeight() - scaledHeight) / 2 : dp(8);
        invalidate();
    }

    private void focusExpanded() {
        scale = Math.max(0.78f, Math.min(0.9f, getWidth() / dp(410)));
        offsetX = -dp(184) * scale;
        float scaledHeight = contentHeight * scale;
        offsetY = scaledHeight < getHeight() ? (getHeight() - scaledHeight) / 2 : dp(8);
        clampOffset();
    }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(offsetX, offsetY);
        canvas.scale(scale, scale);
        for (Node node : nodes) {
            if (node.parent == null) continue;
            paint.setColor(TimeUi.withAlpha(node.color, 0.38f));
            paint.setStrokeWidth(dp(node.type == GOAL ? 2.4f : 1.6f));
            paint.setStyle(Paint.Style.STROKE);
            float startX = node.parent.rect.right;
            float startY = node.parent.rect.centerY();
            float endX = node.rect.left;
            float endY = node.rect.centerY();
            float middle = (startX + endX) / 2;
            Path path = new Path();
            path.moveTo(startX, startY);
            path.cubicTo(middle, startY, middle, endY, endX, endY);
            canvas.drawPath(path, paint);
        }
        for (Node node : nodes) drawNode(canvas, node);
        canvas.restore();
    }

    private void drawNode(Canvas canvas, Node node) {
        paint.setStyle(Paint.Style.FILL);
        if (node.type == ROOT) {
            paint.setColor(TimeUi.PRIMARY);
            canvas.drawRoundRect(node.rect, dp(18), dp(18), paint);
            text(canvas, node.title, node.rect.centerX(), node.rect.centerY() - dp(8), 17, Color.WHITE, true);
            text(canvas, TimeUi.shortDuration(node.duration), node.rect.centerX(), node.rect.centerY() + dp(16), 11,
                    Color.parseColor("#DDF3E9"), false);
        } else if (node.type == GOAL) {
            paint.setColor(Color.WHITE);
            canvas.drawRoundRect(node.rect, dp(16), dp(16), paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(dp(1.8f));
            paint.setColor(TimeUi.withAlpha(node.color, 0.65f));
            canvas.drawRoundRect(node.rect, dp(16), dp(16), paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(node.color);
            canvas.drawCircle(node.rect.left + dp(13), node.rect.centerY(), dp(4), paint);
            text(canvas, fit(node.title, 15, node.rect.width() - dp(32)), node.rect.centerX() + dp(4),
                    node.rect.centerY() - dp(7), 15, TimeUi.INK, true);
            String duration = TimeUi.shortDuration(node.duration) + (node.id.equals(expandedGoal) ? "  ·  收起" : "  ·  展开");
            text(canvas, duration, node.rect.centerX() + dp(4), node.rect.centerY() + dp(15), 10, node.color, false);
        } else {
            paint.setColor(TimeUi.withAlpha(node.color, 0.09f));
            canvas.drawRoundRect(node.rect, dp(13), dp(13), paint);
            text(canvas, fit(node.title, 13, node.rect.width() - dp(20)), node.rect.centerX(),
                    node.rect.centerY() - dp(5), 13, TimeUi.INK, false);
            text(canvas, node.duration == 0 ? "尚未记录" : TimeUi.shortDuration(node.duration), node.rect.centerX(),
                    node.rect.centerY() + dp(14), 10, TimeUi.MUTED, false);
        }
    }

    private void text(Canvas canvas, String value, float x, float y, float size, int color, boolean bold) {
        textPaint.setTextSize(dp(size));
        textPaint.setColor(color);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(android.graphics.Typeface.create("sans-serif", bold ? android.graphics.Typeface.BOLD : android.graphics.Typeface.NORMAL));
        Paint.FontMetrics metrics = textPaint.getFontMetrics();
        canvas.drawText(value, x, y - (metrics.ascent + metrics.descent) / 2, textPaint);
    }

    private String fit(String value, float size, float width) {
        textPaint.setTextSize(dp(size));
        if (textPaint.measureText(value) <= width) return value;
        int length = value.length();
        while (length > 1 && textPaint.measureText(value.substring(0, length) + "…") > width) length--;
        return value.substring(0, length) + "…";
    }

    @Override public boolean onTouchEvent(MotionEvent event) {
        scaleDetector.onTouchEvent(event);
        if (event.getActionMasked() == MotionEvent.ACTION_DOWN) {
            downX = lastX = event.getX();
            downY = lastY = event.getY();
            moved = false;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (event.getActionMasked() == MotionEvent.ACTION_POINTER_DOWN) {
            moved = true;
        } else if (event.getActionMasked() == MotionEvent.ACTION_MOVE && !scaleDetector.isInProgress()) {
            float x = event.getX();
            float y = event.getY();
            if (Math.abs(x - downX) > dp(7) || Math.abs(y - downY) > dp(7)) moved = true;
            if (moved && event.getPointerCount() == 1) {
                offsetX += x - lastX;
                offsetY += y - lastY;
                clampOffset();
                invalidate();
            }
            lastX = x;
            lastY = y;
        } else if (event.getActionMasked() == MotionEvent.ACTION_UP) {
            if (!moved && !scaleDetector.isInProgress()) {
                handleTap(event.getX(), event.getY());
                performClick();
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (event.getActionMasked() == MotionEvent.ACTION_CANCEL) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return true;
    }

    @Override public boolean performClick() {
        super.performClick();
        return true;
    }

    private void handleTap(float x, float y) {
        float contentX = (x - offsetX) / scale;
        float contentY = (y - offsetY) / scale;
        for (int i = nodes.size() - 1; i >= 0; i--) {
            Node node = nodes.get(i);
            if (!node.rect.contains(contentX, contentY)) continue;
            if (node.type == GOAL) {
                if (node.id.equals(expandedGoal)) {
                    expandedGoal = null;
                    rebuild();
                    resetTransform();
                } else {
                    expandedGoal = node.id;
                    rebuild();
                    focusExpanded();
                    invalidate();
                }
            } else if (node.type == ACTIVITY && node.duration > 0) {
                TimeUi.toast(getContext(), node.title + " · " + TimeUi.duration(node.duration));
            } else if (node.type == ROOT) {
                resetView();
            }
            return;
        }
    }

    private void clampOffset() {
        float horizontalMargin = dp(8);
        float scaledWidth = contentWidth * scale;
        float minX = scaledWidth <= getWidth() ? horizontalMargin : getWidth() - scaledWidth - horizontalMargin;
        float maxX = scaledWidth <= getWidth() ? getWidth() - scaledWidth - horizontalMargin : horizontalMargin;
        offsetX = Math.max(minX, Math.min(maxX, offsetX));
        float scaledHeight = contentHeight * scale;
        float minY = scaledHeight <= getHeight() ? horizontalMargin : getHeight() - scaledHeight - horizontalMargin;
        float maxY = scaledHeight <= getHeight() ? getHeight() - scaledHeight - horizontalMargin : horizontalMargin;
        offsetY = Math.max(minY, Math.min(maxY, offsetY));
    }

    private float dp(float value) {
        return TimeUi.dp(getContext(), value);
    }
}
