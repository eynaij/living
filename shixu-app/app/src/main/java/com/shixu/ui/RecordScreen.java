package com.shixu.ui;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.app.AlertDialog;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/** 首页：大类筛选 + 事件卡片计时 + 最近记录，大类与事件都在这页管理。 */
public final class RecordScreen {

    private RecordScreen() {
    }

    public static View build(final MainActivity activity) {
        final Store store = activity.store;
        final Period today = Periods.of(Periods.DAY, LocalDate.now());
        final ArrayList<Goal> goals = store.activeGoals();
        final ArrayList<Event> allEvents = store.activeEvents();
        final ArrayList<Session> sessions = store.sessions();

        final HashMap<String, Integer> colors = new HashMap<>();
        for (Goal goal : goals) {
            colors.put(goal.id, goal.color);
        }
        final HashMap<String, Long> todayTotals = new HashMap<>();
        for (Entry entry : store.entries(today.from, today.to)) {
            Long previous = todayTotals.get(entry.title);
            todayTotals.put(entry.title, (previous == null ? 0L : previous)
                    + Store.overlap(entry, today.from, today.to));
        }

        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        LinearLayout page = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        page.setPadding(side, Ui.dp(activity, 16), side, Ui.dp(activity, 26));
        scroll.addView(page, new FrameLayout.LayoutParams(-1, -2));

        /* 标题与新建 */
        LinearLayout header = Ui.row(activity);
        header.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout titleBlock = Ui.column(activity);
        titleBlock.addView(Ui.strong(activity, "时序", 27f, Theme.INK));
        Ui.add(titleBlock, Ui.text(activity, "今天 " + Ui.duration(store.total(today.from, today.to)),
                11.5f, Theme.MUTED), -1, -2, 0, 3, 0, 0);
        header.addView(titleBlock, new LinearLayout.LayoutParams(0, -2, 1.0f));

        TextView add = Ui.text(activity, "＋", 26f, Theme.INK);
        add.setGravity(Gravity.CENTER);
        add.setClickable(true);
        add.setPadding(Ui.dp(activity, 8), Ui.dp(activity, 2), Ui.dp(activity, 4), Ui.dp(activity, 2));
        add.setOnClickListener(view -> EventDialog.show(activity, null));
        header.addView(add, new LinearLayout.LayoutParams(-2, Ui.dp(activity, 40)));
        page.addView(header, new LinearLayout.LayoutParams(-1, -2));

        /* 大类筛选 */
        HorizontalScrollView strip = new HorizontalScrollView(activity);
        strip.setHorizontalScrollBarEnabled(false);
        LinearLayout chips = Ui.row(activity);
        chips.setPadding(Ui.dp(activity, 20), 0, Ui.dp(activity, 20), 0);
        final boolean allActive = activity.recordFilter == null;
        TextView allChip = filterChip(activity, "所有", Theme.INK, allActive, false);
        allChip.setCompoundDrawablePadding(Ui.dp(activity, 7));
        allChip.setCompoundDrawablesWithIntrinsicBounds(
                houseDrawable(activity, allActive ? Color.WHITE : Theme.INK), null, null, null);
        allChip.setOnClickListener(view -> {
            activity.recordFilter = null;
            activity.render();
        });
        chips.addView(allChip, chipParams(activity, 0));
        for (final Goal goal : goals) {
            boolean active = goal.id.equals(activity.recordFilter);
            TextView chip = filterChip(activity, goal.name, goal.color, active, true);
            chip.setOnClickListener(view -> {
                activity.recordFilter = active ? null : goal.id;
                activity.render();
            });
            chip.setOnLongClickListener(view -> {
                GoalDialog.show(activity, goal);
                return true;
            });
            chips.addView(chip, chipParams(activity, Ui.dp(activity, 8)));
        }
        TextView newGoal = filterChip(activity, "＋ 大类", Theme.MUTED, false, false);
        newGoal.setOnClickListener(view -> GoalDialog.show(activity, null));
        chips.addView(newGoal, chipParams(activity, Ui.dp(activity, 8)));
        strip.addView(chips);
        // 左右各 -20dp，让胶囊可以滑到屏幕边缘；这里传 dp 值，Ui.add 内部会换算
        Ui.add(page, strip, -1, -2, -20, 14, -20, 0);

        /* 事件卡片 */
        ArrayList<Event> shown = new ArrayList<>();
        for (Event event : allEvents) {
            if (activity.recordFilter == null || activity.recordFilter.equals(event.goalId)) {
                shown.add(event);
            }
        }

        final HashMap<String, TextView> clocks = new HashMap<>();
        LinearLayout grid = Ui.column(activity);
        for (int i = 0; i < shown.size(); i += 2) {
            LinearLayout row = Ui.row(activity);
            row.setGravity(Gravity.TOP);
            Event left = shown.get(i);
            row.addView(eventCard(activity, store, left, colors.get(left.goalId),
                    sessions, todayTotals, clocks), cardCell(activity, true));
            if (i + 1 < shown.size()) {
                Event right = shown.get(i + 1);
                row.addView(eventCard(activity, store, right, colors.get(right.goalId),
                        sessions, todayTotals, clocks), cardCell(activity, false));
            } else {
                row.addView(new View(activity), cardCell(activity, false));
            }
            Ui.add(grid, row, -1, -2, 0, 0, 0, 8);
        }
        Ui.add(page, grid, -1, -2, 0, 14, 0, 0);

        if (shown.isEmpty()) {
            Ui.add(page, Ui.text(activity, allEvents.isEmpty()
                            ? "还没有事件，点右上角「＋」新建一个，再选个所属大类。"
                            : "这个大类还没有事件，点右上角「＋」添加。",
                    Theme.META, Theme.MUTED), -1, -2, 0, 4, 0, 0);
        }

        /* 最近记录 */
        ArrayList<Entry> entries = store.entries();
        int limit = Math.min(8, entries.size());
        if (limit > 0) {
            sectionHeader(activity, page, "最近记录", 26);
            for (int i = 0; i < limit; i++) {
                if (i > 0) {
                    page.addView(Ui.divider(activity), new LinearLayout.LayoutParams(-1, Ui.dp(activity, 1f)));
                }
                page.addView(buildEntryRow(activity, entries.get(i)));
            }
        }

        ArrayList<Event> archivedEvents = new ArrayList<>();
        for (Event event : store.events()) {
            if (event.archived) {
                archivedEvents.add(event);
            }
        }
        ArrayList<Goal> archivedGoals = new ArrayList<>();
        for (Goal goal : store.goals()) {
            if (goal.archived) {
                archivedGoals.add(goal);
            }
        }
        if (!archivedEvents.isEmpty() || !archivedGoals.isEmpty()) {
            TextView archived = Ui.text(activity, "已归档 " + archivedGoals.size() + " 个大类 · "
                    + archivedEvents.size() + " 个事件", Theme.TINY, Theme.MUTED);
            archived.setPadding(0, Ui.dp(activity, 18), 0, 0);
            archived.setOnClickListener(view -> showArchive(activity, archivedGoals, archivedEvents));
            page.addView(archived);
        }

        activity.onTick = () -> {
            long now = System.currentTimeMillis();
            for (Session session : store.sessions()) {
                TextView clock = clocks.get(session.eventId);
                if (clock != null) {
                    clock.setText(Ui.clock(session.elapsed(now)));
                }
            }
        };
        return scroll;
    }

    private static LinearLayout.LayoutParams chipParams(MainActivity activity, int leftMargin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, Ui.dp(activity, 34));
        params.leftMargin = leftMargin;
        return params;
    }

    private static TextView filterChip(MainActivity activity, String label, int color,
                                       boolean active, boolean withDot) {
        TextView chip = active
                ? Ui.strong(activity, label, 13f, Color.WHITE)
                : Ui.text(activity, label, 13f, Theme.INK);
        chip.setGravity(Gravity.CENTER);
        chip.setSingleLine(true);
        chip.setEllipsize(TextUtils.TruncateAt.END);
        chip.setPadding(Ui.dp(activity, 14), 0, Ui.dp(activity, 14), 0);
        if (active) {
            chip.setBackground(Ui.shape(Theme.INK, 17f, activity));
        } else {
            chip.setBackground(Ui.outlined(Theme.SURFACE, 0xFFE3E8E3, 17f, activity));
        }
        if (withDot) {
            chip.setCompoundDrawablePadding(Ui.dp(activity, 6));
            chip.setCompoundDrawablesWithIntrinsicBounds(dotDrawable(activity, color), null, null, null);
        }
        chip.setClickable(true);
        return chip;
    }

    /** 小房子图标：直接按绘制尺寸画路径，避免位图缩放出问题。 */
    private static android.graphics.drawable.Drawable houseDrawable(final MainActivity activity,
                                                                   final int color) {
        final int size = Ui.dp(activity, 14);
        return new android.graphics.drawable.Drawable() {
            private final android.graphics.Paint paint =
                    new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
            private final android.graphics.Path path = new android.graphics.Path();

            @Override
            public int getIntrinsicWidth() {
                return size;
            }

            @Override
            public int getIntrinsicHeight() {
                return size;
            }

            @Override
            public void draw(android.graphics.Canvas canvas) {
                android.graphics.Rect bounds = getBounds();
                float left = bounds.left;
                float top = bounds.top;
                float width = bounds.width();
                float height = bounds.height();
                paint.setColor(color);
                paint.setStyle(android.graphics.Paint.Style.FILL);
                path.reset();
                path.moveTo(left + width * 0.5f, top);
                path.lineTo(left + width, top + height * 0.46f);
                path.lineTo(left + width * 0.84f, top + height * 0.46f);
                path.lineTo(left + width * 0.84f, top + height);
                path.lineTo(left + width * 0.16f, top + height);
                path.lineTo(left + width * 0.16f, top + height * 0.46f);
                path.lineTo(left, top + height * 0.46f);
                path.close();
                canvas.drawPath(path, paint);
            }

            @Override
            public void setAlpha(int alpha) {
                paint.setAlpha(alpha);
            }

            @Override
            public void setColorFilter(android.graphics.ColorFilter filter) {
                paint.setColorFilter(filter);
            }

            @Override
            public int getOpacity() {
                return android.graphics.PixelFormat.TRANSLUCENT;
            }
        };
    }

    private static android.graphics.drawable.Drawable dotDrawable(MainActivity activity, int color) {
        android.graphics.drawable.GradientDrawable dot = new android.graphics.drawable.GradientDrawable();
        dot.setShape(android.graphics.drawable.GradientDrawable.OVAL);
        dot.setColor(color);
        int size = Ui.dp(activity, 8);
        dot.setSize(size, size);
        return dot;
    }

    private static LinearLayout.LayoutParams cardCell(MainActivity activity, boolean first) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -2, 1.0f);
        if (first) {
            params.rightMargin = Ui.dp(activity, 5);
        } else {
            params.leftMargin = Ui.dp(activity, 5);
        }
        return params;
    }

    private static View eventCard(final MainActivity activity, final Store store, final Event event,
                                  Integer storedColor, ArrayList<Session> sessions,
                                  HashMap<String, Long> todayTotals,
                                  HashMap<String, TextView> clocks) {
        final int color = storedColor == null ? Theme.ACCENT : storedColor;
        Session session = null;
        for (Session item : sessions) {
            if (event.id.equals(item.eventId)) {
                session = item;
                break;
            }
        }
        final boolean running = session != null;

        LinearLayout card = Ui.card(activity);
        int pad = Ui.dp(activity, 13);
        card.setPadding(pad, pad, pad, Ui.dp(activity, 12));
        card.setMinimumHeight(Ui.dp(activity, 96));

        LinearLayout top = Ui.row(activity);
        top.setGravity(Gravity.CENTER_VERTICAL);

        // 大类颜色直接体现在事件名上
        TextView name = Ui.strong(activity, event.name, 16f, color);
        name.setSingleLine(true);
        name.setEllipsize(TextUtils.TruncateAt.END);
        top.addView(name, new LinearLayout.LayoutParams(0, -2, 1.0f));

        TextView action = Ui.strong(activity, running ? "■" : "＋", running ? 11f : 17f,
                running ? 0xFFE56B6F : Theme.MUTED);
        action.setGravity(Gravity.CENTER);
        action.setBackground(Ui.shape(running ? Ui.alpha(0xFFE56B6F, 0.12f) : Theme.FIELD,
                15f, activity));
        LinearLayout.LayoutParams actionParams =
                new LinearLayout.LayoutParams(Ui.dp(activity, 30), Ui.dp(activity, 30));
        actionParams.leftMargin = Ui.dp(activity, 8);
        top.addView(action, actionParams);
        card.addView(top, new LinearLayout.LayoutParams(-1, -2));

        Long todayMillis = todayTotals.get(event.name);
        TextView status;
        if (running) {
            status = Ui.text(activity, Ui.clock(session.elapsed(System.currentTimeMillis())),
                    12f, color);
            clocks.put(event.id, status);
        } else {
            status = Ui.text(activity, todayMillis == null || todayMillis == 0
                    ? "今天 –" : "今天 " + Ui.duration(todayMillis), 11f, Theme.MUTED);
        }
        Ui.add(card, status, -1, -2, 0, 10, 0, 0);

        View.OnClickListener toggle = view -> {
            if (store.sessionFor(event.id) != null) {
                stopSession(activity, store, event);
            } else {
                start(activity, store, event);
            }
        };
        card.setOnClickListener(toggle);
        action.setOnClickListener(toggle);
        card.setOnLongClickListener(view -> {
            EventDialog.show(activity, event);
            return true;
        });
        return card;
    }

    private static void showArchive(final MainActivity activity, final List<Goal> goals,
                                    final List<Event> events) {
        final ArrayList<Object> items = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();
        for (Goal goal : goals) {
            items.add(goal);
            labels.add("大类 · " + goal.name);
        }
        for (Event event : events) {
            items.add(event);
            labels.add("事件 · " + event.name);
        }
        new AlertDialog.Builder(activity)
                .setTitle("已归档，点一下恢复")
                .setItems(labels.toArray(new String[0]), (dialog, which) -> {
                    Object item = items.get(which);
                    if (item instanceof Goal) {
                        Goal goal = (Goal) item;
                        goal.archived = false;
                        activity.store.saveGoal(goal);
                    } else if (item instanceof Event) {
                        Event event = (Event) item;
                        event.archived = false;
                        activity.store.saveEvent(event);
                    }
                    activity.render();
                    Ui.toast(activity, "已恢复");
                })
                .setNegativeButton("关闭", null)
                .show();
    }

    private static void sectionHeader(final MainActivity activity, LinearLayout page,
                                      String title, float topMargin) {
        LinearLayout header = Ui.row(activity);
        header.addView(Ui.strong(activity, title, Theme.SECTION, Theme.INK),
                new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView action = Ui.text(activity, "补录", Theme.META, Theme.ACCENT);
        action.setPadding(Ui.dp(activity, 10), Ui.dp(activity, 4), 0, Ui.dp(activity, 4));
        action.setOnClickListener(view -> EntryDialog.show(activity, null));
        header.addView(action);
        Ui.add(page, header, -1, -2, 0, topMargin, 0, 6);
    }

    private static void stopSession(final MainActivity activity, final Store store, Event event) {
        Session target = store.sessionFor(event.id);
        if (target == null) {
            return;
        }
        long elapsed = target.elapsed(System.currentTimeMillis());
        ArrayList<Session> list = store.sessions();
        for (int i = list.size() - 1; i >= 0; i--) {
            if (event.id.equals(list.get(i).eventId)) {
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

    private static void start(final MainActivity activity, final Store store, Event event) {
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
