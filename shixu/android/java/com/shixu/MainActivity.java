package com.shixu;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import java.time.LocalDate;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class MainActivity extends Activity {
    Store store;
    int statsType = TimeUtil.WEEK;
    LocalDate statsAnchor = LocalDate.now();

    private FrameLayout content;
    private final ArrayList<TextView> navLabels = new ArrayList<>();
    private final ArrayList<View> navIndicators = new ArrayList<>();
    private int selectedTab;
    private TextView tickingView;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable ticker = new Runnable() {
        @Override public void run() {
            if (tickingView != null) {
                Store.Active active = store.active();
                if (active != null) tickingView.setText(Ui.clock(active.elapsed(System.currentTimeMillis())));
            }
            handler.postDelayed(this, 500);
        }
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        store = Store.get(this);
        Window window = getWindow();
        window.setStatusBarColor(Ui.BG);
        window.setNavigationBarColor(Color.WHITE);
        window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);

        LinearLayout root = Ui.column(this);
        root.setBackgroundColor(Ui.BG);
        content = new FrameLayout(this);
        root.addView(content, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));
        root.addView(buildNavigation(), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 68)));
        setContentView(root);
        selectTab(0);
    }

    @Override protected void onResume() {
        super.onResume();
        handler.removeCallbacks(ticker);
        handler.post(ticker);
        if (content != null && content.getChildCount() > 0) refresh();
    }

    private static final int REQ_EXPORT = 4101;

    void exportBackup() {
        Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("application/json");
        String stamp = new SimpleDateFormat("yyyyMMdd-HHmm", Locale.CHINA).format(new Date());
        intent.putExtra(Intent.EXTRA_TITLE, "shixu-backup-" + stamp + ".json");
        try {
            startActivityForResult(intent, REQ_EXPORT);
        } catch (Exception e) {
            Ui.toast(this, "无法打开文件选择器");
        }
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQ_EXPORT) return;
        if (resultCode != RESULT_OK || data == null || data.getData() == null) return;
        OutputStream out = null;
        try {
            out = getContentResolver().openOutputStream(data.getData());
            if (out == null) throw new IllegalStateException("无法写入文件");
            out.write(store.exportData().getBytes(StandardCharsets.UTF_8));
            out.flush();
            Ui.toast(this, "已导出数据，可在「时象」中导入");
        } catch (Exception e) {
            Ui.toast(this, "导出失败，请重试");
        } finally {
            if (out != null) {
                try { out.close(); } catch (Exception ignored) { }
            }
        }
    }

    @Override protected void onPause() {
        handler.removeCallbacks(ticker);
        super.onPause();
    }

    private View buildNavigation() {
        LinearLayout wrapper = Ui.column(this);
        wrapper.setBackgroundColor(Color.WHITE);
        wrapper.addView(Ui.divider(this), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 1)));
        LinearLayout nav = Ui.row(this);
        String[] names = {"记录", "目标", "导图", "复盘"};
        for (int i = 0; i < names.length; i++) {
            final int index = i;
            LinearLayout item = Ui.column(this);
            item.setGravity(Gravity.CENTER);
            item.setClickable(true);
            item.setOnClickListener(v -> selectTab(index));
            View indicator = new View(this);
            indicator.setBackground(Ui.rounded(Ui.PRIMARY, 4, this));
            item.addView(indicator, new LinearLayout.LayoutParams(Ui.dp(this, 24), Ui.dp(this, 3)));
            TextView label = Ui.bold(this, names[i], 13, Ui.MUTED);
            label.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            labelParams.topMargin = Ui.dp(this, 7);
            item.addView(label, labelParams);
            navLabels.add(label);
            navIndicators.add(indicator);
            nav.addView(item, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1));
        }
        wrapper.addView(nav, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));
        return wrapper;
    }

    private void selectTab(int index) {
        selectedTab = index;
        for (int i = 0; i < navLabels.size(); i++) {
            boolean selected = i == index;
            navLabels.get(i).setTextColor(selected ? Ui.PRIMARY : Ui.MUTED);
            navLabels.get(i).setTypeface(Typeface.create("sans-serif", selected ? Typeface.BOLD : Typeface.NORMAL));
            navIndicators.get(i).setBackgroundColor(selected ? Ui.PRIMARY : Color.TRANSPARENT);
        }
        refresh();
    }

    void refresh() {
        tickingView = null;
        content.removeAllViews();
        View page;
        if (selectedTab == 0) page = homePage();
        else if (selectedTab == 1) page = goalsPage();
        else if (selectedTab == 2) page = mindMapPage();
        else page = StatsPage.create(this);
        content.addView(page, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    private ScrollView scrollPage() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        return scroll;
    }

    private LinearLayout pageBody(ScrollView scroll) {
        LinearLayout body = Ui.column(this);
        int pad = Ui.dp(this, 20);
        body.setPadding(pad, Ui.dp(this, 20), pad, Ui.dp(this, 30));
        scroll.addView(body, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return body;
    }

    private View homePage() {
        ScrollView scroll = scrollPage();
        LinearLayout body = pageBody(scroll);
        Store.Active active = store.active();
        TimeUtil.Range today = TimeUtil.range(TimeUtil.DAY, LocalDate.now());
        List<Store.Entry> todayEntries = store.entries(today.startMs, today.endMs);

        TextView title = Ui.bold(this, "时序", 31, Ui.INK);
        body.addView(title);
        Ui.add(body, Ui.text(this, TimeUtil.today(), 13, Ui.MUTED), -1, -2, 0, 4, 0, 0);
        Ui.add(body, Ui.text(this, "把每一天，过成看得见的样子。", 15, Ui.MUTED), -1, -2, 0, 3, 0, 20);

        LinearLayout summary = Ui.card(this);
        summary.setBackground(Ui.rounded(Ui.PRIMARY, 22, this));
        LinearLayout summaryRow = Ui.row(this);
        LinearLayout totalBox = Ui.column(this);
        totalBox.addView(Ui.text(this, "今日已投入", 13, Color.parseColor("#C7E1D8")));
        TextView total = Ui.bold(this, Ui.duration(store.total(today.startMs, today.endMs)), 27, Color.WHITE);
        Ui.add(totalBox, total, -1, -2, 0, 4, 0, 0);
        summaryRow.addView(totalBox, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        TextView count = Ui.chip(this, todayEntries.size() + " 次记录", Ui.PRIMARY);
        count.setBackground(Ui.rounded(Color.parseColor("#DDF3E9"), 30, this));
        summaryRow.addView(count);
        summary.addView(summaryRow);
        body.addView(summary, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout timerCard = Ui.card(this);
        if (active == null) buildTimerSetup(timerCard);
        else buildRunningTimer(timerCard, active);
        Ui.add(body, timerCard, -1, -2, 0, 14, 0, 0);

        if (active == null) {
            Ui.add(body, Ui.bold(this, "快速开始", 18, Ui.INK), -1, -2, 0, 24, 0, 3);
            Ui.add(body, Ui.text(this, "点击预设事情，立即开始记录", 12, Ui.MUTED), -1, -2, 0, 0, 0, 10);
            HorizontalScrollView horizontal = new HorizontalScrollView(this);
            horizontal.setHorizontalScrollBarEnabled(false);
            LinearLayout chips = Ui.row(this);
            int added = 0;
            for (Store.Goal goal : store.goals()) {
                for (String activity : goal.activities) {
                    if (added++ >= 10) break;
                    TextView chip = Ui.chip(this, activity, goal.color);
                    chip.setOnClickListener(v -> startTimer(activity, goal.id));
                    Ui.add(chips, chip, -2, -2, 0, 0, 8, 0);
                }
                if (added >= 10) break;
            }
            horizontal.addView(chips);
            body.addView(horizontal, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }

        LinearLayout recentHeader = Ui.row(this);
        TextView recentTitle = Ui.bold(this, "最近记录", 19, Ui.INK);
        recentHeader.addView(recentTitle, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        recentHeader.addView(Ui.text(this, "点击可编辑", 12, Ui.MUTED));
        Ui.add(body, recentHeader, -1, -2, 0, 27, 0, 11);
        List<Store.Entry> entries = store.entries();
        if (entries.isEmpty()) {
            LinearLayout empty = Ui.card(this);
            TextView emptyTitle = Ui.bold(this, "第一段时光，等你记录", 16, Ui.INK);
            emptyTitle.setGravity(Gravity.CENTER);
            empty.addView(emptyTitle);
            TextView emptyText = Ui.text(this, "完成计时或手动补录后，记录会出现在这里。", 13, Ui.MUTED);
            emptyText.setGravity(Gravity.CENTER);
            Ui.add(empty, emptyText, -1, -2, 0, 7, 0, 0);
            body.addView(empty);
        } else {
            int limit = Math.min(12, entries.size());
            for (int i = 0; i < limit; i++) {
                View item = entryView(entries.get(i));
                Ui.add(body, item, -1, -2, 0, 0, 0, 9);
            }
        }
        return scroll;
    }

    private void buildTimerSetup(LinearLayout card) {
        card.addView(Ui.bold(this, "此刻，你在做什么？", 20, Ui.INK));
        Ui.add(card, Ui.text(this, "给这段时间一个名字，再归入一个目标。", 13, Ui.MUTED), -1, -2, 0, 5, 0, 16);

        List<Store.Goal> goals = store.goals();
        AutoCompleteTextView activityInput = new AutoCompleteTextView(this);
        activityInput.setTextSize(16);
        activityInput.setTextColor(Ui.INK);
        activityInput.setHintTextColor(Color.parseColor("#9AA59F"));
        activityInput.setHint("例如：阅读、项目推进、晨跑");
        activityInput.setSingleLine(true);
        activityInput.setThreshold(1);
        activityInput.setPadding(Ui.dp(this, 14), 0, Ui.dp(this, 14), 0);
        activityInput.setBackground(Ui.rounded(Color.parseColor("#F4F6F3"), 12, this));
        Ui.add(card, activityInput, -1, 52, 0, 0, 0, 11);

        Spinner goalSpinner = new Spinner(this);
        ArrayList<String> names = new ArrayList<>();
        for (Store.Goal goal : goals) names.add(goal.name);
        ArrayAdapter<String> goalAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, names);
        goalAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        goalSpinner.setAdapter(goalAdapter);
        goalSpinner.setBackground(Ui.outlined(Color.WHITE, Ui.LINE, 12, this));
        goalSpinner.setPadding(Ui.dp(this, 10), 0, Ui.dp(this, 10), 0);
        Ui.add(card, goalSpinner, -1, 50, 0, 0, 0, 14);
        goalSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (goals.isEmpty()) return;
                ArrayAdapter<String> suggestions = new ArrayAdapter<>(MainActivity.this,
                        android.R.layout.simple_dropdown_item_1line, store.activityNames(goals.get(position).id));
                activityInput.setAdapter(suggestions);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) { }
        });

        LinearLayout actions = Ui.row(this);
        TextView start = Ui.button(this, "开始计时", Ui.PRIMARY, Color.WHITE);
        start.setOnClickListener(v -> {
            if (goals.isEmpty()) {
                Ui.toast(this, "请先创建一个目标");
                return;
            }
            String title = activityInput.getText().toString().trim();
            if (title.isEmpty()) {
                activityInput.setError("请填写正在做的事情");
                return;
            }
            startTimer(title, goals.get(goalSpinner.getSelectedItemPosition()).id);
        });
        actions.addView(start, new LinearLayout.LayoutParams(0, Ui.dp(this, 50), 1));
        TextView manual = Ui.button(this, "手动补录", Ui.PALE, Ui.PRIMARY);
        manual.setOnClickListener(v -> EditDialogs.entry(this, null));
        LinearLayout.LayoutParams manualParams = new LinearLayout.LayoutParams(0, Ui.dp(this, 50), 1);
        manualParams.leftMargin = Ui.dp(this, 10);
        actions.addView(manual, manualParams);
        card.addView(actions);
    }

    private void buildRunningTimer(LinearLayout card, Store.Active active) {
        Store.Goal goal = store.goalById(active.goalId);
        int color = goal == null ? Ui.PRIMARY : goal.color;
        LinearLayout status = Ui.row(this);
        View dot = new View(this);
        dot.setBackground(Ui.rounded(active.running ? color : Ui.GOLD, 20, this));
        status.addView(dot, new LinearLayout.LayoutParams(Ui.dp(this, 9), Ui.dp(this, 9)));
        TextView statusText = Ui.bold(this, active.running ? "正在记录" : "已暂停", 13, color);
        Ui.add(status, statusText, -2, -2, 7, 0, 0, 0);
        card.addView(status);
        Ui.add(card, Ui.bold(this, active.title, 23, Ui.INK), -1, -2, 0, 13, 0, 2);
        card.addView(Ui.text(this, goal == null ? "未分类" : goal.name, 13, Ui.MUTED));
        tickingView = Ui.bold(this, Ui.clock(active.elapsed(System.currentTimeMillis())), 43, Ui.INK);
        tickingView.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
        tickingView.setGravity(Gravity.CENTER);
        Ui.add(card, tickingView, -1, -2, 0, 16, 0, 3);
        TextView since = Ui.text(this, "开始于 " + Ui.dateTime(active.startedAt), 12, Ui.MUTED);
        since.setGravity(Gravity.CENTER);
        card.addView(since);

        LinearLayout actions = Ui.row(this);
        TextView pause = Ui.button(this, active.running ? "暂停" : "继续", Ui.PALE, Ui.PRIMARY);
        pause.setOnClickListener(v -> togglePause());
        actions.addView(pause, new LinearLayout.LayoutParams(0, Ui.dp(this, 50), 1));
        TextView finish = Ui.button(this, "完成并保存", Ui.PRIMARY, Color.WHITE);
        finish.setOnClickListener(v -> finishTimer());
        LinearLayout.LayoutParams finishParams = new LinearLayout.LayoutParams(0, Ui.dp(this, 50), 1.5f);
        finishParams.leftMargin = Ui.dp(this, 10);
        actions.addView(finish, finishParams);
        Ui.add(card, actions, -1, -2, 0, 18, 0, 0);
        TextView cancel = Ui.text(this, "放弃本次计时", 12, Ui.MUTED);
        cancel.setGravity(Gravity.CENTER);
        cancel.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("放弃本次计时？")
                .setMessage("本次经过的时间将不会保存。")
                .setNegativeButton("继续记录", null)
                .setPositiveButton("放弃", (d, w) -> {
                    store.saveActive(null);
                    refresh();
                }).show());
        Ui.add(card, cancel, -1, 40, 0, 6, 0, -8);
    }

    private void startTimer(String title, String goalId) {
        Store.Active active = new Store.Active();
        active.title = title;
        active.goalId = goalId;
        active.startedAt = System.currentTimeMillis();
        active.resumedAt = active.startedAt;
        active.running = true;
        store.saveActive(active);
        refresh();
    }

    private void togglePause() {
        Store.Active active = store.active();
        if (active == null) return;
        long now = System.currentTimeMillis();
        if (active.running) {
            active.accumulatedMs = active.elapsed(now);
            active.running = false;
        } else {
            active.resumedAt = now;
            active.running = true;
        }
        store.saveActive(active);
        refresh();
    }

    private void finishTimer() {
        Store.Active active = store.active();
        if (active == null) return;
        long duration = active.elapsed(System.currentTimeMillis());
        if (duration < 1000) {
            Ui.toast(this, "记录不足 1 秒，请稍后再保存");
            return;
        }
        Store.Entry entry = new Store.Entry();
        entry.title = active.title;
        entry.goalId = active.goalId;
        entry.startMs = active.startedAt;
        entry.durationMs = duration;
        store.saveEntry(entry);
        store.saveActive(null);
        Ui.toast(this, "已保存 " + Ui.duration(duration));
        refresh();
    }

    private View entryView(Store.Entry entry) {
        Store.Goal goal = store.goalById(entry.goalId);
        int color = goal == null ? Ui.MUTED : goal.color;
        LinearLayout card = Ui.row(this);
        card.setPadding(Ui.dp(this, 14), Ui.dp(this, 13), Ui.dp(this, 14), Ui.dp(this, 13));
        card.setBackground(Ui.rounded(Color.WHITE, 16, this));
        View stripe = new View(this);
        stripe.setBackground(Ui.rounded(color, 8, this));
        card.addView(stripe, new LinearLayout.LayoutParams(Ui.dp(this, 4), Ui.dp(this, 42)));
        LinearLayout info = Ui.column(this);
        info.addView(Ui.bold(this, entry.title, 15, Ui.INK));
        String subtitle = (goal == null ? "未分类" : goal.name) + "  ·  " + Ui.dayTime(entry.startMs);
        info.addView(Ui.text(this, subtitle, 12, Ui.MUTED));
        if (entry.note != null && !entry.note.trim().isEmpty()) {
            TextView note = Ui.text(this, entry.note, 12, Ui.MUTED);
            note.setMaxLines(1);
            info.addView(note);
        }
        LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        infoParams.leftMargin = Ui.dp(this, 12);
        infoParams.rightMargin = Ui.dp(this, 8);
        card.addView(info, infoParams);
        card.addView(Ui.bold(this, Ui.duration(entry.durationMs), 14, color));
        card.setOnClickListener(v -> EditDialogs.entry(this, entry));
        return card;
    }

    private View goalsPage() {
        ScrollView scroll = scrollPage();
        LinearLayout body = pageBody(scroll);
        LinearLayout heading = Ui.row(this);
        LinearLayout headingText = Ui.column(this);
        headingText.addView(Ui.bold(this, "目标分类", 28, Ui.INK));
        headingText.addView(Ui.text(this, "让每一份投入，都有方向。", 13, Ui.MUTED));
        heading.addView(headingText, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        TextView add = Ui.button(this, "新建目标", Ui.PRIMARY, Color.WHITE);
        add.setOnClickListener(v -> EditDialogs.goal(this, null));
        heading.addView(add, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, Ui.dp(this, 44)));
        body.addView(heading);

        TimeUtil.Range week = TimeUtil.range(TimeUtil.WEEK, LocalDate.now());
        List<Store.Goal> goals = store.goals();
        long target = 0;
        for (Store.Goal goal : goals) target += goal.weeklyTargetMinutes * 60000L;
        long actual = store.total(week.startMs, week.endMs);
        LinearLayout weekly = Ui.card(this);
        LinearLayout weeklyRow = Ui.row(this);
        weeklyRow.addView(Ui.bold(this, "本周目标投入", 15, Ui.INK), new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        weeklyRow.addView(Ui.bold(this, Ui.duration(actual) + " / " + Ui.duration(target), 14, Ui.PRIMARY));
        weekly.addView(weeklyRow);
        ProgressBar totalProgress = Ui.progress(this, Ui.PRIMARY);
        totalProgress.setProgress(target == 0 ? 0 : (int) Math.min(100, Math.round(actual * 100.0 / target)));
        Ui.add(weekly, totalProgress, -1, 7, 0, 13, 0, 0);
        Ui.add(body, weekly, -1, -2, 0, 20, 0, 16);

        for (Store.Goal goal : goals) {
            LinearLayout card = Ui.card(this);
            LinearLayout top = Ui.row(this);
            View mark = new View(this);
            mark.setBackground(Ui.rounded(goal.color, 20, this));
            top.addView(mark, new LinearLayout.LayoutParams(Ui.dp(this, 11), Ui.dp(this, 11)));
            TextView name = Ui.bold(this, goal.name, 19, Ui.INK);
            Ui.add(top, name, -2, -2, 9, 0, 0, 0);
            LinearLayout.LayoutParams nameParams = (LinearLayout.LayoutParams) name.getLayoutParams();
            nameParams.width = 0;
            nameParams.weight = 1;
            TextView edit = Ui.text(this, "编辑", 13, Ui.PRIMARY);
            edit.setPadding(Ui.dp(this, 12), Ui.dp(this, 8), 0, Ui.dp(this, 8));
            top.addView(edit);
            card.addView(top);

            long used = store.totalForGoal(goal.id, week.startMs, week.endMs);
            long goalTarget = goal.weeklyTargetMinutes * 60000L;
            int progress = goalTarget == 0 ? 0 : (int) Math.min(100, Math.round(used * 100.0 / goalTarget));
            LinearLayout numbers = Ui.row(this);
            numbers.addView(Ui.bold(this, Ui.duration(used), 23, goal.color), new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
            numbers.addView(Ui.text(this, "周目标 " + Ui.duration(goalTarget) + "  ·  " + progress + "%", 12, Ui.MUTED));
            Ui.add(card, numbers, -1, -2, 0, 15, 0, 7);
            ProgressBar bar = Ui.progress(this, goal.color);
            bar.setProgress(progress);
            card.addView(bar, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 7)));
            Ui.add(card, Ui.text(this, "预设事情", 12, Ui.MUTED), -1, -2, 0, 16, 0, 7);
            HorizontalScrollView activityScroll = new HorizontalScrollView(this);
            activityScroll.setHorizontalScrollBarEnabled(false);
            LinearLayout activities = Ui.row(this);
            for (String activity : goal.activities) {
                Ui.add(activities, Ui.chip(this, activity, goal.color), -2, -2, 0, 0, 7, 0);
            }
            if (goal.activities.isEmpty()) activities.addView(Ui.text(this, "尚未设置，可在编辑中添加", 12, Ui.MUTED));
            activityScroll.addView(activities);
            card.addView(activityScroll);
            card.setOnClickListener(v -> EditDialogs.goal(this, goal));
            Ui.add(body, card, -1, -2, 0, 0, 0, 12);
        }
        return scroll;
    }

    private View mindMapPage() {
        LinearLayout body = Ui.column(this);
        body.setPadding(Ui.dp(this, 20), Ui.dp(this, 20), Ui.dp(this, 20), Ui.dp(this, 12));
        body.addView(Ui.bold(this, "目标思维导图", 28, Ui.INK));
        body.addView(Ui.text(this, "从人生目标，看见每一件事情的去向。", 13, Ui.MUTED));
        LinearLayout controls = Ui.row(this);
        Spinner period = new Spinner(this);
        String[] labels = {"全部时间", "今日", "本周", "本月", "今年"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, labels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        period.setAdapter(adapter);
        period.setSelection(0);
        controls.addView(period, new LinearLayout.LayoutParams(0, Ui.dp(this, 48), 1));
        TextView reset = Ui.button(this, "复位", Ui.PALE, Ui.PRIMARY);
        LinearLayout.LayoutParams resetParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, Ui.dp(this, 44));
        resetParams.leftMargin = Ui.dp(this, 10);
        controls.addView(reset, resetParams);
        Ui.add(body, controls, -1, -2, 0, 14, 0, 10);
        MindMapView map = new MindMapView(this, store);
        reset.setOnClickListener(v -> map.resetView());
        period.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                map.setPeriod(position);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) { }
        });
        body.addView(map, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));
        TextView hint = Ui.text(this, "点击目标展开或收起 · 拖动查看 · 双指缩放", 12, Ui.MUTED);
        hint.setGravity(Gravity.CENTER);
        Ui.add(body, hint, -1, 28, 0, 5, 0, 0);
        return body;
    }
}
