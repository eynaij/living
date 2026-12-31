package com.shixu;

import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class StatsPage {
    private StatsPage() { }

    static View create(MainActivity activity) {
        Store store = activity.store;
        int type = activity.statsType;
        TimeUtil.Range range = TimeUtil.range(type, activity.statsAnchor);
        TimeUtil.Range previous = TimeUtil.range(type, TimeUtil.shift(type, activity.statsAnchor, -1));
        List<Store.Goal> goals = store.goals();
        long total = store.total(range.startMs, range.endMs);
        long previousTotal = store.total(previous.startMs, previous.endMs);
        List<Store.Entry> entries = store.entries(range.startMs, range.endMs);
        int activeDays = store.activeDays(range.startMs, range.endMs);

        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        LinearLayout body = Ui.column(activity);
        int padding = Ui.dp(activity, 20);
        body.setPadding(padding, Ui.dp(activity, 20), padding, Ui.dp(activity, 30));
        scroll.addView(body);
        body.addView(Ui.bold(activity, "统计复盘", 28, Ui.INK));
        body.addView(Ui.text(activity, "不只记录时间，也理解时间的意义。", 13, Ui.MUTED));

        LinearLayout tabs = Ui.row(activity);
        String[] names = {"日", "周", "月", "年"};
        for (int i = 0; i < 4; i++) {
            final int value = i;
            TextView tab = Ui.bold(activity, names[i], 14, type == i ? Color.WHITE : Ui.MUTED);
            tab.setGravity(Gravity.CENTER);
            tab.setBackground(Ui.rounded(type == i ? Ui.PRIMARY : Color.TRANSPARENT, 12, activity));
            tab.setOnClickListener(v -> {
                activity.statsType = value;
                activity.refresh();
            });
            LinearLayout.LayoutParams tabParams = new LinearLayout.LayoutParams(0, Ui.dp(activity, 40), 1);
            tabParams.setMargins(Ui.dp(activity, 3), 0, Ui.dp(activity, 3), 0);
            tabs.addView(tab, tabParams);
        }
        tabs.setBackground(Ui.rounded(Color.WHITE, 14, activity));
        tabs.setPadding(Ui.dp(activity, 2), Ui.dp(activity, 2), Ui.dp(activity, 2), Ui.dp(activity, 2));
        Ui.add(body, tabs, -1, -2, 0, 18, 0, 12);

        LinearLayout navigator = Ui.row(activity);
        TextView previousButton = Ui.text(activity, "〈  上一期", 13, Ui.PRIMARY);
        previousButton.setGravity(Gravity.CENTER);
        previousButton.setOnClickListener(v -> {
            activity.statsAnchor = TimeUtil.shift(type, activity.statsAnchor, -1);
            activity.refresh();
        });
        navigator.addView(previousButton, new LinearLayout.LayoutParams(0, Ui.dp(activity, 40), 1));
        TextView rangeLabel = Ui.bold(activity, range.label, 15, Ui.INK);
        rangeLabel.setGravity(Gravity.CENTER);
        rangeLabel.setOnClickListener(v -> {
            activity.statsAnchor = LocalDate.now();
            activity.refresh();
        });
        navigator.addView(rangeLabel, new LinearLayout.LayoutParams(0, Ui.dp(activity, 40), 1.4f));
        TextView nextButton = Ui.text(activity, "下一期  〉", 13, Ui.PRIMARY);
        nextButton.setGravity(Gravity.CENTER);
        nextButton.setOnClickListener(v -> {
            activity.statsAnchor = TimeUtil.shift(type, activity.statsAnchor, 1);
            activity.refresh();
        });
        navigator.addView(nextButton, new LinearLayout.LayoutParams(0, Ui.dp(activity, 40), 1));
        body.addView(navigator);

        LinearLayout summary = Ui.card(activity);
        summary.setBackground(Ui.rounded(Ui.PRIMARY, 20, activity));
        summary.addView(Ui.text(activity, "本期总投入", 13, Color.parseColor("#C7E1D8")));
        Ui.add(summary, Ui.bold(activity, Ui.duration(total), 30, Color.WHITE), -1, -2, 0, 5, 0, 7);
        summary.addView(Ui.text(activity, comparison(total, previousTotal), 13, Color.parseColor("#DDF3E9")));
        Ui.add(body, summary, -1, -2, 0, 5, 0, 12);

        LinearLayout metrics = Ui.row(activity);
        metrics.addView(metric(activity, entries.size() + " 次", "时间记录"), new LinearLayout.LayoutParams(0, Ui.dp(activity, 88), 1));
        View days = metric(activity, activeDays + " 天", "有记录的日子");
        LinearLayout.LayoutParams daysParams = new LinearLayout.LayoutParams(0, Ui.dp(activity, 88), 1);
        daysParams.leftMargin = Ui.dp(activity, 10);
        metrics.addView(days, daysParams);
        body.addView(metrics);

        LinearLayout rhythm = Ui.card(activity);
        rhythm.addView(Ui.bold(activity, "投入节奏", 18, Ui.INK));
        rhythm.addView(Ui.text(activity, rhythmLabel(type), 12, Ui.MUTED));
        ChartView bars = new ChartView(activity);
        List<TimeUtil.Bucket> buckets = TimeUtil.buckets(type, range);
        ArrayList<Long> values = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();
        for (TimeUtil.Bucket bucket : buckets) {
            values.add(store.total(bucket.startMs, bucket.endMs));
            labels.add(bucket.label);
        }
        bars.setBars(values, labels);
        Ui.add(rhythm, bars, -1, 190, 0, 8, 0, 0);
        Ui.add(body, rhythm, -1, -2, 0, 12, 0, 0);

        LinearLayout distribution = Ui.card(activity);
        distribution.addView(Ui.bold(activity, "目标分布", 18, Ui.INK));
        distribution.addView(Ui.text(activity, "看看时间正在塑造哪一个你", 12, Ui.MUTED));
        ArrayList<Long> goalTotals = new ArrayList<>();
        ArrayList<Integer> goalColors = new ArrayList<>();
        String topGoal = "暂无";
        long topDuration = 0;
        for (Store.Goal goal : goals) {
            long value = store.totalForGoal(goal.id, range.startMs, range.endMs);
            goalTotals.add(value);
            goalColors.add(goal.color);
            if (value > topDuration) {
                topDuration = value;
                topGoal = goal.name;
            }
        }
        ChartView donut = new ChartView(activity);
        donut.setDonut(goalTotals, goalColors, total);
        Ui.add(distribution, donut, -1, 190, 0, 5, 0, 4);
        for (int i = 0; i < goals.size(); i++) {
            Store.Goal goal = goals.get(i);
            long value = goalTotals.get(i);
            LinearLayout row = Ui.row(activity);
            View dot = new View(activity);
            dot.setBackground(Ui.rounded(goal.color, 10, activity));
            row.addView(dot, new LinearLayout.LayoutParams(Ui.dp(activity, 8), Ui.dp(activity, 8)));
            TextView goalName = Ui.text(activity, goal.name, 13, Ui.INK);
            Ui.add(row, goalName, -2, -2, 9, 0, 0, 0);
            LinearLayout.LayoutParams nameParams = (LinearLayout.LayoutParams) goalName.getLayoutParams();
            nameParams.width = 0;
            nameParams.weight = 1;
            int percent = total == 0 ? 0 : Math.round(value * 100f / total);
            row.addView(Ui.text(activity, Ui.duration(value), 12, Ui.MUTED));
            TextView share = Ui.bold(activity, percent + "%", 13, goal.color);
            share.setGravity(Gravity.END);
            Ui.add(row, share, 48, -2, 5, 0, 0, 0);
            Ui.add(distribution, row, -1, 38, 0, 0, 0, 0);
        }
        Ui.add(body, distribution, -1, -2, 0, 12, 0, 0);

        LinearLayout review = Ui.card(activity);
        review.addView(Ui.bold(activity, "本期复盘", 18, Ui.INK));
        review.addView(Ui.text(activity, "自动观察", 12, Ui.PRIMARY));
        TextView insights = Ui.text(activity, insights(store, goals, range, total, entries.size(), activeDays, topGoal, topDuration), 14, Ui.INK);
        insights.setLineSpacing(Ui.dp(activity, 5), 1.1f);
        Ui.add(review, insights, -1, -2, 0, 9, 0, 17);
        review.addView(Ui.divider(activity), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(activity, 1)));
        Ui.add(review, Ui.bold(activity, "写下你的思考", 15, Ui.INK), -1, -2, 0, 17, 0, 3);
        review.addView(Ui.text(activity, "哪些投入值得继续？下一周期要调整什么？", 12, Ui.MUTED));
        EditText reviewInput = Ui.multiline(activity, "记录收获、偏差与下一步行动……");
        reviewInput.setText(store.review(range.key));
        Ui.add(review, reviewInput, -1, -2, 0, 12, 0, 12);
        TextView save = Ui.button(activity, "保存复盘", Ui.PRIMARY, Color.WHITE);
        save.setOnClickListener(v -> {
            store.saveReview(range.key, reviewInput.getText().toString().trim());
            Ui.toast(activity, "本期复盘已保存");
        });
        review.addView(save, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(activity, 48)));
        Ui.add(body, review, -1, -2, 0, 12, 0, 0);

        LinearLayout exportCard = Ui.card(activity);
        exportCard.addView(Ui.bold(activity, "迁移到时象", 16, Ui.INK));
        TextView exportTip = Ui.text(activity, "导出时序里的目标、时间记录与复盘笔记，再到「时象」里导入。", 12, Ui.MUTED);
        exportTip.setLineSpacing(Ui.dp(activity, 3), 1.1f);
        Ui.add(exportCard, exportTip, -1, -2, 0, 6, 0, 12);
        TextView exportBtn = Ui.button(activity, "导出数据文件", Ui.PALE, Ui.PRIMARY);
        exportBtn.setOnClickListener(v -> activity.exportBackup());
        Ui.add(exportCard, exportBtn, -1, 44, 0, 0, 0, 0);
        Ui.add(body, exportCard, -1, -2, 0, 12, 0, 8);
        return scroll;
    }

    private static View metric(MainActivity activity, String value, String label) {
        LinearLayout card = Ui.card(activity);
        card.setGravity(Gravity.CENTER);
        TextView number = Ui.bold(activity, value, 20, Ui.INK);
        number.setGravity(Gravity.CENTER);
        card.addView(number);
        TextView caption = Ui.text(activity, label, 11, Ui.MUTED);
        caption.setGravity(Gravity.CENTER);
        card.addView(caption);
        return card;
    }

    private static String comparison(long current, long previous) {
        if (previous == 0) return current == 0 ? "与上一期一样，等待新的开始" : "较上一期新增 " + Ui.duration(current);
        double change = (current - previous) * 100.0 / previous;
        if (Math.abs(change) < 0.5) return "与上一期基本持平";
        return "较上一期" + (change > 0 ? "增加 " : "减少 ") + String.format(Locale.CHINA, "%.0f%%", Math.abs(change));
    }

    private static String rhythmLabel(int type) {
        if (type == TimeUtil.DAY) return "24 小时分布 · 柱顶数值为分钟";
        if (type == TimeUtil.WEEK) return "周一至周日 · 柱顶数值为小时";
        if (type == TimeUtil.MONTH) return "本月每日投入";
        return "逐月投入 · 柱顶数值为小时";
    }

    private static String insights(Store store, List<Store.Goal> goals, TimeUtil.Range range,
                                   long total, int count, int activeDays, String topGoal, long topDuration) {
        if (total == 0) {
            return "这一周期还没有时间记录。\n\n可以从一件小事开始，给重要目标一个具体的时间承诺。完成第一段记录后，这里会生成投入结构、节奏与目标建议。";
        }
        StringBuilder text = new StringBuilder();
        text.append("本期共投入 ").append(Ui.duration(total)).append("，完成 ").append(count).append(" 次记录。");
        if (topDuration > 0) {
            text.append("「").append(topGoal).append("」投入最多，占 ")
                    .append(Math.round(topDuration * 100f / total)).append("%。");
        }
        long periodDays = ChronoUnit.DAYS.between(range.date, range.endDate);
        text.append("\n\n有 ").append(activeDays).append(" 天留下记录，按周期计算平均每天投入 ")
                .append(Ui.duration(total / Math.max(1, periodDays))).append("。");
        Store.Goal attention = null;
        double lowest = Double.MAX_VALUE;
        double days = Math.max(1, periodDays);
        for (Store.Goal goal : goals) {
            if (goal.weeklyTargetMinutes <= 0) continue;
            long target = Math.round(goal.weeklyTargetMinutes * days / 7.0) * 60000L;
            if (target <= 0) continue;
            long actual = store.totalForGoal(goal.id, range.startMs, range.endMs);
            double completion = actual * 1.0 / target;
            if (completion < lowest) {
                lowest = completion;
                attention = goal;
            }
        }
        if (attention != null) {
            text.append("\n\n下一步可以关注「").append(attention.name).append("」，当前目标完成度约 ")
                    .append(Math.round(lowest * 100)).append("%。尝试为它预留一个固定、可执行的小时段。");
        }
        return text.toString();
    }
}
