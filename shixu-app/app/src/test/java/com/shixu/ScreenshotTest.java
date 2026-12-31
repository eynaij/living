package com.shixu;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

import com.shixu.data.Event;
import com.shixu.data.Session;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.GraphicsMode;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;

/** 真实绘制截图，仅用于核对记录页样式。 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, qualifiers = "w393dp-h852dp-xxhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class ScreenshotTest {

    private static final int WIDTH = 1179;
    private static final int HEIGHT = 2556;

    @Test
    public void capture() throws Exception {
        ActivityController<MainActivity> controller =
                Robolectric.buildActivity(MainActivity.class).setup();
        MainActivity activity = controller.get();
        activity.store.saveSessions(new ArrayList<>());
        seed(activity);

        File dir = new File("build/screenshots");
        dir.mkdirs();

        activity.selectTab(0);
        capture(activity, new File(dir, "1-record.png"));

        ArrayList<Session> sessions = new ArrayList<>();
        Session running = new Session();
        Event reading = event(activity, "阅读");
        running.eventId = reading.id;
        running.title = reading.name;
        running.goalId = reading.goalId;
        long now = System.currentTimeMillis();
        running.startedAt = now - 12 * 60000L;
        running.resumedAt = now - 12 * 60000L;
        running.running = true;
        sessions.add(running);

        Session paused = new Session();
        Event work = event(activity, "工作");
        paused.eventId = work.id;
        paused.title = work.name;
        paused.goalId = work.goalId;
        paused.startedAt = now - 90 * 60000L;
        paused.accumulated = 32 * 60000L;
        paused.resumedAt = now - 30 * 60000L;
        paused.running = false;
        sessions.add(paused);
        activity.store.saveSessions(sessions);

        activity.selectTab(0);
        capture(activity, new File(dir, "2-running.png"));
    }

    private Event event(MainActivity activity, String name) {
        for (Event event : activity.store.events()) {
            if (name.equals(event.name)) {
                return event;
            }
        }
        return activity.store.events().get(0);
    }

    private void seed(MainActivity activity) {
        LocalDate today = LocalDate.now();
        add(activity, "阅读", "growth", today, 9, 0, 55, "读完第三章");
        add(activity, "工作", "career", today, 10, 30, 105, "");
        add(activity, "运动", "health", today, 18, 0, 45, "");
        add(activity, "家人陪伴", "relationship", today.minusDays(1), 20, 0, 80, "");
    }

    private void add(MainActivity activity, String title, String goalId, LocalDate date,
                     int hour, int minute, int minutes, String note) {
        com.shixu.data.Entry entry = new com.shixu.data.Entry();
        entry.title = title;
        entry.goalId = goalId;
        entry.start = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
                + hour * 3600000L + minute * 60000L;
        entry.duration = minutes * 60000L;
        entry.note = note;
        activity.store.upsertEntry(entry);
    }

    private void capture(MainActivity activity, File file) throws Exception {
        View root = ((ViewGroup) activity.findViewById(android.R.id.content)).getChildAt(0);
        normalizeText(root);
        root.measure(View.MeasureSpec.makeMeasureSpec(WIDTH, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(HEIGHT, View.MeasureSpec.EXACTLY));
        root.layout(0, 0, WIDTH, HEIGHT);
        Bitmap bitmap = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(android.graphics.Color.WHITE);
        renderNode(root, canvas, 0f, 0f);
        try (FileOutputStream stream = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        }
    }

    /** Robolectric 原生绘制不支持单行布局，截图前改成等价的 maxLines=1。 */
    private void normalizeText(View view) {
        if (view instanceof android.widget.TextView) {
            android.widget.TextView text = (android.widget.TextView) view;
            text.setSingleLine(false);
            text.setMaxLines(1);
            text.setEllipsize(null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                normalizeText(group.getChildAt(i));
            }
        }
    }

    private void renderNode(View view, Canvas canvas, float offsetX, float offsetY) {
        if (view.getVisibility() != View.VISIBLE) {
            return;
        }
        float x = offsetX + view.getLeft() - view.getScrollX();
        float y = offsetY + view.getTop() - view.getScrollY();
        if (!(view instanceof ViewGroup)) {
            canvas.save();
            canvas.translate(x, y);
            view.draw(canvas);
            canvas.restore();
            return;
        }
        if (view.getBackground() != null && view.getWidth() > 0 && view.getHeight() > 0) {
            canvas.save();
            canvas.translate(x, y);
            view.getBackground().setBounds(0, 0, view.getWidth(), view.getHeight());
            view.getBackground().draw(canvas);
            canvas.restore();
        }
        ViewGroup group = (ViewGroup) view;
        for (int i = 0; i < group.getChildCount(); i++) {
            renderNode(group.getChildAt(i), canvas, x, y);
        }
    }
}
