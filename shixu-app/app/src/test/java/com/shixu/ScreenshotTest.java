package com.shixu;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

import com.shixu.data.Entry;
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

/** 用真实绘制管线渲染截图，便于核对样式（不属于交付内容）。 */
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
        activity.store.setSession(null);
        seed(activity);

        File dir = new File("build/screenshots");
        dir.mkdirs();

        activity.selectTab(0);
        capture(activity, new File(dir, "1-record.png"));

        Session session = new Session();
        session.title = "深度工作";
        session.goalId = "career";
        long now = System.currentTimeMillis();
        session.startedAt = now - 25 * 60000L;
        session.resumedAt = now - 25 * 60000L;
        session.running = true;
        activity.store.setSession(session);
        activity.selectTab(0);
        capture(activity, new File(dir, "2-running.png"));

        activity.store.setSession(null);
        activity.selectTab(1);
        capture(activity, new File(dir, "3-goals.png"));

        activity.selectTab(2);
        capture(activity, new File(dir, "4-mindmap.png"));

        activity.periodTab = 1;
        activity.selectTab(3);
        capture(activity, new File(dir, "5-review.png"));
        scroll(activity, 1200);
        capture(activity, new File(dir, "6-review-bottom.png"));
    }

    private void scroll(MainActivity activity, int y) {
        android.view.ViewGroup content = activity.findViewById(android.R.id.content);
        android.widget.ScrollView scroll = findScroll(content);
        if (scroll != null) {
            scroll.scrollTo(0, y);
        }
    }

    private android.widget.ScrollView findScroll(android.view.View view) {
        if (view instanceof android.widget.ScrollView) {
            return (android.widget.ScrollView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                android.widget.ScrollView found = findScroll(group.getChildAt(i));
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private void seed(MainActivity activity) {
        LocalDate today = LocalDate.now();
        add(activity, "阅读学习", "growth", today, 9, 0, 55, "读完《原则》第三章");
        add(activity, "项目推进", "career", today, 10, 30, 105, "梳理排期，同步设计稿");
        add(activity, "运动锻炼", "health", today, 18, 0, 45, "");
        add(activity, "家人陪伴", "relationship", today.minusDays(1), 20, 0, 80, "");
        add(activity, "课程精进", "growth", today.minusDays(2), 14, 0, 60, "");
        add(activity, "深度工作", "career", today.minusDays(3), 10, 0, 150, "");
    }

    private void add(MainActivity activity, String title, String goalId, LocalDate date,
                     int hour, int minute, int minutes, String note) {
        Entry entry = new Entry();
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

    /** Robolectric 原生绘制不支持单行布局，截图前改为等价的 maxLines=1。 */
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

    /** 逐层手动合成，避开 Robolectric 在 drawChild 上丢失文字的渲染缺陷。 */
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
