package com.shixu.ui;

import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Goal;
import com.shixu.data.Period;
import com.shixu.data.Store;

import java.time.LocalDate;
import java.util.ArrayList;

/** 目标页：本周投入与各目标的进度。 */
public final class GoalScreen {

    private GoalScreen() {
    }

    public static View build(final MainActivity activity) {
        final Store store = activity.store;
        final Period week = Periods.of(Periods.WEEK, LocalDate.now());
        final ArrayList<Goal> goals = store.goals();

        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);

        LinearLayout page = Ui.column(activity);
        int padding = Ui.dp(activity, 20);
        page.setPadding(padding, Ui.dp(activity, 18), padding, Ui.dp(activity, 26));
        scroll.addView(page, new FrameLayout.LayoutParams(-1, -2));

        LinearLayout header = Ui.row(activity);
        LinearLayout titleBlock = Ui.column(activity);
        titleBlock.addView(Ui.strong(activity, "目标分类", Theme.PAGE, Theme.INK));
        Ui.add(titleBlock, Ui.text(activity, "让每一份投入，都有方向。", Theme.META, Theme.MUTED),
                -1, -2, 0, 5, 0, 0);
        header.addView(titleBlock, new LinearLayout.LayoutParams(0, -2, 1.0f));

        TextView create = Ui.button(activity, "新建目标", Theme.ACCENT, Color.WHITE);
        create.setOnClickListener(view -> GoalDialog.show(activity, null));
        header.addView(create, new LinearLayout.LayoutParams(-2, Ui.dp(activity, 38)));
        page.addView(header);

        long targetTotal = 0L;
        for (Goal goal : goals) {
            targetTotal += goal.weeklyTarget * 60000L;
        }
        long invested = store.total(week.from, week.to);

        LinearLayout summary = Ui.card(activity);
        LinearLayout summaryRow = Ui.row(activity);
        summaryRow.addView(Ui.strong(activity, "本周目标投入", Theme.BODY, Theme.INK),
                new LinearLayout.LayoutParams(0, -2, 1.0f));
        summaryRow.addView(Ui.strong(activity, Ui.duration(invested) + " / " + Ui.duration(targetTotal),
                Theme.BODY, Theme.ACCENT));
        summary.addView(summaryRow);

        ProgressBar bar = Ui.progress(activity, Theme.ACCENT);
        bar.setProgress(targetTotal == 0 ? 0
                : (int) Math.min(100L, Math.round(invested * 100.0d / targetTotal)));
        Ui.add(summary, bar, -1, 6, 0, 12, 0, 0);
        Ui.add(page, summary, -1, -2, 0, 18, 0, 14);

        for (final Goal goal : goals) {
            LinearLayout card = Ui.card(activity);
            LinearLayout titleRow = Ui.row(activity);
            View dot = new View(activity);
            dot.setBackground(Ui.shape(goal.color, 20f, activity));
            titleRow.addView(dot, new LinearLayout.LayoutParams(Ui.dp(activity, 8), Ui.dp(activity, 8)));
            TextView name = Ui.strong(activity, goal.name, Theme.SECTION, Theme.INK);
            Ui.add(titleRow, name, -2, -2, 8, 0, 0, 0);
            LinearLayout.LayoutParams nameParams = (LinearLayout.LayoutParams) name.getLayoutParams();
            nameParams.width = 0;
            nameParams.weight = 1.0f;
            name.setLayoutParams(nameParams);

            TextView edit = Ui.text(activity, "编辑", Theme.META, Theme.ACCENT);
            edit.setPadding(Ui.dp(activity, 10), Ui.dp(activity, 6), 0, Ui.dp(activity, 6));
            titleRow.addView(edit);
            card.addView(titleRow);

            long goalMillis = store.totalFor(goal.id, week.from, week.to);
            long target = goal.weeklyTarget * 60000L;
            int percent = target == 0 ? 0 : (int) Math.min(100L, Math.round(goalMillis * 100.0d / target));

            LinearLayout valueRow = Ui.row(activity);
            valueRow.addView(Ui.strong(activity, Ui.duration(goalMillis), 19f, goal.color),
                    new LinearLayout.LayoutParams(0, -2, 1.0f));
            valueRow.addView(Ui.text(activity, "周目标 " + Ui.duration(target) + "  ·  " + percent + "%",
                    Theme.META, Theme.MUTED));
            Ui.add(card, valueRow, -1, -2, 0, 14, 0, 8);

            ProgressBar goalBar = Ui.progress(activity, goal.color);
            goalBar.setProgress(percent);
            card.addView(goalBar, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 6)));

            Ui.add(card, Ui.text(activity, "预设事情", Theme.CAPTION, Theme.MUTED),
                    -1, -2, 0, 14, 0, 8);

            HorizontalScrollView strip = new HorizontalScrollView(activity);
            strip.setHorizontalScrollBarEnabled(false);
            LinearLayout chips = Ui.row(activity);
            if (goal.activities.isEmpty()) {
                chips.addView(Ui.text(activity, "尚未设置，可在编辑中添加", Theme.CAPTION, Theme.MUTED));
            } else {
                for (String item : goal.activities) {
                    TextView chip = Ui.pill(activity, item);
                    LinearLayout.LayoutParams chipParams = new LinearLayout.LayoutParams(-2, -2);
                    chipParams.rightMargin = Ui.dp(activity, 8);
                    chips.addView(chip, chipParams);
                }
            }
            strip.addView(chips);
            card.addView(strip);

            card.setOnClickListener(view -> GoalDialog.show(activity, goal));
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(-1, -2);
            cardParams.bottomMargin = Ui.dp(activity, 10);
            page.addView(card, cardParams);
        }
        return scroll;
    }
}
