package com.shixu.ui;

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

/** 四象限：按重要与紧急把事件归位，点击事件可直接修改。 */
public final class QuadrantScreen {

    private QuadrantScreen() {
    }

    public static View build(MainActivity activity) {
        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        LinearLayout page = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        page.setPadding(side, Ui.dp(activity, 18), side, Ui.dp(activity, 20));

        page.addView(Ui.strong(activity, "四象限", Theme.PAGE, Theme.INK));
        Ui.add(page, Ui.text(activity, "重要的事先安排，紧急的事先处理。点击事件可调整。",
                Theme.META, Theme.MUTED), -1, -2, 0, 5, 0, 0);

        final HashMap<String, Integer> colors = new HashMap<>();
        for (Goal goal : activity.store.goals()) {
            colors.put(goal.id, goal.color);
        }

        ArrayList<Event> all = activity.store.events();
        ArrayList<Event> importantUrgent = new ArrayList<>();
        ArrayList<Event> importantCalm = new ArrayList<>();
        ArrayList<Event> urgentOnly = new ArrayList<>();
        ArrayList<Event> neither = new ArrayList<>();
        for (Event event : all) {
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

        LinearLayout firstRow = Ui.row(activity);
        firstRow.setGravity(Gravity.TOP);
        firstRow.addView(quadrant(activity, colors, "重要且紧急", "立即去做", 0xD96C6C, importantUrgent),
                cell(activity, 5, 0));
        firstRow.addView(quadrant(activity, colors, "重要不紧急", "计划着做", Theme.ACCENT, importantCalm),
                cell(activity, 0, 5));
        Ui.add(page, firstRow, -1, -2, 0, 16, 0, 0);

        LinearLayout secondRow = Ui.row(activity);
        secondRow.setGravity(Gravity.TOP);
        secondRow.addView(quadrant(activity, colors, "紧急不重要", "尽快处理", 0xC79A5B, urgentOnly),
                cell(activity, 5, 0));
        secondRow.addView(quadrant(activity, colors, "不重要不紧急", "尽量减少", 0x8A9691, neither),
                cell(activity, 0, 5));
        Ui.add(page, secondRow, -1, -2, 0, 10, 0, 0);

        Ui.add(page, Ui.text(activity, "重要 / 紧急在新建或编辑事件时设置",
                Theme.TINY, Theme.MUTED), -1, -2, 0, 14, 0, 0);

        scroll.addView(page);
        return scroll;
    }

    private static LinearLayout.LayoutParams cell(MainActivity activity, int left, int right) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -2, 1.0f);
        params.leftMargin = Ui.dp(activity, left);
        params.rightMargin = Ui.dp(activity, right);
        return params;
    }

    private static View quadrant(final MainActivity activity, final HashMap<String, Integer> colors,
                                 String title, String hint, int accent, ArrayList<Event> events) {
        LinearLayout card = Ui.card(activity);
        int pad = Ui.dp(activity, 13);
        card.setPadding(pad, pad, pad, pad);
        card.setMinimumHeight(Ui.dp(activity, 150));

        LinearLayout head = Ui.row(activity);
        head.setGravity(Gravity.CENTER_VERTICAL);
        View bar = new View(activity);
        bar.setBackground(Ui.shape(accent, 2f, activity));
        head.addView(bar, new LinearLayout.LayoutParams(Ui.dp(activity, 3), Ui.dp(activity, 13)));
        TextView label = Ui.strong(activity, title, 13.5f, Theme.INK);
        LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(-2, -2);
        labelParams.leftMargin = Ui.dp(activity, 7);
        head.addView(label, labelParams);
        card.addView(head, new LinearLayout.LayoutParams(-1, -2));

        Ui.add(card, Ui.text(activity, hint, 10.5f, accent), -1, -2, 0, 4, 0, 10);

        if (events.isEmpty()) {
            card.addView(Ui.text(activity, "暂无事件", Theme.TINY, Theme.MUTED),
                    new LinearLayout.LayoutParams(-1, -2));
            return card;
        }
        for (final Event event : events) {
            Integer color = colors.get(event.goalId);
            TextView item = Ui.text(activity, event.name, 12.5f,
                    color == null ? Theme.INK : color);
            item.setSingleLine(true);
            item.setEllipsize(android.text.TextUtils.TruncateAt.END);
            item.setPadding(0, Ui.dp(activity, 5), 0, Ui.dp(activity, 5));
            item.setOnClickListener(view -> EventDialog.show(activity, event));
            card.addView(item, new LinearLayout.LayoutParams(-1, -2));
        }
        return card;
    }
}
