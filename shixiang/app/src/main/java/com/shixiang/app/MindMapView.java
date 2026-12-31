package com.shixiang.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class MindMapView extends View {
    public interface OnNodeTapListener {
        void onNodeTap(String nodeId);
    }

    private static final int KIND_ROOT = 0;
    private static final int KIND_LONG = 1;
    private static final int KIND_SHORT = 2;
    private static final int KIND_TASK = 3;

    private static final float MIN_SCALE = 0.3f;
    private static final float MAX_SCALE = 3.0f;
    private static final String ROOT_ID = "__root__";

    private static final class Node {
        String id = "";
        String kindKey = "";
        String title = "";
        String fullTitle = "";
        int kind;
        float x;
        float y;
        float w;
        float h;
        int fill;
        int stroke;
        int textColor;
    }

    private static final class Edge {
        String fromId = "";
        String toId = "";
        Node a;
        Node b;
        String label = "";
        boolean rootEdge;
        int color;
    }

    private final float density;
    private final ArrayList<Node> nodes = new ArrayList<>();
    private final ArrayList<Edge> edges = new ArrayList<>();
    private final Map<String, float[]> posCache = new HashMap<>();
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint nodePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint edgePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint arrowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint labelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint labelBgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint hintPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();
    private final RectF rect = new RectF();

    private final ScaleGestureDetector scaleDetector;
    private final GestureDetector gestureDetector;

    private float scale = 1f;
    private float tx = 0f;
    private float ty = 0f;
    private boolean viewReady = false;
    private boolean fitPending = true;
    private boolean scaling = false;
    private String signature = "";
    private OnNodeTapListener tapListener;

    public MindMapView(Context context) {
        super(context);
        density = context.getResources().getDisplayMetrics().density;
        setClickable(true);
        setFocusable(true);

        labelPaint.setTextSize(9.5f);
        labelPaint.setTypeface(Ui.medium());
        labelPaint.setTextAlign(Paint.Align.CENTER);

        hintPaint.setTextSize(13f);
        hintPaint.setTextAlign(Paint.Align.CENTER);
        hintPaint.setColor(Ui.MUTED);

        gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDown(MotionEvent e) {
                return true;
            }

            @Override
            public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
                if (!scaling) {
                    tx -= distanceX;
                    ty -= distanceY;
                    invalidate();
                }
                return true;
            }

            @Override
            public boolean onSingleTapUp(MotionEvent e) {
                handleTap(e.getX(), e.getY());
                return true;
            }
        });

        scaleDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() {
            @Override
            public boolean onScaleBegin(ScaleGestureDetector detector) {
                scaling = true;
                return true;
            }

            @Override
            public boolean onScale(ScaleGestureDetector detector) {
                float factor = detector.getScaleFactor();
                float next = clamp(scale * factor, MIN_SCALE, MAX_SCALE);
                if (scale <= 0f) {
                    return true;
                }
                float fx = detector.getFocusX();
                float fy = detector.getFocusY();
                float ratio = next / scale;
                tx = fx - (fx - tx) * ratio;
                ty = fy - (fy - ty) * ratio;
                scale = next;
                invalidate();
                return true;
            }

            @Override
            public void onScaleEnd(ScaleGestureDetector detector) {
                scaling = false;
            }
        });
    }

    public void setOnNodeTapListener(OnNodeTapListener listener) {
        this.tapListener = listener;
    }

    public void setGraph(List<TaskItem> tasks, List<Goal> goals, List<LinkItem> links, boolean forceRelayout) {
        String sig = buildSignature(tasks, goals, links);
        if (!forceRelayout && sig.equals(signature)) {
            return;
        }
        signature = sig;
        if (forceRelayout) {
            posCache.clear();
        }

        nodes.clear();
        edges.clear();
        if (tasks.isEmpty() && goals.isEmpty()) {
            posCache.clear();
            fitPending = true;
            viewReady = false;
            invalidate();
            return;
        }

        Node root = new Node();
        root.id = ROOT_ID;
        root.kind = KIND_ROOT;
        root.kindKey = "root";
        root.title = "四象";
        root.fullTitle = "四象";
        root.w = 76f;
        root.h = 46f;
        root.fill = Ui.INK;
        root.stroke = Ui.INK;
        root.textColor = Color.WHITE;
        root.x = 0f;
        root.y = 0f;
        nodes.add(root);

        Map<String, Node> byId = new HashMap<>();
        textPaint.setTextSize(12.5f);
        textPaint.setTypeface(Ui.medium());

        int longCount = 0;
        int shortCount = 0;
        int taskCount = 0;
        for (Goal g : goals) {
            if (g.type == Goal.LONG) {
                longCount++;
            } else {
                shortCount++;
            }
        }
        for (TaskItem t : tasks) {
            taskCount++;
        }

        int longIdx = 0;
        int shortIdx = 0;
        int taskIdx = 0;
        for (Goal g : goals) {
            Node n = new Node();
            n.id = g.id;
            n.kind = g.type == Goal.LONG ? KIND_LONG : KIND_SHORT;
            n.kindKey = g.type == Goal.LONG ? "long" : "short";
            n.fullTitle = g.title;
            String glyph = g.type == Goal.LONG ? "◆ " : "◇ ";
            if (g.isDone()) {
                glyph = "✓ ";
                n.fill = Ui.GREEN_SOFT;
                n.stroke = Ui.GREEN;
                n.textColor = 0xFF0B6B4C;
            } else if (g.type == Goal.LONG) {
                n.fill = Ui.PURPLE_SOFT;
                n.stroke = Ui.PURPLE;
                n.textColor = Ui.PURPLE_DARK;
            } else {
                n.fill = Ui.SKY_SOFT;
                n.stroke = Ui.SKY;
                n.textColor = Ui.SKY_DARK;
            }
            n.title = fitTitle(glyph + g.title, 128f);
            n.w = textPaint.measureText(n.title) + 24f;
            n.h = 38f;
            String key = g.type == Goal.LONG ? "L" : "S";
            int idx = g.type == Goal.LONG ? longIdx++ : shortIdx++;
            int total = g.type == Goal.LONG ? longCount : shortCount;
            placeNode(n, key, idx, Math.max(1, total));
            nodes.add(n);
            byId.put(n.id, n);
        }

        for (TaskItem t : tasks) {
            Node n = new Node();
            n.id = t.id;
            n.kind = KIND_TASK;
            n.kindKey = "task";
            n.fullTitle = t.title;
            if (t.done) {
                n.fill = Ui.SLATE_SOFT;
                n.stroke = 0xFFC9CDD9;
                n.textColor = 0xFF9AA0AE;
                n.title = fitTitle("✓ " + t.title, 128f);
            } else {
                int q = Math.max(0, Math.min(3, t.quadrant));
                n.fill = Ui.Q_SOFT[q];
                n.stroke = Ui.Q_COLORS[q];
                n.textColor = Ui.INK;
                n.title = fitTitle("• " + t.title, 128f);
            }
            n.w = textPaint.measureText(n.title) + 24f;
            n.h = 38f;
            placeNode(n, "T", taskIdx++, Math.max(1, taskCount));
            nodes.add(n);
            byId.put(n.id, n);
        }

        for (LinkItem l : links) {
            Node a = byId.get(l.fromId);
            Node b = byId.get(l.toId);
            if (a == null || b == null || a == b) {
                continue;
            }
            Edge e = new Edge();
            e.fromId = l.fromId;
            e.toId = l.toId;
            e.a = a;
            e.b = b;
            e.label = l.label == null ? "" : l.label;
            e.rootEdge = false;
            e.color = colorForLabel(e.label);
            edges.add(e);
        }

        // 为每个连通分量补一条到中心的连线，保证所有节点连成一张网。
        Set<String> visited = new HashSet<>();
        for (int i = 1; i < nodes.size(); i++) {
            Node start = nodes.get(i);
            if (visited.contains(start.id)) {
                continue;
            }
            ArrayList<Node> comp = new ArrayList<>();
            ArrayDeque<Node> queue = new ArrayDeque<>();
            queue.add(start);
            visited.add(start.id);
            while (!queue.isEmpty()) {
                Node cur = queue.poll();
                comp.add(cur);
                for (Edge e : edges) {
                    Node other = null;
                    if (e.a == cur) {
                        other = e.b;
                    } else if (e.b == cur) {
                        other = e.a;
                    }
                    if (other != null && !visited.contains(other.id)) {
                        visited.add(other.id);
                        queue.add(other);
                    }
                }
            }
            Node rep = comp.get(0);
            for (Node n : comp) {
                if (priority(n) > priority(rep)) {
                    rep = n;
                }
            }
            Edge rootEdge = new Edge();
            rootEdge.fromId = ROOT_ID;
            rootEdge.toId = rep.id;
            rootEdge.a = root;
            rootEdge.b = rep;
            rootEdge.label = "";
            rootEdge.rootEdge = true;
            rootEdge.color = 0xFFD3D7E2;
            edges.add(rootEdge);
        }

        // 连接表现为运行力导向布局，并保留已有节点的位置以保持稳定。
        for (int i = 1; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            float[] cached = posCache.get(n.id);
            if (cached != null) {
                n.x = cached[0];
                n.y = cached[1];
            }
        }
        if (nodes.size() > 1) {
            simulate();
        }
        for (int i = 1; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            posCache.put(n.id, new float[]{n.x, n.y});
        }
        for (String cachedId : new ArrayList<>(posCache.keySet())) {
            if (!byId.containsKey(cachedId)) {
                posCache.remove(cachedId);
            }
        }

        fitPending = true;
        viewReady = false;
        invalidate();
    }

    public void resetView() {
        fitPending = true;
        viewReady = false;
        invalidate();
    }

    private void placeNode(Node n, String key, int index, int total) {
        float[] cached = posCache.get(n.id);
        if (cached != null) {
            n.x = cached[0];
            n.y = cached[1];
            return;
        }
        float radius;
        if (KIND_LONG == n.kind) {
            radius = 130f;
        } else if (KIND_SHORT == n.kind) {
            radius = 205f;
        } else {
            radius = 280f;
        }
        double angle = -Math.PI / 2 + (2 * Math.PI * index / total);
        n.x = (float) (Math.cos(angle) * radius);
        n.y = (float) (Math.sin(angle) * radius);
    }

    private static int priority(Node n) {
        if (n.kind == KIND_LONG) {
            return 3;
        }
        if (n.kind == KIND_SHORT) {
            return 2;
        }
        if (n.kind == KIND_TASK) {
            return 1;
        }
        return 0;
    }

    private String fitTitle(String raw, float maxWidth) {
        if (textPaint.measureText(raw) <= maxWidth) {
            return raw;
        }
        String base = raw;
        while (base.length() > 1 && textPaint.measureText(base + "…") > maxWidth) {
            base = base.substring(0, base.length() - 1);
        }
        return base + "…";
    }

    private void simulate() {
        int n = nodes.size();
        double k = 110.0;
        double[] fx = new double[n];
        double[] fy = new double[n];
        int iterations = 600;
        for (int iter = 0; iter < iterations; iter++) {
            for (int i = 0; i < n; i++) {
                fx[i] = 0;
                fy[i] = 0;
            }
            for (int i = 0; i < n; i++) {
                Node a = nodes.get(i);
                for (int j = i + 1; j < n; j++) {
                    Node b = nodes.get(j);
                    double dx = b.x - a.x;
                    double dy = b.y - a.y;
                    if (Math.abs(dx) < 0.01 && Math.abs(dy) < 0.01) {
                        dx = ((i + 1) * 0.37) % 1.0 - 0.5;
                        dy = ((j + 1) * 0.53) % 1.0 - 0.5;
                    }
                    double dist = Math.max(1.0, Math.hypot(dx, dy));
                    double force = k * k / dist * 0.25;
                    double minDist = (a.w + b.w) / 2.0 + 12.0;
                    if (dist < minDist) {
                        force += (minDist - dist) * 3.2;
                    }
                    double fxUnit = dx / dist * force;
                    double fyUnit = dy / dist * force;
                    fx[i] -= fxUnit;
                    fy[i] -= fyUnit;
                    fx[j] += fxUnit;
                    fy[j] += fyUnit;
                }
            }
            for (Edge e : edges) {
                double dx = e.b.x - e.a.x;
                double dy = e.b.y - e.a.y;
                double dist = Math.max(1.0, Math.hypot(dx, dy));
                double rest;
                if (e.rootEdge) {
                    rest = e.b.kind == KIND_TASK ? 150.0 : 120.0;
                } else {
                    rest = 115.0;
                }
                double force = (dist - rest) * 2.0;
                double ux = dx / dist * force;
                double uy = dy / dist * force;
                int ia = nodes.indexOf(e.a);
                int ib = nodes.indexOf(e.b);
                fx[ia] += ux;
                fy[ia] += uy;
                fx[ib] -= ux;
                fy[ib] -= uy;
            }
            // 轻微向心引力，让整张导图保持紧凑。
            for (int i = 1; i < n; i++) {
                Node node = nodes.get(i);
                fx[i] -= node.x * 0.6;
                fy[i] -= node.y * 0.6;
            }
            double progress = (double) iter / (double) iterations;
            double temp = Math.max(2.0, 36.0 * (1.0 - progress));
            for (int i = 1; i < n; i++) {
                Node node = nodes.get(i);
                double len = Math.hypot(fx[i], fy[i]);
                if (len < 1e-6) {
                    continue;
                }
                double step = Math.min(len, temp);
                node.x += (float) (fx[i] / len * step);
                node.y += (float) (fy[i] / len * step);
            }
        }
    }

    private String buildSignature(List<TaskItem> tasks, List<Goal> goals, List<LinkItem> links) {
        StringBuilder sb = new StringBuilder();
        for (Goal g : goals) {
            sb.append('G').append(g.id).append('|').append(g.title).append('|')
                    .append(g.type).append('|').append(g.isDone() ? 1 : 0).append(';');
        }
        for (TaskItem t : tasks) {
            sb.append('T').append(t.id).append('|').append(t.title).append('|')
                    .append(t.quadrant).append('|').append(t.done ? 1 : 0).append(';');
        }
        for (LinkItem l : links) {
            sb.append('L').append(l.id).append('|').append(l.fromId).append('|')
                    .append(l.toId).append('|').append(l.label).append(';');
        }
        return sb.toString();
    }

    private static int colorForLabel(String label) {
        if (label == null) {
            return 0xFF64748B;
        }
        if ("推进".equals(label)) {
            return Ui.PRIMARY;
        }
        if ("属于".equals(label)) {
            return Ui.SKY;
        }
        if ("支撑".equals(label)) {
            return Ui.GREEN;
        }
        if ("依赖".equals(label)) {
            return Ui.AMBER;
        }
        if ("参考".equals(label)) {
            return 0xFF8B5CF6;
        }
        return 0xFF64748B;
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (getWidth() > 0 && getHeight() > 0) {
            fitView();
            viewReady = true;
        }
    }

    private boolean fitView() {
        int viewW = getWidth();
        int viewH = getHeight();
        if (viewW <= 0 || viewH <= 0 || nodes.isEmpty()) {
            return false;
        }
        float minX = Float.MAX_VALUE;
        float maxX = -Float.MAX_VALUE;
        float minY = Float.MAX_VALUE;
        float maxY = -Float.MAX_VALUE;
        for (Node n : nodes) {
            minX = Math.min(minX, n.x - n.w / 2f);
            maxX = Math.max(maxX, n.x + n.w / 2f);
            minY = Math.min(minY, n.y - n.h / 2f);
            maxY = Math.max(maxY, n.y + n.h / 2f);
        }
        float pad = 28f;
        float bw = maxX - minX + pad * 2f;
        float bh = maxY - minY + pad * 2f;
        float s = Math.min(viewW / (bw * density), viewH / (bh * density));
        s = clamp(s, 0.34f, 1.05f);
        float cx = (minX + maxX) / 2f;
        float cy = (minY + maxY) / 2f;
        scale = s;
        tx = viewW / 2f - cx * s * density;
        ty = viewH / 2f - cy * s * density;
        return true;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (nodes.isEmpty()) {
            float cx = getWidth() / 2f;
            float cy = getHeight() / 2f;
            hintPaint.setTypeface(Ui.medium());
            canvas.drawText("还没有事项或目标", cx, cy - dp(8), hintPaint);
            hintPaint.setTypeface(Typeface.DEFAULT);
            hintPaint.setTextSize(11.5f);
            canvas.drawText("先在「四象限」或「目标」中创建内容", cx, cy + dp(16), hintPaint);
            hintPaint.setTextSize(13f);
            return;
        }
        if (!viewReady || fitPending) {
            if (fitView()) {
                viewReady = true;
                fitPending = false;
            }
        }
        float worldScale = scale * density;
        canvas.save();
        canvas.translate(tx, ty);
        canvas.scale(worldScale, worldScale);

        // 先画中心连线，再画业务联系。
        for (Edge e : edges) {
            if (e.rootEdge) {
                drawEdge(canvas, e);
            }
        }
        for (Edge e : edges) {
            if (!e.rootEdge) {
                drawEdge(canvas, e);
            }
        }
        for (Edge e : edges) {
            if (!e.rootEdge && !e.label.isEmpty()) {
                drawEdgeLabel(canvas, e);
            }
        }
        for (Node n : nodes) {
            drawNode(canvas, n);
        }
        canvas.restore();
    }

    private void drawEdge(Canvas canvas, Edge e) {
        float[] p1 = boundaryPoint(e.a, e.b.x - e.a.x, e.b.y - e.a.y);
        float[] p2 = boundaryPoint(e.b, e.a.x - e.b.x, e.a.y - e.b.y);
        float dx = p2[0] - p1[0];
        float dy = p2[1] - p1[1];
        double len = Math.hypot(dx, dy);
        if (len < 1.0) {
            return;
        }
        float curv = e.rootEdge ? 0f : (float) Math.min(22.0, len * 0.1);
        float perpX = (float) (-dy / len) * curv;
        float perpY = (float) (dx / len) * curv;
        float c1x = p1[0] + dx * 0.33f + perpX;
        float c1y = p1[1] + dy * 0.33f + perpY;
        float c2x = p1[0] + dx * 0.67f + perpX;
        float c2y = p1[1] + dy * 0.67f + perpY;

        edgePaint.setColor(e.rootEdge ? e.color : withAlpha(e.color, 200));
        edgePaint.setStyle(Paint.Style.STROKE);
        edgePaint.setStrokeWidth(e.rootEdge ? 1.2f : 1.7f);
        edgePaint.setStrokeCap(Paint.Cap.ROUND);
        path.reset();
        path.moveTo(p1[0], p1[1]);
        path.cubicTo(c1x, c1y, c2x, c2y, p2[0], p2[1]);
        canvas.drawPath(path, edgePaint);

        if (!e.rootEdge) {
            float tdx = p2[0] - c2x;
            float tdy = p2[1] - c2y;
            double tl = Math.hypot(tdx, tdy);
            if (tl > 0.001) {
                float ux = (float) (tdx / tl);
                float uy = (float) (tdy / tl);
                float size = 6.2f;
                float bx = p2[0] - ux * size;
                float by = p2[1] - uy * size;
                float wing = 3.6f;
                Path arrow = new Path();
                arrow.moveTo(p2[0], p2[1]);
                arrow.lineTo(bx - uy * wing, by + ux * wing);
                arrow.lineTo(bx + uy * wing, by - ux * wing);
                arrow.close();
                arrowPaint.setStyle(Paint.Style.FILL);
                arrowPaint.setColor(e.color);
                canvas.drawPath(arrow, arrowPaint);
            }
        }
    }

    private void drawEdgeLabel(Canvas canvas, Edge e) {
        float[] p1 = boundaryPoint(e.a, e.b.x - e.a.x, e.b.y - e.a.y);
        float[] p2 = boundaryPoint(e.b, e.a.x - e.b.x, e.a.y - e.b.y);
        float dx = p2[0] - p1[0];
        float dy = p2[1] - p1[1];
        double len = Math.hypot(dx, dy);
        if (len < 1.0) {
            return;
        }
        float curv = (float) Math.min(22.0, len * 0.1);
        float perpX = (float) (-dy / len) * curv;
        float perpY = (float) (dx / len) * curv;
        float c1x = p1[0] + dx * 0.33f + perpX;
        float c1y = p1[1] + dy * 0.33f + perpY;
        float c2x = p1[0] + dx * 0.67f + perpX;
        float c2y = p1[1] + dy * 0.67f + perpY;
        float mx = 0.125f * p1[0] + 0.375f * c1x + 0.375f * c2x + 0.125f * p2[0];
        float my = 0.125f * p1[1] + 0.375f * c1y + 0.375f * c2y + 0.125f * p2[1];

        String text = e.label;
        float tw = labelPaint.measureText(text);
        float w = tw + 12f;
        float h = 17f;
        rect.set(mx - w / 2f, my - h / 2f, mx + w / 2f, my + h / 2f);
        labelBgPaint.setStyle(Paint.Style.FILL);
        labelBgPaint.setColor(Color.WHITE);
        canvas.drawRoundRect(rect, 8.5f, 8.5f, labelBgPaint);
        edgePaint.setColor(withAlpha(e.color, 140));
        edgePaint.setStyle(Paint.Style.STROKE);
        edgePaint.setStrokeWidth(1.0f);
        canvas.drawRoundRect(rect, 8.5f, 8.5f, edgePaint);
        labelPaint.setColor(e.color);
        Paint.FontMetrics fm = labelPaint.getFontMetrics();
        canvas.drawText(text, mx, my - (fm.ascent + fm.descent) / 2f, labelPaint);
    }

    private float[] boundaryPoint(Node n, float dx, float dy) {
        float hw = n.w / 2f + 2f;
        float hh = n.h / 2f + 2f;
        double adx = Math.abs(dx);
        double ady = Math.abs(dy);
        double sx = adx < 1e-4 ? Double.MAX_VALUE : hw / adx;
        double sy = ady < 1e-4 ? Double.MAX_VALUE : hh / ady;
        float t = (float) Math.min(sx, sy);
        return new float[]{n.x + dx * t, n.y + dy * t};
    }

    private void drawNode(Canvas canvas, Node n) {
        boolean isRoot = n.kind == KIND_ROOT;
        nodePaint.setStyle(Paint.Style.FILL);
        nodePaint.setColor(n.fill);
        rect.set(n.x - n.w / 2f, n.y - n.h / 2f, n.x + n.w / 2f, n.y + n.h / 2f);
        float radius = isRoot ? 15f : 11f;
        canvas.drawRoundRect(rect, radius, radius, nodePaint);
        nodePaint.setStyle(Paint.Style.STROKE);
        nodePaint.setStrokeWidth(isRoot ? 0f : 1.4f);
        nodePaint.setColor(n.stroke);
        if (!isRoot) {
            canvas.drawRoundRect(rect, radius, radius, nodePaint);
        }

        textPaint.setTextSize(isRoot ? 15f : 12.5f);
        textPaint.setTypeface(isRoot ? Typeface.DEFAULT_BOLD : Ui.medium());
        textPaint.setColor(n.textColor);
        textPaint.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fm = textPaint.getFontMetrics();
        float baseline = n.y - (fm.ascent + fm.descent) / 2f;
        canvas.drawText(n.title, n.x, baseline, textPaint);
    }

    private static int withAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }

    private float dp(float v) {
        return v * density;
    }

    private static float clamp(float v, float min, float max) {
        return Math.max(min, Math.min(max, v));
    }

    private void handleTap(float sx, float sy) {
        if (nodes.isEmpty()) {
            return;
        }
        float worldScale = scale * density;
        if (worldScale <= 0f) {
            return;
        }
        float wx = (sx - tx) / worldScale;
        float wy = (sy - ty) / worldScale;
        for (int i = nodes.size() - 1; i >= 0; i--) {
            Node n = nodes.get(i);
            float pad = 6f;
            if (wx >= n.x - n.w / 2f - pad && wx <= n.x + n.w / 2f + pad
                    && wy >= n.y - n.h / 2f - pad && wy <= n.y + n.h / 2f + pad) {
                if (n.kind == KIND_ROOT) {
                    if (tapListener != null) {
                        tapListener.onNodeTap("");
                    }
                } else if (tapListener != null) {
                    tapListener.onNodeTap(n.id);
                }
                return;
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        scaleDetector.onTouchEvent(event);
        gestureDetector.onTouchEvent(event);
        if (event.getActionMasked() == MotionEvent.ACTION_UP
                || event.getActionMasked() == MotionEvent.ACTION_CANCEL) {
            scaling = false;
        }
        return true;
    }
}
