package com.shixu.ui;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Entry;
import com.shixu.data.Goal;
import com.shixu.data.Period;
import com.shixu.data.Session;
import com.shixu.data.Store;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/** 记录页：今日概览、正在计时、快速开始与最近记录。 */
public final class RecordScreen {

    private RecordScreen() {
    }

    public static View build(MainActivity activity) {
        final Store store = activity.store;
        final Period today = Periods.of(Periods.DAY, LocalDate.now());
        final ArrayList<Entry> todayEntries = store.entries(today.from, today.to);
        final ArrayList<Goal> goals = store.goals();
        final Session session = store.session();

        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);

        LinearLayout page = Ui.column(activity);
        int padding = Ui.dp(activity, 20);
        page.setPadding(padding, Ui.dp(activity, 18), padding, Ui.dp(activity, 26));
        scroll.addView(page, new FrameLayout.LayoutParams(-1, -2));

        page.addView(Ui.strong(activity, "时序", Theme.PAGE, Theme.INK));
        Ui.add(page, Ui.text(activity, LocalDate.now().format(
                        DateTimeFormatter.ofPattern("yyyy年M月d日 EEEE", Locale.CHINA)),
                Theme.META, Theme.MUTED), -1, -2, 0, 6, 0, 0);
        Ui.add(page, Ui.text(activity, "把每一天，过成看得见的样子。", Theme.BODY, Theme.MUTED),
                -1, -2, 0, 4, 0, 16);

        /* 今日概览 */
        LinearLayout hero = Ui.card(activity);
        hero.setBackground(Ui.shape(Theme.ACCENT, Theme.R_CARD, activity));
        hero.setPadding(Ui.dp(activity, 18), Ui.dp(activity, 16),
                Ui.dp(activity, 18), Ui.dp(activity, 16));
        LinearLayout heroRow = Ui.row(activity);
        LinearLayout heroLeft = Ui.column(activity);
        heroLeft.addView(Ui.text(activity, "今日已投入", Theme.META, Theme.ON_ACCENT_MUTED));
        Ui.add(heroLeft, Ui.strong(activity, Ui.duration(store.total(today.from, today.to)),
                Theme.HERO, Color.WHITE), -1, -2, 0, 5, 0, 0);
        heroRow.addView(heroLeft, new LinearLayout.LayoutParams(0, -2, 1.0f));

        TextView count = Ui.text(activity, todayEntries.size() + " 次记录", Theme.META, Color.WHITE);
        count.setGravity(Gravity.CENTER);
        count.setPadding(Ui.dp(activity, 10), Ui.dp(activity, 5),
                Ui.dp(activity, 10), Ui.dp(activity, 5));
        count.setBackground(Ui.shape(0x2BFFFFFF, 20f, activity));
        heroRow.addView(count);
        hero.addView(heroRow);
        Ui.add(page, hero, -1, -2, 0, 0, 0, 12);

        if (session == null) {
            page.addView(buildIdleCard(activity, store, goals), new LinearLayout.LayoutParams(-1, -2));
        } else {
            page.addView(buildRunningCard(activity, store, session), new LinearLayout.LayoutParams(-1, -2));
        }

        if (session == null) {
            Ui.add(page, Ui.strong(activity, "快速开始", Theme.SECTION, Theme.INK),
                    -1, -2, 0, 22, 0, 3);
            Ui.add(page, Ui.text(activity, "点击预设事情，立即开始记录", Theme.META, Theme.MUTED),
                    -1, -2, 0, 0, 0, 10);
            page.addView(buildQuickStart(activity, store, goals), new LinearLayout.LayoutParams(-1, -2));
        }

        /* 最近记录 */
        LinearLayout header = Ui.row(activity);
        header.addView(Ui.strong(activity, "最近记录", Theme.SECTION, Theme.INK),
                new LinearLayout.LayoutParams(0, -2, 1.0f));
        header.addView(Ui.text(activity, "点击可编辑", Theme.CAPTION, Theme.MUTED));
        Ui.add(page, header, -1, -2, 0, 24, 0, 10);

        ArrayList<Entry> entries = store.entries();
        if (entries.isEmpty()) {
            LinearLayout empty = Ui.card(activity);
            empty.setGravity(Gravity.CENTER);
            TextView title = Ui.strong(activity, "第一段时光，等你记录", Theme.ITEM, Theme.INK);
            title.setGravity(Gravity.CENTER);
            empty.addView(title);
            TextView hint = Ui.text(activity, "完成计时或手动补录后，记录会出现在这里。",
                    Theme.META, Theme.MUTED);
            hint.setGravity(Gravity.CENTER);
            Ui.add(empty, hint, -1, -2, 0, 6, 0, 0);
            page.addView(empty);
        } else {
            int limit = Math.min(12, entries.size());
            for (int i = 0; i < limit; i++) {
                page.addView(buildEntryRow(activity, store, entries.get(i)));
            }
        }
        return scroll;
    }

    private static View buildIdleCard(MainActivity activity, final Store store, final ArrayList<Goal> goals) {
        LinearLayout card = Ui.card(activity);
        card.addView(Ui.strong(activity, "此刻，你在做什么？", Theme.CARD, Theme.INK));
        Ui.add(card, Ui.text(activity, "给这段时间一个名字，再归入一个目标。",
                Theme.META, Theme.MUTED), -1, -2, 0, 5, 0, 14);

        final AutoCompleteTextView input = new AutoCompleteTextView(activity);
        input.setTextSize(Theme.ITEM);
        input.setTextColor(Theme.INK);
        input.setHintTextColor(Theme.HINT);
        input.setHint("例如：阅读、项目推进、晨跑");
        input.setSingleLine(true);
        input.setThreshold(1);
        input.setPadding(Ui.dp(activity, 12), 0, Ui.dp(activity, 12), 0);
        input.setBackground(Ui.shape(Theme.FIELD, Theme.R_INNER, activity));
        Ui.add(card, input, -1, 46, 0, 0, 0, 0);

        final ArrayList<String> names = new ArrayList<>();
        for (Goal goal : goals) {
            names.add(goal.name);
        }
        final Spinner spinner = Ui.spinner(activity, names);
        Ui.add(card, spinner, -1, 44, 0, 8, 0, 0);

        spinner.setOnItemSelectedListener(new SimpleItemSelected() {
            @Override
            public void onItemSelected(int position) {
                if (position < 0 || position >= goals.size()) {
                    return;
                }
                ArrayList<String> suggestions = new ArrayList<>();
                Goal goal = goals.get(position);
                for (String name : goal.activities) {
                    if (!suggestions.contains(name)) {
                        suggestions.add(name);
                    }
                }
                for (Entry entry : store.entries()) {
                    if (goal.id.equals(entry.goalId) && !suggestions.contains(entry.title)) {
                        suggestions.add(entry.title);
                    }
                }
                input.setAdapter(Ui.dropdown(activity, suggestions));
            }
        });

        LinearLayout buttons = Ui.row(activity);
        TextView start = Ui.button(activity, "开始计时", Theme.ACCENT, Color.WHITE);
        start.setOnClickListener(view -> {
            if (goals.isEmpty()) {
                Ui.toast(activity, "请先创建一个目标");
                return;
            }
            String title = input.getText().toString().trim();
            if (title.isEmpty()) {
                input.setError("请填写正在做的事情");
                return;
            }
            Session session = new Session();
            session.title = title;
            session.goalId = goals.get(spinner.getSelectedItemPosition()).id;
            long now = System.currentTimeMillis();
            session.startedAt = now;
            session.resumedAt = now;
            session.running = true;
            store.setSession(session);
            activity.render();
        });
        buttons.addView(start, new LinearLayout.LayoutParams(0, Ui.dp(activity, 46), 1.0f));

        TextView manual = Ui.button(activity, "手动补录", Theme.ACCENT_SOFT, Theme.ACCENT);
        manual.setOnClickListener(view -> EntryDialog.show(activity, null));
        LinearLayout.LayoutParams manualParams = new LinearLayout.LayoutParams(0, Ui.dp(activity, 46), 1.0f);
        manualParams.leftMargin = Ui.dp(activity, 8);
        buttons.addView(manual, manualParams);
        Ui.add(card, buttons, -1, -2, 0, 12, 0, 0);
        return card;
    }

    private static View buildRunningCard(MainActivity activity, final Store store, final Session session) {
        Goal goal = store.goal(session.goalId);
        int goalColor = goal == null ? Theme.ACCENT : goal.color;

        LinearLayout card = Ui.card(activity);
        LinearLayout statusRow = Ui.row(activity);
        View dot = new View(activity);
        dot.setBackground(Ui.shape(session.running ? goalColor : Theme.WARN, 20f, activity));
        statusRow.addView(dot, new LinearLayout.LayoutParams(Ui.dp(activity, 8), Ui.dp(activity, 8)));
        Ui.add(statusRow, Ui.text(activity, session.running ? "正在记录" : "已暂停",
                Theme.META, goalColor), -2, -2, 7, 0, 0, 0);
        card.addView(statusRow);

        Ui.add(card, Ui.strong(activity, session.title, 19f, Theme.INK), -1, -2, 0, 12, 0, 2);
        card.addView(Ui.text(activity, goal == null ? "未分类" : goal.name, Theme.META, Theme.MUTED));

        TextView clock = Ui.strong(activity, Ui.clock(session.elapsed(System.currentTimeMillis())),
                Theme.TIMER, Theme.INK);
        clock.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
        clock.setGravity(Gravity.CENTER);
        Ui.add(card, clock, -1, -2, 0, 14, 0, 2);
        activity.timerText = clock;

        TextView started = Ui.text(activity, "开始于 " + Ui.dateTime(session.startedAt),
                Theme.CAPTION, Theme.MUTED);
        started.setGravity(Gravity.CENTER);
        card.addView(started);

        LinearLayout buttons = Ui.row(activity);
        TextView toggle = Ui.button(activity, session.running ? "暂停" : "继续",
                Theme.ACCENT_SOFT, Theme.ACCENT);
        toggle.setOnClickListener(view -> {
            Session current = store.session();
            if (current == null) {
                return;
            }
            long now = System.currentTimeMillis();
            if (current.running) {
                current.accumulated = current.elapsed(now);
                current.running = false;
            } else {
                current.resumedAt = now;
                current.running = true;
            }
            store.setSession(current);
            activity.render();
        });
        buttons.addView(toggle, new LinearLayout.LayoutParams(0, Ui.dp(activity, 46), 1.0f));

        TextView finish = Ui.button(activity, "完成并保存", Theme.ACCENT, Color.WHITE);
        finish.setOnClickListener(view -> {
            Session current = store.session();
            if (current == null) {
                return;
            }
            long elapsed = current.elapsed(System.currentTimeMillis());
            if (elapsed < 1000) {
                Ui.toast(activity, "记录不足 1 秒，请稍后再保存");
                return;
            }
            Entry entry = new Entry();
            entry.title = current.title;
            entry.goalId = current.goalId;
            entry.start = current.startedAt;
            entry.duration = elapsed;
            store.upsertEntry(entry);
            store.setSession(null);
            Ui.toast(activity, "已保存 " + Ui.duration(elapsed));
            activity.render();
        });
        LinearLayout.LayoutParams finishParams = new LinearLayout.LayoutParams(0, Ui.dp(activity, 46), 1.5f);
        finishParams.leftMargin = Ui.dp(activity, 8);
        buttons.addView(finish, finishParams);
        Ui.add(card, buttons, -1, -2, 0, 14, 0, 0);

        TextView giveUp = Ui.text(activity, "放弃本次计时", Theme.CAPTION, Theme.MUTED);
        giveUp.setGravity(Gravity.CENTER);
        giveUp.setOnClickListener(view -> EntryDialog.confirmDiscard(activity, store));
        Ui.add(card, giveUp, -1, 32, 0, 4, 0, 0);
        return card;
    }

    private static View buildQuickStart(final MainActivity activity, final Store store,
                                        final ArrayList<Goal> goals) {
        HorizontalScrollView scroll = new HorizontalScrollView(activity);
        scroll.setHorizontalScrollBarEnabled(false);
        LinearLayout chips = Ui.row(activity);
        int count = 0;
        for (final Goal goal : goals) {
            for (final String name : goal.activities) {
                if (count >= 10) {
                    break;
                }
                TextView chip = Ui.pill(activity, name);
                chip.setOnClickListener(view -> {
                    Session session = new Session();
                    session.title = name;
                    session.goalId = goal.id;
                    long now = System.currentTimeMillis();
                    session.startedAt = now;
                    session.resumedAt = now;
                    session.running = true;
                    store.setSession(session);
                    activity.render();
                });
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
                params.rightMargin = Ui.dp(activity, 8);
                chips.addView(chip, params);
                count++;
            }
        }
        scroll.addView(chips);
        return scroll;
    }

    private static View buildEntryRow(MainActivity activity, Store store, final Entry entry) {
        Goal goal = store.goal(entry.goalId);
        LinearLayout row = Ui.column(activity);
        row.setPadding(Ui.dp(activity, 14), Ui.dp(activity, 12),
                Ui.dp(activity, 14), Ui.dp(activity, 12));
        row.setBackground(Ui.shape(Theme.SURFACE, 12f, activity));

        LinearLayout top = Ui.row(activity);
        top.addView(Ui.text(activity, entry.title, Theme.ITEM, Theme.INK),
                new LinearLayout.LayoutParams(0, -2, 1.0f));
        top.addView(Ui.text(activity, Ui.duration(entry.duration), 12.5f,
                goal == null ? Theme.MUTED : goal.color));
        row.addView(top);

        String meta = (goal == null ? "未分类" : goal.name) + "  ·  "
                + new SimpleDateFormat("M月d日 HH:mm", Locale.CHINA).format(new Date(entry.start));
        Ui.add(row, Ui.text(activity, meta, Theme.META, Theme.MUTED), -1, -2, 0, 4, 0, 0);

        if (entry.note != null && !entry.note.trim().isEmpty()) {
            TextView note = Ui.text(activity, entry.note, Theme.META, Theme.MUTED);
            note.setSingleLine(true);
            Ui.add(row, note, -1, -2, 0, 3, 0, 0);
        }

        row.setOnClickListener(view -> EntryDialog.show(activity, entry));
        row.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        ((LinearLayout.LayoutParams) row.getLayoutParams()).bottomMargin = Ui.dp(activity, 8);
        return row;
    }
}
