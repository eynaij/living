package com.shixu.ui;

import android.graphics.Color;

/**
 * 全局设计令牌：颜色、字号与圆角。
 * 相比 1.1 版本，整体字号下调约 15%，圆角与阴影收敛，视觉更克制。
 */
public final class Theme {

    private Theme() {
    }

    /* 颜色 */
    public static final int BG = Color.parseColor("#F6F7F4");
    public static final int SURFACE = Color.parseColor("#FFFFFF");
    public static final int INK = Color.parseColor("#1C2B27");
    public static final int MUTED = Color.parseColor("#7D8A85");
    public static final int HINT = Color.parseColor("#9AA59F");
    public static final int ACCENT = Color.parseColor("#176B5B");
    public static final int ACCENT_SOFT = Color.parseColor("#E9F2EE");
    public static final int LINE = Color.parseColor("#E9ECE9");
    public static final int FIELD = Color.parseColor("#F4F6F3");
    public static final int ON_ACCENT_MUTED = Color.parseColor("#C9DED7");
    public static final int WARN = Color.parseColor("#F2B84B");

    /* 字号（sp） */
    public static final float PAGE = 22f;
    public static final float HERO = 23f;
    public static final float TIMER = 38f;
    public static final float SECTION = 15f;
    public static final float CARD = 17f;
    public static final float ITEM = 14f;
    public static final float BODY = 13f;
    public static final float META = 11.5f;
    public static final float CAPTION = 11f;
    public static final float TINY = 10f;

    /* 圆角（dp） */
    public static final float R_CARD = 14f;
    public static final float R_INNER = 10f;
    public static final float R_CONTROL = 12f;

    /* 目标色板 */
    public static final int[] GOAL_COLORS = {
            Color.parseColor("#176B5B"),
            Color.parseColor("#6C5CE7"),
            Color.parseColor("#2D9CDB"),
            Color.parseColor("#20B486"),
            Color.parseColor("#F2994A"),
            Color.parseColor("#E56B6F")
    };
}
