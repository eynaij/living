package com.shixu.ui;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Entry;
import com.shixu.data.Event;
import com.shixu.data.Goal;
import com.shixu.data.Period;
import com.shixu.data.Store;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/** 复盘页：整体统计、事件活动网格、大类分布与文字复盘。 */
public final class ReviewScreen {

    private static final int[] TAB_VALUES = {Periods.WEEK, Periods.MONTH, Periods.YEAR};
    private static final String[] TAB_NAMES = {"周", "月", "年"};

    private ReviewScreen() {
    }

    public static View build(final MainActivity activity) {
        final Store store = activity.store;
        final int tab = activity.periodTab;
        final Period period = Periods.of(tab, activity.cursor);
        final ArrayList<Goal> goals = store.goals();
        final long total = store.total(period.from, period.to);
        final ArrayList<Entry> entries = store.entries(period.from, period.to);

        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        LinearLayout page = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        page.setPadding(side, Ui.dp(activity, 18), side, Ui.dp(activity, 26));
        scroll.addView(page, new FrameLayout.LayoutParams(-1, -2));

        page.addView(Ui.strong(activity, "复盘", Theme.PAGE, Theme.INK));
        Ui.add(page, Ui.text(activity, "不只记录时间，也看见时间落在哪里。",
                Theme.META, Theme.MUTED), -1, -2, 0, 5, 0, 0);

        /* 四个数字 */
        LinearLayout firstStats = Ui.row(activity);
        firstStats.addView(numberCard(activity, String.valueOf(store.activeEvents().size()), "事件总数"),
                new LinearLayout.LayoutParams(0, Ui.dp(activity, 76), 1.0f));
        LinearLayout.LayoutParams rightCell = new LinearLayout.LayoutParams(0, Ui.dp(activity, 76), 1.0f);
        rightCell.leftMargin = Ui.dp(activity, 8);
        firstStats.addView(numberCard(activity, String.valueOf(entries.size()), "记录次数"), rightCell);
        Ui.add(page, firstStats, -1, -2, 0, 16, 0, 0);

        LinearLayout secondStats = Ui.row(activity);
        secondStats.addView(numberCard(activity, String.valueOf(countDays(store.entries())), "使用天数"),
                new LinearLayout.LayoutParams(0, Ui.dp(activity, 76), 1.0f));
        LinearLayout.LayoutParams rightCell2 = new LinearLayout.LayoutParams(0, Ui.dp(activity, 76), 1.0f);
        rightCell2.leftMargin = Ui.dp(activity, 8);
        secondStats.addView(numberCard(activity, String.valueOf(countDays(entries)), "记录天数"), rightCell2);
        Ui.add(page, secondStats, -1, -2, 0, 8, 0, 0);

        /* 周期切换 */
        LinearLayout segments = Ui.row(activity);
        segments.setBackground(Ui.shape(Theme.FIELD, 11f, activity));
        int gap = Ui.dp(activity, 3);
        segments.setPadding(gap, gap, gap, gap);
        for (int i = 0; i < TAB_VALUES.length; i++) {
            final int value = TAB_VALUES[i];
            boolean active = tab == value;
            TextView item = Ui.strong(activity, TAB_NAMES[i], 13f, active ? Theme.INK : Theme.MUTED);
            item.setGravity(Gravity.CENTER);
            item.setBackground(Ui.shape(active ? Theme.SURFACE : 0, 9f, activity));
            item.setOnClickListener(view -> {
                activity.periodTab = value;
                activity.render();
            });
            segments.addView(item, new LinearLayout.LayoutParams(0, Ui.dp(activity, 34), 1.0f));
        }
        Ui.add(page, segments, -1, -2, 0, 16, 0, 0);

        /* 时间范围 */
        LinearLayout nav = Ui.row(activity);
        nav.setGravity(Gravity.CENTER_VERTICAL);
        TextView previousView = Ui.text(activity, "‹", 20f, Theme.MUTED);
        previousView.setGravity(Gravity.CENTER);
        previousView.setOnClickListener(view -> {
            activity.cursor = Periods.shift(tab, activity.cursor, -1);
            activity.render();
        });
        nav.addView(previousView, new LinearLayout.LayoutParams(Ui.dp(activity, 40), Ui.dp(activity, 40)));

        TextView label = Ui.text(activity, rangeLabel(tab, period), 13f, Theme.INK);
        label.setGravity(Gravity.CENTER);
        label.setOnClickListener(view -> {
            activity.cursor = LocalDate.now();
            activity.render();
        });
        nav.addView(label, new LinearLayout.LayoutParams(0, Ui.dp(activity, 40), 1.0f));

        TextView nextView = Ui.text(activity, "›", 20f, Theme.MUTED);
        nextView.setGravity(Gravity.CENTER);
        nextView.setOnClickListener(view -> {
            activity.cursor = Periods.shift(tab, activity.cursor, 1);
            activity.render();
        });
        nav.addView(nextView, new LinearLayout.LayoutParams(Ui.dp(activity, 40), Ui.dp(activity, 40)));
        Ui.add(page, nav, -1, -2, 0, 6, 0, 4);

        /* 事件活动网格 */
        ArrayList<Column> columns = columns(tab, period);
        HashMap<String, Long> cells = new HashMap<>();
        HashMap<String, Long> eventTotals = new HashMap<>();
        HashMap<String, ArrayList<Entry>> byTitle = new HashMap<>();
        for (Entry entry : entries) {
            long millis = Store.overlap(entry, period.from, period.to);
            ArrayList<Entry> bucket = byTitle.get(entry.title);
            if (bucket == null) {
                bucket = new ArrayList<>();
                byTitle.put(entry.title, bucket);
            }
            bucket.add(entry);
            Long previous = eventTotals.get(entry.title);
            eventTotals.put(entry.title, (previous == null ? 0L : previous) + millis);
            int index = columnIndex(columns, entry.start);
            if (index >= 0) {
                String key = entry.title + "|" + index;
                Long old = cells.get(key);
                cells.put(key, (old == null ? 0L : old) + millis);
            }
        }

        HashMap<String, Integer> colors = new HashMap<>();
        for (Goal goal : goals) {
            colors.put(goal.id, goal.color);
        }
        ArrayList<Event> allEvents = store.events();
        allEvents.sort((left, right) -> {
            long a = eventTotals.containsKey(left.name) ? eventTotals.get(left.name) : 0L;
            long b = eventTotals.containsKey(right.name) ? eventTotals.get(right.name) : 0L;
            if (a != b) {
                return Long.compare(b, a);
            }
            return left.name.compareTo(right.name);
        });
        boolean truncated = allEvents.size() > 12;
        if (truncated) {
            allEvents = new ArrayList<>(allEvents.subList(0, 12));
        }

        if (tab == Periods.WEEK) {
            LinearLayout gridCard = Ui.card(activity);
            gridCard.addView(Ui.strong(activity, "活动趋势", Theme.SECTION, Theme.INK));
            Ui.add(gridCard, Ui.text(activity, "本期总投入 " + Ui.duration(total) + " · 实心圆点表示当天有记录",
                    Theme.META, Theme.MUTED), -1, -2, 0, 4, 0, 12);
            if (columns.size() > 0) {
                gridCard.addView(gridHeader(activity, columns), new LinearLayout.LayoutParams(-1, -2));
            }
            for (Event event : allEvents) {
                gridCard.addView(gridRow(activity, event, colors.get(event.goalId), columns, cells),
                        new LinearLayout.LayoutParams(-1, Ui.dp(activity, 32)));
            }
            if (allEvents.isEmpty()) {
                gridCard.addView(Ui.text(activity, "还没有事件，先在记录页右下角新建一个。",
                        Theme.CAPTION, Theme.MUTED));
            } else if (truncated) {
                Ui.add(gridCard, Ui.text(activity, "仅显示本期投入最多的 12 个事件",
                        Theme.TINY, Theme.MUTED), -1, -2, 0, 8, 0, 0);
            }
            Ui.add(page, gridCard, -1, -2, 0, 4, 0, 0);
        } else if (tab == Periods.MONTH) {
            Ui.add(page, Ui.text(activity, "每格一天，彩色即有记录",
                    Theme.META, Theme.MUTED), -1, -2, 0, 2, 0, 10);
            if (allEvents.isEmpty()) {
                Ui.add(page, Ui.text(activity, "还没有事件，先在记录页右下角新建一个。",
                        Theme.CAPTION, Theme.MUTED), -1, -2, 0, 0, 0, 0);
            }
            for (int i = 0; i < allEvents.size(); i += 2) {
                LinearLayout row = Ui.row(activity);
                row.setGravity(Gravity.TOP);
                Event left = allEvents.get(i);
                row.addView(monthCard(activity, left, colors.get(left.goalId), period,
                        byTitle.get(left.name)), halfCell(activity, true));
                if (i + 1 < allEvents.size()) {
                    Event right = allEvents.get(i + 1);
                    row.addView(monthCard(activity, right, colors.get(right.goalId), period,
                            byTitle.get(right.name)), halfCell(activity, false));
                } else {
                    row.addView(new View(activity), halfCell(activity, false));
                }
                Ui.add(page, row, -1, -2, 0, 0, 0, 8);
            }
        } else {
            Ui.add(page, Ui.text(activity, "每格一月，点击方块跳到对应月份",
                    Theme.META, Theme.MUTED), -1, -2, 0, 2, 0, 10);
            if (allEvents.isEmpty()) {
                Ui.add(page, Ui.text(activity, "还没有事件，先在记录页右下角新建一个。",
                        Theme.CAPTION, Theme.MUTED), -1, -2, 0, 0, 0, 0);
            }
            for (Event event : allEvents) {
                Ui.add(page, yearCard(activity, event, colors.get(event.goalId), period,
                        byTitle.get(event.name)), -1, -2, 0, 0, 0, 8);
            }
        }

        /* 大类分布 */
        LinearLayout goalCard = Ui.card(activity);
        goalCard.addView(Ui.strong(activity, "大类分布", Theme.SECTION, Theme.INK));
        Ui.add(goalCard, Ui.text(activity, "大类只在统计里出现", Theme.META, Theme.MUTED),
                -1, -2, 0, 4, 0, 6);
        long topMillis = 0L;
        String topName = "暂无";
        ArrayList<Long> pieValues = new ArrayList<>();
        ArrayList<Integer> pieColors = new ArrayList<>();
        for (Goal goal : goals) {
            long millis = store.totalFor(goal.id, period.from, period.to);
            pieValues.add(millis);
            pieColors.add(goal.color);
            if (millis > topMillis) {
                topMillis = millis;
                topName = goal.name;
            }
        }
        PieChartView pie = new PieChartView(activity);
        pie.setData(pieValues, pieColors, "本期总投入", Ui.duration(total));
        Ui.add(goalCard, pie, -1, 176, 0, 0, 0, 6);

        for (Goal goal : goals) {
            long millis = store.totalFor(goal.id, period.from, period.to);
            LinearLayout row = Ui.row(activity);
            row.setGravity(Gravity.CENTER_VERTICAL);
            View dot = new View(activity);
            dot.setBackground(Ui.shape(goal.color, 20f, activity));
            row.addView(dot, new LinearLayout.LayoutParams(Ui.dp(activity, 7), Ui.dp(activity, 7)));

            TextView name = Ui.text(activity, goal.name, 12.5f, Theme.INK);
            name.setSingleLine(true);
            name.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            nameParams.leftMargin = Ui.dp(activity, 8);
            row.addView(name, nameParams);

            row.addView(Ui.text(activity, Ui.duration(millis), Theme.META, Theme.MUTED));
            TextView percent = Ui.strong(activity, (total == 0 ? 0 : Math.round(millis * 100.0f / total)) + "%",
                    12.5f, goal.color);
            percent.setGravity(Gravity.END);
            LinearLayout.LayoutParams percentParams = new LinearLayout.LayoutParams(Ui.dp(activity, 42), -2);
            percentParams.leftMargin = Ui.dp(activity, 6);
            row.addView(percent, percentParams);
            Ui.add(goalCard, row, -1, 30, 0, 0, 0, 0);
        }
        if (goals.isEmpty()) {
            goalCard.addView(Ui.text(activity, "还没有大类", Theme.CAPTION, Theme.MUTED));
        }
        Ui.add(page, goalCard, -1, -2, 0, 8, 0, 0);

        /* 文字复盘 */
        int days = countDays(entries);
        LinearLayout reviewCard = Ui.card(activity);
        reviewCard.addView(Ui.strong(activity, "本期复盘", Theme.SECTION, Theme.INK));
        Ui.add(reviewCard, Ui.text(activity, "自动观察", Theme.CAPTION, Theme.ACCENT), -1, -2, 0, 2, 0, 0);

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
        Ui.add(page, reviewCard, -1, -2, 0, 8, 0, 0);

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
        Ui.add(page, export, -1, -2, 0, 8, 0, 0);

        return scroll;
    }

    private static View numberCard(MainActivity activity, String value, String label) {
        LinearLayout card = Ui.card(activity);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(Ui.dp(activity, 16), Ui.dp(activity, 12), Ui.dp(activity, 16), Ui.dp(activity, 12));
        card.addView(Ui.strong(activity, value, 26f, Theme.INK));
        Ui.add(card, Ui.text(activity, label, 12f, Theme.MUTED), -1, -2, 0, 2, 0, 0);
        return card;
    }

    private static LinearLayout.LayoutParams halfCell(MainActivity activity, boolean first) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -2, 1.0f);
        if (first) {
            params.rightMargin = Ui.dp(activity, 4);
        } else {
            params.leftMargin = Ui.dp(activity, 4);
        }
        return params;
    }

    private static View monthCard(MainActivity activity, Event event, Integer color,
                                  Period period, ArrayList<Entry> items) {
        final int accent = color == null ? Theme.ACCENT : color;
        LinearLayout card = Ui.card(activity);
        int pad = Ui.dp(activity, 12);
        card.setPadding(pad, pad, pad, Ui.dp(activity, 10));

        LinearLayout head = Ui.row(activity);
        head.setGravity(Gravity.CENTER_VERTICAL);
        View dot = new View(activity);
        dot.setBackground(Ui.shape(accent, 20f, activity));
        head.addView(dot, new LinearLayout.LayoutParams(Ui.dp(activity, 7), Ui.dp(activity, 7)));
        TextView name = Ui.text(activity, event.name, 12.5f, Theme.INK);
        name.setSingleLine(true);
        name.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        nameParams.leftMargin = Ui.dp(activity, 6);
        head.addView(name, nameParams);
        card.addView(head, new LinearLayout.LayoutParams(-1, -2));

        HashSet<Integer> recorded = new HashSet<>();
        long sum = 0L;
        if (items != null) {
            for (Entry entry : items) {
                recorded.add(Instant.ofEpochMilli(entry.start)
                        .atZone(ZoneId.systemDefault()).getDayOfMonth());
                sum += Store.overlap(entry, period.from, period.to);
            }
        }

        LocalDate first = period.start;
        int offset = first.getDayOfWeek().getValue() - 1;
        int cells = ((offset + first.lengthOfMonth() + 6) / 7) * 7;
        LocalDate today = LocalDate.now();
        for (int start = 0; start < cells; start += 7) {
            LinearLayout row = Ui.row(activity);
            for (int i = 0; i < 7; i++) {
                int day = start + i - offset + 1;
                View cell = new View(activity);
                if (day >= 1 && day <= first.lengthOfMonth()) {
                    LocalDate date = first.withDayOfMonth(day);
                    boolean has = recorded.contains(day);
                    int fill;
                    if (has) {
                        fill = accent;
                    } else if (date.isAfter(today)) {
                        fill = 0xFFF1F2EE;
                    } else {
                        fill = Ui.alpha(accent, 0.12f);
                    }
                    cell.setBackground(Ui.shape(fill, 3f, activity));
                }
                LinearLayout.LayoutParams cellParams =
                        new LinearLayout.LayoutParams(0, Ui.dp(activity, 12), 1.0f);
                cellParams.setMargins(Ui.dp(activity, 1.5f), Ui.dp(activity, 1.5f),
                        Ui.dp(activity, 1.5f), Ui.dp(activity, 1.5f));
                row.addView(cell, cellParams);
            }
            Ui.add(card, row, -1, -2, 0, start == 0 ? 8 : 0, 0, 0);
        }

        Ui.add(card, Ui.text(activity, "✓ " + recorded.size() + " 天   ·   ☀ " + Ui.duration(sum),
                10f, Theme.MUTED), -1, -2, 0, 8, 0, 0);
        return card;
    }

    private static View yearCard(final MainActivity activity, final Event event, Integer color,
                                 final Period period, ArrayList<Entry> items) {
        final int accent = color == null ? Theme.ACCENT : color;
        LinearLayout card = Ui.card(activity);

        HashMap<Integer, Long> months = new HashMap<>();
        long sum = 0L;
        if (items != null) {
            for (Entry entry : items) {
                int month = Instant.ofEpochMilli(entry.start)
                        .atZone(ZoneId.systemDefault()).getMonthValue();
                long millis = Store.overlap(entry, period.from, period.to);
                Long old = months.get(month);
                months.put(month, (old == null ? 0L : old) + millis);
                sum += millis;
            }
        }
        int activeMonths = 0;
        for (Long value : months.values()) {
            if (value > 0) {
                activeMonths++;
            }
        }

        LinearLayout head = Ui.row(activity);
        head.setGravity(Gravity.CENTER_VERTICAL);
        View dot = new View(activity);
        dot.setBackground(Ui.shape(accent, 20f, activity));
        head.addView(dot, new LinearLayout.LayoutParams(Ui.dp(activity, 7), Ui.dp(activity, 7)));
        TextView name = Ui.text(activity, event.name, 13f, Theme.INK);
        name.setSingleLine(true);
        name.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        nameParams.leftMargin = Ui.dp(activity, 8);
        head.addView(name, nameParams);
        TextView stats = Ui.text(activity, "✓ " + activeMonths + "   ·   ☀ " + Ui.duration(sum),
                10.5f, Theme.MUTED);
        head.addView(stats, new LinearLayout.LayoutParams(-2, -2));
        card.addView(head, new LinearLayout.LayoutParams(-1, -2));

        final LocalDate today = LocalDate.now();
        LinearLayout strip = Ui.row(activity);
        for (int month = 1; month <= 12; month++) {
            LocalDate monthStart = LocalDate.of(period.start.getYear(), month, 1);
            Long value = months.get(month);
            boolean has = value != null && value > 0;
            int fill;
            if (has) {
                fill = accent;
            } else if (monthStart.isAfter(today)) {
                fill = 0xFFF1F2EE;
            } else {
                fill = Ui.alpha(accent, 0.10f);
            }
            View cell = new View(activity);
            cell.setBackground(Ui.shape(fill, 4f, activity));
            final int target = month;
            cell.setOnClickListener(view -> {
                activity.cursor = LocalDate.of(period.start.getYear(), target, 1);
                activity.periodTab = Periods.MONTH;
                activity.render();
            });
            LinearLayout.LayoutParams cellParams =
                    new LinearLayout.LayoutParams(0, Ui.dp(activity, 24), 1.0f);
            cellParams.setMargins(Ui.dp(activity, 1.5f), 0, Ui.dp(activity, 1.5f), 0);
            strip.addView(cell, cellParams);
        }
        Ui.add(card, strip, -1, -2, 0, 12, 0, 0);

        LinearLayout labels = Ui.row(activity);
        for (int month = 1; month <= 12; month++) {
            TextView label = Ui.text(activity, String.valueOf(month), 8.5f, Theme.MUTED);
            label.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            labels.addView(label, labelParams);
        }
        Ui.add(card, labels, -1, -2, 0, 3, 0, 0);
        return card;
    }

    private static View gridHeader(MainActivity activity, ArrayList<Column> columns) {
        LinearLayout row = Ui.row(activity);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.addView(new View(activity), new LinearLayout.LayoutParams(Ui.dp(activity, 100), 1));
        for (Column column : columns) {
            TextView label = Ui.text(activity, column.label, 10.5f, Theme.MUTED);
            label.setGravity(Gravity.CENTER);
            row.addView(label, new LinearLayout.LayoutParams(0, -2, 1.0f));
        }
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, Ui.dp(activity, 24));
        row.setLayoutParams(params);
        return row;
    }

    private static View gridRow(MainActivity activity, final Event event, Integer color,
                                ArrayList<Column> columns, HashMap<String, Long> cells) {
        LinearLayout row = Ui.row(activity);
        row.setGravity(Gravity.CENTER_VERTICAL);

        LinearLayout label = Ui.row(activity);
        label.setGravity(Gravity.CENTER_VERTICAL);
        View dot = new View(activity);
        dot.setBackground(Ui.shape(color == null ? Theme.MUTED : color, 20f, activity));
        label.addView(dot, new LinearLayout.LayoutParams(Ui.dp(activity, 7), Ui.dp(activity, 7)));
        TextView name = Ui.text(activity, event.name, 12.5f, Theme.INK);
        name.setSingleLine(true);
        name.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams nameParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        nameParams.leftMargin = Ui.dp(activity, 8);
        nameParams.rightMargin = Ui.dp(activity, 6);
        label.addView(name, nameParams);
        row.addView(label, new LinearLayout.LayoutParams(Ui.dp(activity, 100), -1));

        long now = System.currentTimeMillis();
        for (int i = 0; i < columns.size(); i++) {
            Column column = columns.get(i);
            Long millis = cells.get(event.name + "|" + i);
            boolean recorded = millis != null && millis > 0;
            int fill;
            if (recorded) {
                fill = color == null ? Theme.ACCENT : color;
            } else if (column.to > now) {
                fill = 0xFFECEEE9;
            } else {
                fill = Ui.alpha(color == null ? Theme.ACCENT : color, 0.16f);
            }
            FrameLayout cell = new FrameLayout(activity);
            View point = new View(activity);
            point.setBackground(Ui.shape(fill, 20f, activity));
            FrameLayout.LayoutParams dotParams = new FrameLayout.LayoutParams(
                    Ui.dp(activity, 9), Ui.dp(activity, 9), Gravity.CENTER);
            cell.addView(point, dotParams);
            if (recorded) {
                final long value = millis;
                final String day = column.label;
                cell.setOnClickListener(view -> Ui.toast(activity,
                        "「" + event.name + "」" + day + " · " + Ui.duration(value)));
            }
            row.addView(cell, new LinearLayout.LayoutParams(0, -1, 1.0f));
        }
        return row;
    }

    private static ArrayList<Column> columns(int tab, Period period) {
        ArrayList<Column> columns = new ArrayList<>();
        if (tab == Periods.WEEK) {
            String[] names = {"一", "二", "三", "四", "五", "六", "日"};
            for (int i = 0; i < 7; i++) {
                LocalDate date = period.start.plusDays(i);
                columns.add(new Column(names[i], Periods.atStartOfDay(date),
                        Periods.atStartOfDay(date.plusDays(1L))));
            }
        } else if (tab == Periods.MONTH) {
            LocalDate cursor = period.start.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            int index = 1;
            while (cursor.isBefore(period.end)) {
                LocalDate from = cursor.isBefore(period.start) ? period.start : cursor;
                LocalDate to = cursor.plusWeeks(1L);
                if (to.isAfter(period.end)) {
                    to = period.end;
                }
                columns.add(new Column(String.valueOf(index), Periods.atStartOfDay(from),
                        Periods.atStartOfDay(to)));
                cursor = cursor.plusWeeks(1L);
                index++;
            }
        } else {
            for (int month = 1; month <= 12; month++) {
                LocalDate from = LocalDate.of(period.start.getYear(), month, 1);
                columns.add(new Column(String.valueOf(month), Periods.atStartOfDay(from),
                        Periods.atStartOfDay(from.plusMonths(1L))));
            }
        }
        return columns;
    }

    private static int columnIndex(ArrayList<Column> columns, long millis) {
        for (int i = 0; i < columns.size(); i++) {
            Column column = columns.get(i);
            if (millis >= column.from && millis < column.to) {
                return i;
            }
        }
        return -1;
    }

    private static String rangeLabel(int tab, Period period) {
        if (tab == Periods.WEEK) {
            DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy年MM月dd日", Locale.CHINA);
            return period.start.format(format) + " - " + period.end.minusDays(1L).format(format);
        }
        if (tab == Periods.MONTH) {
            return period.start.format(DateTimeFormatter.ofPattern("yyyy年M月", Locale.CHINA));
        }
        return period.start.format(DateTimeFormatter.ofPattern("yyyy年", Locale.CHINA));
    }

    private static int countDays(ArrayList<Entry> entries) {
        HashSet<LocalDate> days = new HashSet<>();
        for (Entry entry : entries) {
            days.add(Instant.ofEpochMilli(entry.start).atZone(ZoneId.systemDefault()).toLocalDate());
        }
        return days.size();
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

    private static final class Column {
        final String label;
        final long from;
        final long to;

        Column(String label, long from, long to) {
            this.label = label;
            this.from = from;
            this.to = to;
        }
    }
}
