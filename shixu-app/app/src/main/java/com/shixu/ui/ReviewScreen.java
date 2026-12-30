package com.shixu.ui;

import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Bucket;
import com.shixu.data.Entry;
import com.shixu.data.Goal;
import com.shixu.data.Period;
import com.shixu.data.Store;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

/** 复盘页：本期投入、节奏、目标分布与文字复盘。 */
public final class ReviewScreen {

    private ReviewScreen() {
    }

    public static View build(final MainActivity activity) {
        final Store store = activity.store;
        final int tab = activity.periodTab;
        final Period period = Periods.of(tab, activity.cursor);
        final Period previous = Periods.of(tab, Periods.shift(tab, activity.cursor, -1));
        final ArrayList<Goal> goals = store.goals();
        final long total = store.total(period.from, period.to);
        final long previousTotal = store.total(previous.from, previous.to);
        final ArrayList<Entry> entries = store.entries(period.from, period.to);
        final int days = countDays(entries);

        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        LinearLayout page = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        page.setPadding(side, Ui.dp(activity, 18), side, Ui.dp(activity, 26));
        scroll.addView(page, new FrameLayout.LayoutParams(-1, -2));

        page.addView(Ui.strong(activity, "统计复盘", Theme.PAGE, Theme.INK));
        Ui.add(page, Ui.text(activity, "不只记录时间，也理解时间的意义。", Theme.META, Theme.MUTED),
                -1, -2, 0, 5, 0, 0);

        /* 周期切换 */
        LinearLayout segments = Ui.row(activity);
        segments.setBackground(Ui.shape(Theme.SURFACE, 12f, activity));
        segments.setPadding(Ui.dp(activity, 2), Ui.dp(activity, 2),
                Ui.dp(activity, 2), Ui.dp(activity, 2));
        String[] names = {"日", "周", "月", "年"};
        for (int i = 0; i < names.length; i++) {
            final int index = i;
            boolean active = tab == i;
            TextView item = Ui.strong(activity, names[i], 12.5f,
                    active ? Color.WHITE : Theme.MUTED);
            item.setGravity(Gravity.CENTER);
            item.setBackground(Ui.shape(active ? Theme.ACCENT : 0, 10f, activity));
            item.setOnClickListener(view -> {
                activity.periodTab = index;
                activity.render();
            });
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, Ui.dp(activity, 32), 1.0f);
            params.setMargins(Ui.dp(activity, 2), 0, Ui.dp(activity, 2), 0);
            segments.addView(item, params);
        }
        Ui.add(page, segments, -1, -2, 0, 16, 0, 10);

        LinearLayout nav = Ui.row(activity);
        TextView previousView = Ui.text(activity, "〈  上一期", Theme.META, Theme.ACCENT);
        previousView.setGravity(Gravity.CENTER);
        previousView.setOnClickListener(view -> {
            activity.cursor = Periods.shift(tab, activity.cursor, -1);
            activity.render();
        });
        nav.addView(previousView, new LinearLayout.LayoutParams(0, Ui.dp(activity, 36), 1.0f));

        TextView label = Ui.strong(activity, period.label, Theme.BODY, Theme.INK);
        label.setGravity(Gravity.CENTER);
        label.setOnClickListener(view -> {
            activity.cursor = LocalDate.now();
            activity.render();
        });
        nav.addView(label, new LinearLayout.LayoutParams(0, Ui.dp(activity, 36), 1.5f));

        TextView nextView = Ui.text(activity, "下一期  〉", Theme.META, Theme.ACCENT);
        nextView.setGravity(Gravity.CENTER);
        nextView.setOnClickListener(view -> {
            activity.cursor = Periods.shift(tab, activity.cursor, 1);
            activity.render();
        });
        nav.addView(nextView, new LinearLayout.LayoutParams(0, Ui.dp(activity, 36), 1.0f));
        page.addView(nav);

        /* 总投入 */
        LinearLayout hero = Ui.card(activity);
        hero.setBackground(Ui.shape(Theme.ACCENT, Theme.R_CARD, activity));
        hero.setPadding(Ui.dp(activity, 18), Ui.dp(activity, 16),
                Ui.dp(activity, 18), Ui.dp(activity, 16));
        hero.addView(Ui.text(activity, "本期总投入", Theme.META, Theme.ON_ACCENT_MUTED));
        Ui.add(hero, Ui.strong(activity, Ui.duration(total), Theme.HERO, Color.WHITE),
                -1, -2, 0, 5, 0, 6);
        hero.addView(Ui.text(activity, deltaText(total, previousTotal), Theme.META, Theme.ON_ACCENT_MUTED));
        Ui.add(page, hero, -1, -2, 0, 4, 0, 10);

        /* 次数与天数 */
        LinearLayout stats = Ui.row(activity);
        stats.addView(statCard(activity, entries.size() + " 次", "时间记录"),
                new LinearLayout.LayoutParams(0, Ui.dp(activity, 74), 1.0f));
        LinearLayout.LayoutParams dayParams = new LinearLayout.LayoutParams(0, Ui.dp(activity, 74), 1.0f);
        dayParams.leftMargin = Ui.dp(activity, 8);
        stats.addView(statCard(activity, days + " 天", "有记录的日子"), dayParams);
        page.addView(stats);

        /* 投入节奏 */
        ArrayList<Bucket> buckets = buckets(tab, period);
        ArrayList<Long> rhythmValues = new ArrayList<>();
        ArrayList<String> rhythmLabels = new ArrayList<>();
        for (Bucket bucket : buckets) {
            rhythmValues.add(store.total(bucket.from, bucket.to));
            rhythmLabels.add(bucket.label);
        }
        BarChart rhythm = new BarChart(activity);
        rhythm.setUnitHours(tab != Periods.DAY);
        rhythm.setData(rhythmValues, rhythmLabels, new ArrayList<>(), total);

        LinearLayout rhythmCard = Ui.card(activity);
        rhythmCard.addView(Ui.strong(activity, "投入节奏", Theme.SECTION, Theme.INK));
        Ui.add(rhythmCard, Ui.text(activity, rhythmHint(tab), Theme.META, Theme.MUTED),
                -1, -2, 0, 4, 0, 0);
        Ui.add(rhythmCard, rhythm, -1, 160, 0, 8, 0, 0);
        Ui.add(page, rhythmCard, -1, -2, 0, 10, 0, 0);

        /* 目标分布 */
        ArrayList<Long> goalValues = new ArrayList<>();
        ArrayList<String> goalLabels = new ArrayList<>();
        ArrayList<Integer> goalColors = new ArrayList<>();
        long topMillis = 0L;
        String topName = "暂无";
        for (Goal goal : goals) {
            long millis = store.totalFor(goal.id, period.from, period.to);
            goalValues.add(millis);
            goalLabels.add(goal.name);
            goalColors.add(goal.color);
            if (millis > topMillis) {
                topMillis = millis;
                topName = goal.name;
            }
        }
        BarChart distribution = new BarChart(activity);
        distribution.setGoalMode(true);
        distribution.setData(goalValues, goalLabels, goalColors, total);

        LinearLayout distributionCard = Ui.card(activity);
        distributionCard.addView(Ui.strong(activity, "目标分布", Theme.SECTION, Theme.INK));
        Ui.add(distributionCard, Ui.text(activity, "看看时间正在塑造哪一个你", Theme.META, Theme.MUTED),
                -1, -2, 0, 4, 0, 0);
        Ui.add(distributionCard, distribution, -1, 160, 0, 8, 0, 4);

        for (int i = 0; i < goals.size(); i++) {
            Goal goal = goals.get(i);
            long millis = goalValues.get(i);
            LinearLayout row = Ui.row(activity);
            View dot = new View(activity);
            dot.setBackground(Ui.shape(goal.color, 20f, activity));
            row.addView(dot, new LinearLayout.LayoutParams(Ui.dp(activity, 7), Ui.dp(activity, 7)));
            TextView name = Ui.text(activity, goal.name, 12.5f, Theme.INK);
            Ui.add(row, name, -2, -2, 8, 0, 0, 0);
            LinearLayout.LayoutParams nameParams = (LinearLayout.LayoutParams) name.getLayoutParams();
            nameParams.width = 0;
            nameParams.weight = 1.0f;
            name.setLayoutParams(nameParams);
            row.addView(Ui.text(activity, Ui.duration(millis), Theme.META, Theme.MUTED));
            TextView percent = Ui.strong(activity, (total == 0 ? 0 : Math.round(millis * 100.0f / total)) + "%",
                    12.5f, goal.color);
            percent.setGravity(Gravity.END);
            LinearLayout.LayoutParams percentParams = new LinearLayout.LayoutParams(Ui.dp(activity, 44), -2);
            percentParams.leftMargin = Ui.dp(activity, 6);
            row.addView(percent, percentParams);
            Ui.add(distributionCard, row, -1, 32, 0, 0, 0, 0);
        }
        Ui.add(page, distributionCard, -1, -2, 0, 10, 0, 0);

        /* 文字复盘 */
        LinearLayout reviewCard = Ui.card(activity);
        reviewCard.addView(Ui.strong(activity, "本期复盘", Theme.SECTION, Theme.INK));
        reviewCard.addView(Ui.text(activity, "自动观察", Theme.CAPTION, Theme.ACCENT));

        TextView summary = Ui.text(activity, summaryText(period, total, entries.size(), days,
                topMillis, topName, goals, store), Theme.BODY, Theme.INK);
        summary.setLineSpacing(Ui.dp(activity, 3), 1.1f);
        Ui.add(reviewCard, summary, -1, -2, 0, 8, 0, 14);

        reviewCard.addView(Ui.divider(activity), new LinearLayout.LayoutParams(-1, Ui.dp(activity, 1f)));
        Ui.add(reviewCard, Ui.strong(activity, "写下你的思考", Theme.BODY, Theme.INK),
                -1, -2, 0, 14, 0, 3);
        reviewCard.addView(Ui.text(activity, "哪些投入值得继续？下一周期要调整什么？",
                Theme.CAPTION, Theme.MUTED));

        final EditText note = Ui.textArea(activity, "记录收获、偏差与下一步行动……");
        note.setText(store.review(period.key));
        Ui.add(reviewCard, note, -1, -2, 0, 10, 0, 10);

        TextView save = Ui.button(activity, "保存复盘", Theme.ACCENT, Color.WHITE);
        save.setOnClickListener(view -> {
            store.setReview(period.key, note.getText().toString().trim());
            Ui.toast(activity, "本期复盘已保存");
        });
        reviewCard.addView(save, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 44)));
        Ui.add(page, reviewCard, -1, -2, 0, 10, 0, 0);

        /* 导出 */
        LinearLayout export = Ui.card(activity);
        export.addView(Ui.strong(activity, "迁移到时象", Theme.ITEM, Theme.INK));
        TextView exportHint = Ui.text(activity,
                "导出时序里的目标、时间记录与复盘笔记，再到「时象」里导入。",
                Theme.META, Theme.MUTED);
        exportHint.setLineSpacing(Ui.dp(activity, 3), 1.1f);
        Ui.add(export, exportHint, -1, -2, 0, 6, 0, 12);
        TextView exportButton = Ui.button(activity, "导出数据文件", Theme.ACCENT_SOFT, Theme.ACCENT);
        exportButton.setOnClickListener(view -> activity.exportData());
        export.addView(exportButton, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 42)));
        Ui.add(page, export, -1, -2, 0, 10, 0, 0);

        return scroll;
    }

    private static View statCard(MainActivity activity, String value, String label) {
        LinearLayout card = Ui.card(activity);
        card.setGravity(Gravity.CENTER);
        TextView number = Ui.strong(activity, value, Theme.CARD, Theme.INK);
        number.setGravity(Gravity.CENTER);
        card.addView(number);
        TextView caption = Ui.text(activity, label, Theme.CAPTION, Theme.MUTED);
        caption.setGravity(Gravity.CENTER);
        card.addView(caption);
        return card;
    }

    private static int countDays(ArrayList<Entry> entries) {
        HashSet<String> days = new HashSet<>();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        for (Entry entry : entries) {
            days.add(format.format(new Date(entry.start)));
        }
        return days.size();
    }

    private static String deltaText(long total, long previous) {
        if (previous == 0) {
            return total == 0 ? "与上一期一样，等待新的开始" : "较上一期新增 " + Ui.duration(total);
        }
        double delta = (total - previous) * 100.0d / previous;
        if (Math.abs(delta) < 0.5d) {
            return "与上一期基本持平";
        }
        return "较上一期" + (delta > 0 ? "增加 " : "减少 ")
                + String.format(Locale.CHINA, "%.0f%%", Math.abs(delta));
    }

    private static String rhythmHint(int tab) {
        switch (tab) {
            case 0:
                return "24 小时分布 · 柱顶数值为分钟";
            case 1:
                return "周一至周日 · 柱顶数值为小时";
            case 2:
                return "本月每日投入";
            default:
                return "逐月投入 · 柱顶数值为小时";
        }
    }

    private static ArrayList<Bucket> buckets(int tab, Period period) {
        ArrayList<Bucket> buckets = new ArrayList<>();
        if (tab == Periods.DAY) {
            for (int hour = 0; hour < 24; hour++) {
                long from = period.from + hour * 3600000L;
                buckets.add(new Bucket(String.valueOf(hour), from, from + 3600000L));
            }
        } else if (tab == Periods.WEEK) {
            String[] names = {"一", "二", "三", "四", "五", "六", "日"};
            for (int i = 0; i < 7; i++) {
                LocalDate date = period.start.plusDays(i);
                buckets.add(new Bucket(names[i], Periods.atStartOfDay(date),
                        Periods.atStartOfDay(date.plusDays(1L))));
            }
        } else if (tab == Periods.MONTH) {
            for (int day = 1; day <= period.start.lengthOfMonth(); day++) {
                LocalDate date = period.start.withDayOfMonth(day);
                buckets.add(new Bucket(String.valueOf(day), Periods.atStartOfDay(date),
                        Periods.atStartOfDay(date.plusDays(1L))));
            }
        } else {
            for (int month = 1; month <= 12; month++) {
                LocalDate date = LocalDate.of(period.start.getYear(), month, 1);
                buckets.add(new Bucket(month + "月", Periods.atStartOfDay(date),
                        Periods.atStartOfDay(date.plusMonths(1L))));
            }
        }
        return buckets;
    }

    private static String summaryText(Period period, long total, int count, int days,
                                      long topMillis, String topName, ArrayList<Goal> goals, Store store) {
        if (total == 0) {
            return "这一周期还没有时间记录。\n\n可以从一件小事开始，给重要目标一个具体的时间承诺。"
                    + "完成第一段记录后，这里会生成投入结构、节奏与目标建议。";
        }
        long span = Math.max(1L, ChronoUnit.DAYS.between(period.start, period.end));
        StringBuilder builder = new StringBuilder("本期共投入 ");
        builder.append(Ui.duration(total));
        builder.append("，完成 ");
        builder.append(count);
        builder.append(" 次记录。");
        if (topMillis > 0) {
            builder.append("「").append(topName).append("」投入最多，占 ");
            builder.append(Math.round(topMillis * 100.0f / total)).append("%。");
        }
        builder.append("\n\n有 ").append(days).append(" 天留下记录，按周期计算平均每天投入 ");
        builder.append(Ui.duration(total / span)).append("。");

        Goal weakest = null;
        double weakestRatio = Double.MAX_VALUE;
        for (Goal goal : goals) {
            if (goal.weeklyTarget <= 0) {
                continue;
            }
            long expected = Math.round(goal.weeklyTarget * span / 7.0d) * 60000L;
            if (expected <= 0) {
                continue;
            }
            double ratio = store.totalFor(goal.id, period.from, period.to) * 1.0d / expected;
            if (ratio < weakestRatio) {
                weakestRatio = ratio;
                weakest = goal;
            }
        }
        if (weakest != null) {
            builder.append("\n\n下一步可以关注「").append(weakest.name).append("」，当前目标完成度约 ");
            builder.append(Math.round(weakestRatio * 100.0d));
            builder.append("%。尝试为它预留一个固定、可执行的小时段。");
        }
        return builder.toString();
    }
}
