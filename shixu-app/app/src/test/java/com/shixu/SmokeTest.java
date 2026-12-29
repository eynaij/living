package com.shixu;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.robolectric.Shadows.shadowOf;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

import com.shixu.data.Entry;
import com.shixu.data.Goal;
import com.shixu.data.Session;
import com.shixu.ui.EntryDialog;
import com.shixu.ui.GoalDialog;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;

import java.util.ArrayList;

/** 冒烟测试：四个页面能真实构建、测量并绘制，数据读写正常。 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class SmokeTest {

    private MainActivity launch() {
        ActivityController<MainActivity> controller =
                Robolectric.buildActivity(MainActivity.class).setup();
        return controller.get();
    }

    private void draw(MainActivity activity) {
        ViewGroup content = activity.findViewById(android.R.id.content);
        View root = content.getChildAt(0);
        int width = View.MeasureSpec.makeMeasureSpec(1080, View.MeasureSpec.EXACTLY);
        int height = View.MeasureSpec.makeMeasureSpec(1920, View.MeasureSpec.EXACTLY);
        root.measure(width, height);
        root.layout(0, 0, 1080, 1920);
        Bitmap bitmap = Bitmap.createBitmap(1080, 1920, Bitmap.Config.ARGB_8888);
        root.draw(new Canvas(bitmap));
    }

    @Test
    public void everyTabRenders() {
        MainActivity activity = launch();
        for (int i = 0; i < 4; i++) {
            activity.selectTab(i);
            draw(activity);
        }

        Session session = new Session();
        session.title = "阅读";
        session.goalId = "growth";
        long now = System.currentTimeMillis();
        session.startedAt = now;
        session.resumedAt = now;
        session.running = true;
        activity.store.setSession(session);

        activity.selectTab(0);
        draw(activity);
        assertNotNull(activity.timerText);

        activity.store.setSession(null);
        activity.selectTab(0);
        draw(activity);
    }

    @Test
    public void dialogsBuild() {
        MainActivity activity = launch();
        EntryDialog.show(activity, null);
        GoalDialog.show(activity, null);
        shadowOf(android.os.Looper.getMainLooper()).idle();

        Goal goal = activity.store.goals().get(0);
        Entry entry = new Entry();
        entry.id = "test-1";
        entry.title = "测试记录";
        entry.goalId = goal.id;
        entry.start = System.currentTimeMillis();
        entry.duration = 25 * 60000L;
        activity.store.upsertEntry(entry);

        EntryDialog.show(activity, entry);
        GoalDialog.show(activity, goal);
        shadowOf(android.os.Looper.getMainLooper()).idle();
    }

    @Test
    public void dataRoundTrip() {
        MainActivity activity = launch();
        Goal goal = activity.store.goals().get(0);
        assertNotNull(goal);

        Entry entry = new Entry();
        entry.title = "写作";
        entry.goalId = goal.id;
        entry.start = System.currentTimeMillis() - 3600000L;
        entry.duration = 3600000L;
        entry.note = "完成一节";
        activity.store.upsertEntry(entry);

        assertFalse(activity.store.entries().isEmpty());
        assertTrue(activity.store.hasEntries(goal.id));
        assertFalse(activity.store.deleteGoal(goal.id));
        assertEqualsLong(3600000L, activity.store.totalFor(goal.id, 0L, Long.MAX_VALUE));

        ArrayList<String> names = new ArrayList<>();
        for (Goal item : activity.store.goals()) {
            names.add(item.name);
        }
        assertTrue(names.contains(goal.name));

        String id = activity.store.entries().get(0).id;
        activity.store.deleteEntry(id);
        assertTrue(activity.store.entries().isEmpty());

        activity.store.setReview("D2026-01-01", "复盘内容");
        assertTrue("复盘内容".equals(activity.store.review("D2026-01-01")));
    }

    private static void assertEqualsLong(long expected, long actual) {
        assertTrue("expected " + expected + " but was " + actual, expected == actual);
    }
}
