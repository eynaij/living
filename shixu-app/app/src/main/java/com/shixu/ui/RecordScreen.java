package com.shixu.ui;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Entry;
import com.shixu.data.Event;
import com.shixu.data.Goal;
import com.shixu.data.Period;
import com.shixu.data.Session;
import com.shixu.data.Store;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/** 记录页：只有进行中的计时、事件网格与新增入口，大类不在这里出现。 */
public final class RecordScreen {

    private RecordScreen() {
    }

    public static View build(final MainActivity activity) {
        final Store store = activity.store;
        final Period today = Periods.of(Periods.DAY, LocalDate.now());
        final ArrayList<Event> events = store.events();
        final ArrayList<Session> sessions = store.sessions();

        FrameLayout root = new FrameLayout(activity);

        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        LinearLayout page = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        page.setPadding(side, Ui.dp(activity, 18), side, Ui.dp(activity, 96));
        scroll.addView(page, new FrameLayout.LayoutParams(-1, -2));
        root.addView(scroll, new FrameLayout.LayoutParams(-1, -1));

        page.addView(Ui.strong(activity, "记录", Theme.PAGE, Theme.INK));
        String dateText = LocalDate.now().format(
                DateTimeFormatter.ofPattern("M月d日 EEE", Locale.CHINA))
                + "  ·  今天 " + Ui.duration(store.total(today.from, today.to));
        Ui.add(page, Ui.text(activity, dateText, Theme.META, Theme.MUTED), -1, -2, 0, 6, 0, 0);

        final HashMap<String, TextView> timers = new HashMap<>();
        if (!sessions.isEmpty()) {
            sectionHeader(activity, page, "正在进行", null, 20);
            for (Session session : sessions) {
                page.addView(buildSessionRow(activity, store, session, timers));
            }
        }

        sectionHeader(activity, page, "事件", "点击开始 · 长按编辑",
                sessions.isEmpty() ? 24 : 20);
        page.addView(buildGrid(activity, store, events, sessions));
        if (events.isEmpty()) {
            Ui.add(page, Ui.text(activity, "还没有事件，点右下角的「+」添加一个。",
                    Theme.META, Theme.MUTED), -1, -2, 0, 8, 0, 0);
        }

        ArrayList<Entry> entries = store.entries();
        int limit = Math.min(8, entries.size());
        if (limit > 0) {
            sectionHeader(activity, page, "最近记录", "补录", 26);
            for (int i = 0; i < limit; i++) {
                if (i > 0) {
                    page.addView(Ui.divider(activity), new LinearLayout.LayoutParams(-1, Ui.dp(activity, 1f)));
                }
                page.addView(buildEntryRow(activity, entries.get(i)));
            }
        }

        TextView add = Ui.strong(activity, "+", 26f, Color.WHITE);
        add.setGravity(Gravity.CENTER);
        add.setClickable(true);
        add.setContentDescription("新建事件");
        add.setBackground(Ui.shape(Theme.ACCENT, 26f, activity));
        add.setOnClickListener(view -> EventDialog.show(activity, null));
        FrameLayout.LayoutParams fabParams = new FrameLayout.LayoutParams(
                Ui.dp(activity, 52), Ui.dp(activity, 52), Gravity.BOTTOM | Gravity.END);
        fabParams.setMargins(0, 0, Ui.dp(activity, 20), Ui.dp(activity, 24));
        root.addView(add, fabParams);

        activity.onTick = () -> {
            long now = System.currentTimeMillis();
            for (Session session : store.sessions()) {
                TextView clock = timers.get(key(session));
                if (clock != null) {
                    clock.setText(Ui.clock(session.elapsed(now)));
                }
            }
        };
        return root;
    }

    /** 小节标题：左侧标题，右侧可选的操作文字。 */
    private static void sectionHeader(final MainActivity activity, LinearLayout page,
                                      String title, String action, float topMargin) {
        LinearLayout header = Ui.row(activity);
        header.addView(Ui.strong(activity, title, Theme.SECTION, Theme.INK),
                new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (action != null) {
            TextView actionView = Ui.text(activity, action, Theme.TINY, Theme.MUTED);
            if ("补录".equals(action)) {
                actionView.setTextColor(Theme.ACCENT);
                actionView.setTextSize(Theme.META);
                actionView.setPadding(Ui.dp(activity, 10), Ui.dp(activity, 4),
                        0, Ui.dp(activity, 4));
                actionView.setOnClickListener(view -> EntryDialog.show(activity, null));
            }
            header.addView(actionView);
        }
        Ui.add(page, header, -1, -2, 0, topMargin, 0, 10);
    }

    private static String key(Session session) {
        return session.eventId == null || session.eventId.isEmpty()
                ? session.title : session.eventId;
    }

    private static View buildSessionRow(final MainActivity activity, final Store store,
                                        final Session session, HashMap<String, TextView> timers) {
        LinearLayout row = Ui.row(activity);
        row.setBackground(Ui.shape(Theme.SURFACE, 12f, activity));
        int padH = Ui.dp(activity, 14);
        row.setPadding(padH, Ui.dp(activity, 10), Ui.dp(activity, 8), Ui.dp(activity, 10));

        LinearLayout left = Ui.column(activity);
        left.addView(Ui.strong(activity, session.title, Theme.ITEM, Theme.INK));
        TextView clock = Ui.text(activity, Ui.clock(session.elapsed(System.currentTimeMillis())),
                20f, Theme.INK);
        clock.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
        clock.setLineSpacing(0.0f, 1.0f);
        Ui.add(left, clock, -1, -2, 0, 2, 0, 0);
        row.addView(left, new LinearLayout.LayoutParams(0, -2, 1.0f));
        timers.put(key(session), clock);

        TextView toggle = circleButton(activity, session.running ? "❚❚" : "▶",
                Theme.ACCENT_SOFT, Theme.ACCENT, 13f);
        toggle.setOnClickListener(view -> {
            ArrayList<Session> list = store.sessions();
            long now = System.currentTimeMillis();
            for (Session item : list) {
                if (key(item).equals(key(session))) {
                    if (item.running) {
                        item.accumulated = item.elapsed(now);
                        item.running = false;
                    } else {
                        item.resumedAt = now;
                        item.running = true;
                    }
                }
            }
            store.saveSessions(list);
            activity.render();
        });
        LinearLayout.LayoutParams toggleParams = new LinearLayout.LayoutParams(
                Ui.dp(activity, 36), Ui.dp(activity, 36));
        toggleParams.leftMargin = Ui.dp(activity, 8);
        row.addView(toggle, toggleParams);

        TextView stop = circleButton(activity, "■", Ui.alpha(0xFFE56B6F, 0.12f),
                0xFFE56B6F, 11f);
        stop.setOnClickListener(view -> stopSession(activity, store, session));
        LinearLayout.LayoutParams stopParams = new LinearLayout.LayoutParams(
                Ui.dp(activity, 36), Ui.dp(activity, 36));
        stopParams.leftMargin = Ui.dp(activity, 8);
        row.addView(stop, stopParams);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = Ui.dp(activity, 8);
        row.setLayoutParams(params);
        return row;
    }

    private static TextView circleButton(MainActivity activity, String label,
                                         int background, int foreground, float size) {
        TextView view = Ui.strong(activity, label, size, foreground);
        view.setGravity(Gravity.CENTER);
        view.setClickable(true);
        view.setBackground(Ui.shape(background, 18f, activity));
        return view;
    }

    private static void stopSession(final MainActivity activity, final Store store, Session target) {
        long elapsed = target.elapsed(System.currentTimeMillis());
        ArrayList<Session> list = store.sessions();
        for (int i = list.size() - 1; i >= 0; i--) {
            if (key(list.get(i)).equals(key(target))) {
                list.remove(i);
            }
        }
        store.saveSessions(list);
        if (elapsed >= 1000) {
            Entry entry = new Entry();
            entry.title = target.title;
            entry.goalId = target.goalId;
            entry.start = target.startedAt;
            entry.duration = elapsed;
            store.upsertEntry(entry);
            Ui.toast(activity, "已记录 " + target.title + " " + Ui.duration(elapsed));
        }
        activity.render();
    }

    private static View buildGrid(final MainActivity activity, final Store store,
                                  ArrayList<Event> events, ArrayList<Session> sessions) {
        LinearLayout grid = Ui.column(activity);
        HashMap<String, Integer> colors = new HashMap<>();
        for (Goal goal : store.goals()) {
            colors.put(goal.id, goal.color);
        }
        int columns = 4;
        LinearLayout row = null;
        for (int i = 0; i < events.size(); i++) {
            final Event event = events.get(i);
            if (i % columns == 0) {
                row = Ui.row(activity);
                grid.addView(row, new LinearLayout.LayoutParams(-1, -2));
            }
            boolean running = isRunning(sessions, event.id);
            Integer stored = colors.get(event.goalId);
            int color = stored == null ? Theme.ACCENT : stored;
            LinearLayout tile = Ui.column(activity);
            tile.setGravity(Gravity.CENTER);
            tile.setBackground(Ui.shape(running ? Ui.alpha(color, 0.10f) : Theme.SURFACE,
                    12f, activity));

            // 同一大类共用一种颜色，只做区分，不显示类名
            View dot = new View(activity);
            dot.setBackground(Ui.shape(color, 20f, activity));
            LinearLayout.LayoutParams dotParams = new LinearLayout.LayoutParams(
                    Ui.dp(activity, 8), Ui.dp(activity, 8));
            dotParams.bottomMargin = Ui.dp(activity, 6);
            tile.addView(dot, dotParams);

            TextView name = Ui.text(activity, event.name, 12.5f,
                    running ? color : Theme.INK);
            name.setGravity(Gravity.CENTER);
            name.setSingleLine(true);
            name.setEllipsize(TextUtils.TruncateAt.END);
            tile.addView(name, new LinearLayout.LayoutParams(-1, -2));
            tile.setClickable(true);
            tile.setOnClickListener(view -> start(activity, store, event));
            tile.setOnLongClickListener(view -> {
                EventDialog.show(activity, event);
                return true;
            });

            LinearLayout.LayoutParams tileParams = new LinearLayout.LayoutParams(
                    0, Ui.dp(activity, 64), 1.0f);
            tileParams.setMargins(Ui.dp(activity, 4), 0, Ui.dp(activity, 4), Ui.dp(activity, 8));
            row.addView(tile, tileParams);
        }
        if (row != null) {
            int remainder = events.size() % columns;
            if (remainder != 0) {
                for (int i = 0; i < columns - remainder; i++) {
                    LinearLayout.LayoutParams emptyParams = new LinearLayout.LayoutParams(
                            0, Ui.dp(activity, 64), 1.0f);
                    emptyParams.setMargins(Ui.dp(activity, 4), 0,
                            Ui.dp(activity, 4), Ui.dp(activity, 8));
                    row.addView(new View(activity), emptyParams);
                }
            }
        }
        return grid;
    }

    private static boolean isRunning(ArrayList<Session> sessions, String eventId) {
        for (Session session : sessions) {
            if (eventId.equals(session.eventId)) {
                return true;
            }
        }
        return false;
    }

    private static void start(final MainActivity activity, final Store store, Event event) {
        if (store.sessionFor(event.id) != null) {
            Ui.toast(activity, event.name + " 正在计时");
            return;
        }
        Session session = new Session();
        session.eventId = event.id;
        session.title = event.name;
        session.goalId = event.goalId;
        long now = System.currentTimeMillis();
        session.startedAt = now;
        session.resumedAt = now;
        session.running = true;
        ArrayList<Session> list = store.sessions();
        list.add(session);
        store.saveSessions(list);
        activity.render();
    }

    private static View buildEntryRow(final MainActivity activity, final Entry entry) {
        LinearLayout row = Ui.row(activity);
        row.setPadding(0, Ui.dp(activity, 10), 0, Ui.dp(activity, 10));

        TextView name = Ui.text(activity, entry.title, Theme.BODY, Theme.INK);
        name.setSingleLine(true);
        name.setEllipsize(TextUtils.TruncateAt.END);
        row.addView(name, new LinearLayout.LayoutParams(0, -2, 1.0f));

        row.addView(Ui.text(activity, new SimpleDateFormat("HH:mm", Locale.CHINA)
                .format(new Date(entry.start)), Theme.TINY, Theme.MUTED));
        TextView duration = Ui.text(activity, Ui.duration(entry.duration), 12f, Theme.INK);
        duration.setGravity(Gravity.END);
        LinearLayout.LayoutParams durationParams = new LinearLayout.LayoutParams(
                Ui.dp(activity, 76), -2);
        durationParams.leftMargin = Ui.dp(activity, 10);
        row.addView(duration, durationParams);

        row.setClickable(true);
        row.setOnClickListener(view -> EntryDialog.show(activity, entry));
        return row;
    }
}
