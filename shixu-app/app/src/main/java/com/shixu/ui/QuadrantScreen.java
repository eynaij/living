package com.shixu.ui;

import android.app.AlertDialog;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Event;
import com.shixu.data.Goal;

import java.util.ArrayList;
import java.util.HashMap;

/** 四象限：四格等高等宽，超出数量的条目折叠成「+N」。 */
public final class QuadrantScreen {

    private static final int MAX_ITEMS = 5;

    private QuadrantScreen() {
    }

    public static View build(final MainActivity activity) {
        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        LinearLayout page = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        page.setPadding(side, Ui.dp(activity, 18), side, Ui.dp(activity, 20));

        page.addView(Ui.strong(activity, "四象限", Theme.PAGE, Theme.INK));
        Ui.add(page, Ui.text(activity, "重要的事先安排，紧急的事先处理。点击事件可调整。",
                Theme.META, Theme.MUTED), -1, -2, 0, 5, 0, 0);

        final HashMap<String, Integer> colors = new HashMap<>();
        for (Goal goal : activity.store.activeGoals()) {
            colors.put(goal.id, goal.color);
        }

        ArrayList<Event> importantUrgent = new ArrayList<>();
        ArrayList<Event> importantCalm = new ArrayList<>();
        ArrayList<Event> urgentOnly = new ArrayList<>();
        ArrayList<Event> neither = new ArrayList<>();
        for (Event event : activity.store.activeEvents()) {
            if (event.important && event.urgent) {
                importantUrgent.add(event);
            } else if (event.important) {
                importantCalm.add(event);
            } else if (event.urgent) {
                urgentOnly.add(event);
            } else {
                neither.add(event);
            }
        }

        addRow(activity, page,
                quadrant(activity, colors, "重要且紧急", "立即去做", 0xFFD96C6C, importantUrgent),
                quadrant(activity, colors, "重要不紧急", "计划着做", Theme.ACCENT, importantCalm));
        addRow(activity, page,
                quadrant(activity, colors, "紧急不重要", "尽快处理", 0xFFC79A5B, urgentOnly),
                quadrant(activity, colors, "不重要不紧急", "尽量减少", 0xFF8A9691, neither));

        Ui.add(page, Ui.text(activity, "重要 / 紧急在新建或编辑事件时设置",
                Theme.TINY, Theme.MUTED), -1, -2, 0, 6, 0, 0);

        scroll.addView(page);
        return scroll;
    }

    private static void addRow(MainActivity activity, LinearLayout page, View left, View right) {
        LinearLayout row = Ui.row(activity);
        row.setGravity(Gravity.TOP);
        LinearLayout.LayoutParams leftParams = new LinearLayout.LayoutParams(
                0, -1, 1.0f);
        leftParams.rightMargin = Ui.dp(activity, 5);
        row.addView(left, leftParams);
        LinearLayout.LayoutParams rightParams = new LinearLayout.LayoutParams(
                0, -1, 1.0f);
        rightParams.leftMargin = Ui.dp(activity, 5);
        row.addView(right, rightParams);
        Ui.add(page, row, -1, 250, 0, 14, 0, 10);
    }

    private static View quadrant(final MainActivity activity, final HashMap<String, Integer> colors,
                                 String title, String hint, int accent, final ArrayList<Event> events) {
        LinearLayout card = Ui.card(activity);
        int pad = Ui.dp(activity, 12);
        card.setPadding(pad, pad, pad, pad);

        LinearLayout head = Ui.row(activity);
        head.setGravity(Gravity.CENTER_VERTICAL);
        View bar = new View(activity);
        bar.setBackground(Ui.shape(accent, 2f, activity));
        head.addView(bar, new LinearLayout.LayoutParams(Ui.dp(activity, 3), Ui.dp(activity, 13)));
        TextView label = Ui.strong(activity, title, 13.5f, accent);
        LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        labelParams.leftMargin = Ui.dp(activity, 7);
        head.addView(label, labelParams);
        head.addView(Ui.text(activity, String.valueOf(events.size()), 11f, Theme.MUTED),
                new LinearLayout.LayoutParams(-2, -2));
        card.addView(head, new LinearLayout.LayoutParams(-1, -2));

        Ui.add(card, Ui.text(activity, hint, 10.5f, Theme.MUTED), -1, -2, 0, 3, 0, 8);

        if (events.isEmpty()) {
            card.addView(Ui.text(activity, "暂无事件", Theme.TINY, Theme.MUTED),
                    new LinearLayout.LayoutParams(-1, -2));
            return card;
        }

        int shown = Math.min(MAX_ITEMS, events.size());
        for (int i = 0; i < shown; i++) {
            final Event event = events.get(i);
            Integer color = colors.get(event.goalId);
            TextView item = Ui.text(activity, event.name, 12.5f,
                    color == null ? Theme.INK : color);
            item.setMaxLines(2);
            item.setEllipsize(TextUtils.TruncateAt.END);
            item.setPadding(0, Ui.dp(activity, 4), 0, Ui.dp(activity, 4));
            item.setOnClickListener(view -> EventDialog.show(activity, event));
            card.addView(item, new LinearLayout.LayoutParams(-1, -2));
        }
        if (events.size() > shown) {
            TextView more = Ui.text(activity, "还有 " + (events.size() - shown) + " 项", 11.5f, accent);
            more.setPadding(0, Ui.dp(activity, 6), 0, 0);
            more.setOnClickListener(view -> showAll(activity, title, events));
            card.addView(more, new LinearLayout.LayoutParams(-1, -2));
        }
        return card;
    }

    private static void showAll(MainActivity activity, String title, final ArrayList<Event> events) {
        String[] names = new String[events.size()];
        for (int i = 0; i < events.size(); i++) {
            names[i] = events.get(i).name;
        }
        new AlertDialog.Builder(activity)
                .setTitle(title)
                .setItems(names, (dialog, which) -> EventDialog.show(activity, events.get(which)))
                .setNegativeButton("关闭", null)
                .show();
    }
}
