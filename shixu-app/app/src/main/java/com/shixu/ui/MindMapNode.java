package com.shixu.ui;

import android.graphics.RectF;

/** 导图上的一个节点：中心、目标或预设事情。 */
public final class MindMapNode {

    public static final int ROOT = 0;
    public static final int GOAL = 1;
    public static final int ACTIVITY = 2;

    public final int type;
    public final String id;
    public final String label;
    public final long millis;
    public final int color;
    public final MindMapNode parent;
    public RectF rect;

    public MindMapNode(int type, String id, String label, long millis, int color, MindMapNode parent) {
        this.type = type;
        this.id = id;
        this.label = label;
        this.millis = millis;
        this.color = color;
        this.parent = parent;
    }
}
