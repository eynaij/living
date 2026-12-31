package com.shixiang.app;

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
        List<Goal> goals = store.goals();
        long total = store.total(range.startMs, range.endMs);
        long previousTotal = store.total(previous.startMs, previous.endMs);
        List<Store.Entry> entries = store.entries(range.startMs, range.endMs);
        int activeDays = store.activeDays(range.startMs, range.endMs);

        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        LinearLayout body = TimeUi.column(activity);
        int padding = TimeUi.dp(activity, 20);
        body.setPadding(padding, TimeUi.dp(activity, 20), padding, TimeUi.dp(activity, 30));
        scroll.addView(body);
        body.addView(TimeUi.bold(activity, "统计复盘", 28, TimeUi.INK));
        body.addView(TimeUi.text(activity, "不只记录时间，也理解时间的意义。", 13, TimeUi.MUTED));

        LinearLayout tabs = TimeUi.row(activity);
        String[] names = {"日", "周", "月", "年"};
        for (int i = 0; i < 4; i++) {
            final int value = i;
            TextView tab = TimeUi.bold(activity, names[i], 14, type == i ? Color.WHITE : TimeUi.MUTED);
            tab.setGravity(Gravity.CENTER);
            tab.setBackground(TimeUi.rounded(type == i ? TimeUi.PRIMARY : Color.TRANSPARENT, 12, activity));
            tab.setOnClickListener(v -> {
                activity.statsType = value;
                activity.refreshAll();
            });
            LinearLayout.LayoutParams tabParams = new LinearLayout.LayoutParams(0, TimeUi.dp(activity, 40), 1);
            tabParams.setMargins(TimeUi.dp(activity, 3), 0, TimeUi.dp(activity, 3), 0);
            tabs.addView(tab, tabParams);
        }
        tabs.setBackground(TimeUi.rounded(Color.WHITE, 14, activity));
        tabs.setPadding(TimeUi.dp(activity, 2), TimeUi.dp(activity, 2), TimeUi.dp(activity, 2), TimeUi.dp(activity, 2));
        TimeUi.add(body, tabs, -1, -2, 0, 18, 0, 12);

        LinearLayout navigator = TimeUi.row(activity);
        TextView previousButton = TimeUi.text(activity, "〈  上一期", 13, TimeUi.PRIMARY);
        previousButton.setGravity(Gravity.CENTER);
        previousButton.setOnClickListener(v -> {
            activity.statsAnchor = TimeUtil.shift(type, activity.statsAnchor, -1);
            activity.refreshAll();
        });
        navigator.addView(previousButton, new LinearLayout.LayoutParams(0, TimeUi.dp(activity, 40), 1));
        TextView rangeLabel = TimeUi.bold(activity, range.label, 15, TimeUi.INK);
        rangeLabel.setGravity(Gravity.CENTER);
        rangeLabel.setOnClickListener(v -> {
            activity.statsAnchor = LocalDate.now();
            activity.refreshAll();
        });
        navigator.addView(rangeLabel, new LinearLayout.LayoutParams(0, TimeUi.dp(activity, 40), 1.4f));
        TextView nextButton = TimeUi.text(activity, "下一期  〉", 13, TimeUi.PRIMARY);
        nextButton.setGravity(Gravity.CENTER);
        nextButton.setOnClickListener(v -> {
            activity.statsAnchor = TimeUtil.shift(type, activity.statsAnchor, 1);
            activity.refreshAll();
        });
        navigator.addView(nextButton, new LinearLayout.LayoutParams(0, TimeUi.dp(activity, 40), 1));
        body.addView(navigator);

        LinearLayout summary = TimeUi.card(activity);
        summary.setBackground(TimeUi.rounded(TimeUi.PRIMARY, 20, activity));
        summary.addView(TimeUi.text(activity, "本期总投入", 13, Color.parseColor("#C7E1D8")));
        TimeUi.add(summary, TimeUi.bold(activity, TimeUi.duration(total), 30, Color.WHITE), -1, -2, 0, 5, 0, 7);
        summary.addView(TimeUi.text(activity, comparison(total, previousTotal), 13, Color.parseColor("#DDF3E9")));
        TimeUi.add(body, summary, -1, -2, 0, 5, 0, 12);

        LinearLayout metrics = TimeUi.row(activity);
        metrics.addView(metric(activity, entries.size() + " 次", "时间记录"), new LinearLayout.LayoutParams(0, TimeUi.dp(activity, 88), 1));
        View days = metric(activity, activeDays + " 天", "有记录的日子");
        LinearLayout.LayoutParams daysParams = new LinearLayout.LayoutParams(0, TimeUi.dp(activity, 88), 1);
        daysParams.leftMargin = TimeUi.dp(activity, 10);
        metrics.addView(days, daysParams);
        body.addView(metrics);

        LinearLayout rhythm = TimeUi.card(activity);
        rhythm.addView(TimeUi.bold(activity, "投入节奏", 18, TimeUi.INK));
        rhythm.addView(TimeUi.text(activity, rhythmLabel(type), 12, TimeUi.MUTED));
        ChartView bars = new ChartView(activity);
        List<TimeUtil.Bucket> buckets = TimeUtil.buckets(type, range);
        ArrayList<Long> values = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();
        for (TimeUtil.Bucket bucket : buckets) {
            values.add(store.total(bucket.startMs, bucket.endMs));
            labels.add(bucket.label);
        }
        bars.setBars(values, labels);
        TimeUi.add(rhythm, bars, -1, 190, 0, 8, 0, 0);
        TimeUi.add(body, rhythm, -1, -2, 0, 12, 0, 0);

        LinearLayout distribution = TimeUi.card(activity);
        distribution.addView(TimeUi.bold(activity, "目标分布", 18, TimeUi.INK));
        distribution.addView(TimeUi.text(activity, "看看时间正在塑造哪一个你", 12, TimeUi.MUTED));
        ArrayList<Long> goalTotals = new ArrayList<>();
        ArrayList<Integer> goalColors = new ArrayList<>();
        String topGoal = "暂无";
        long topDuration = 0;
        for (Goal goal : goals) {
            long value = store.totalForGoal(goal.id, range.startMs, range.endMs);
            goalTotals.add(value);
            goalColors.add(goal.color);
            if (value > topDuration) {
                topDuration = value;
                topGoal = goal.title;
            }
        }
        ChartView donut = new ChartView(activity);
        donut.setDonut(goalTotals, goalColors, total);
        TimeUi.add(distribution, donut, -1, 190, 0, 5, 0, 4);
        for (int i = 0; i < goals.size(); i++) {
            Goal goal = goals.get(i);
            long value = goalTotals.get(i);
            LinearLayout row = TimeUi.row(activity);
            View dot = new View(activity);
            dot.setBackground(TimeUi.rounded(goal.color, 10, activity));
            row.addView(dot, new LinearLayout.LayoutParams(TimeUi.dp(activity, 8), TimeUi.dp(activity, 8)));
            TextView goalName = TimeUi.text(activity, goal.title, 13, TimeUi.INK);
            TimeUi.add(row, goalName, -2, -2, 9, 0, 0, 0);
            LinearLayout.LayoutParams nameParams = (LinearLayout.LayoutParams) goalName.getLayoutParams();
            nameParams.width = 0;
            nameParams.weight = 1;
            int percent = total == 0 ? 0 : Math.round(value * 100f / total);
            row.addView(TimeUi.text(activity, TimeUi.duration(value), 12, TimeUi.MUTED));
            TextView share = TimeUi.bold(activity, percent + "%", 13, goal.color);
            share.setGravity(Gravity.END);
            TimeUi.add(row, share, 48, -2, 5, 0, 0, 0);
            TimeUi.add(distribution, row, -1, 38, 0, 0, 0, 0);
        }
        TimeUi.add(body, distribution, -1, -2, 0, 12, 0, 0);

        LinearLayout review = TimeUi.card(activity);
        review.addView(TimeUi.bold(activity, "本期复盘", 18, TimeUi.INK));
        review.addView(TimeUi.text(activity, "自动观察", 12, TimeUi.PRIMARY));
        TextView insights = TimeUi.text(activity, insights(store, goals, range, total, entries.size(), activeDays, topGoal, topDuration), 14, TimeUi.INK);
        insights.setLineSpacing(TimeUi.dp(activity, 5), 1.1f);
        TimeUi.add(review, insights, -1, -2, 0, 9, 0, 17);
        review.addView(TimeUi.divider(activity), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, TimeUi.dp(activity, 1)));
        TimeUi.add(review, TimeUi.bold(activity, "写下你的思考", 15, TimeUi.INK), -1, -2, 0, 17, 0, 3);
        review.addView(TimeUi.text(activity, "哪些投入值得继续？下一周期要调整什么？", 12, TimeUi.MUTED));
        EditText reviewInput = TimeUi.multiline(activity, "记录收获、偏差与下一步行动……");
        reviewInput.setText(store.review(range.key));
        TimeUi.add(review, reviewInput, -1, -2, 0, 12, 0, 12);
        TextView save = TimeUi.button(activity, "保存复盘", TimeUi.PRIMARY, Color.WHITE);
        save.setOnClickListener(v -> {
            store.saveReview(range.key, reviewInput.getText().toString().trim());
            TimeUi.toast(activity, "本期复盘已保存");
        });
        review.addView(save, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, TimeUi.dp(activity, 48)));
        TimeUi.add(body, review, -1, -2, 0, 12, 0, 0);
        return scroll;
    }

    private static View metric(MainActivity activity, String value, String label) {
        LinearLayout card = TimeUi.card(activity);
        card.setGravity(Gravity.CENTER);
        TextView number = TimeUi.bold(activity, value, 20, TimeUi.INK);
        number.setGravity(Gravity.CENTER);
        card.addView(number);
        TextView caption = TimeUi.text(activity, label, 11, TimeUi.MUTED);
        caption.setGravity(Gravity.CENTER);
        card.addView(caption);
        return card;
    }

    private static String comparison(long current, long previous) {
        if (previous == 0) return current == 0 ? "与上一期一样，等待新的开始" : "较上一期新增 " + TimeUi.duration(current);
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

    private static String insights(Store store, List<Goal> goals, TimeUtil.Range range,
                                   long total, int count, int activeDays, String topGoal, long topDuration) {
        if (total == 0) {
            return "这一周期还没有时间记录。\n\n可以从一件小事开始，给重要目标一个具体的时间承诺。完成第一段记录后，这里会生成投入结构、节奏与目标建议。";
        }
        StringBuilder text = new StringBuilder();
        text.append("本期共投入 ").append(TimeUi.duration(total)).append("，完成 ").append(count).append(" 次记录。");
        if (topDuration > 0) {
            text.append("「").append(topGoal).append("」投入最多，占 ")
                    .append(Math.round(topDuration * 100f / total)).append("%。");
        }
        long periodDays = ChronoUnit.DAYS.between(range.date, range.endDate);
        text.append("\n\n有 ").append(activeDays).append(" 天留下记录，按周期计算平均每天投入 ")
                .append(TimeUi.duration(total / Math.max(1, periodDays))).append("。");
        Goal attention = null;
        double lowest = Double.MAX_VALUE;
        double days = Math.max(1, periodDays);
        for (Goal goal : goals) {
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
            text.append("\n\n下一步可以关注「").append(attention.title).append("」，当前目标完成度约 ")
                    .append(Math.round(lowest * 100)).append("%。尝试为它预留一个固定、可执行的小时段。");
        }
        return text.toString();
    }
}
