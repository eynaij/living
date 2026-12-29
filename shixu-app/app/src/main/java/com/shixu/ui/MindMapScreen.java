package com.shixu.ui;

import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.shixu.MainActivity;

import java.util.Arrays;

/** 导图页：目标与事情的层级关系。 */
public final class MindMapScreen {

    private MindMapScreen() {
    }

    public static View build(MainActivity activity) {
        LinearLayout page = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        page.setPadding(side, Ui.dp(activity, 18), side, Ui.dp(activity, 10));

        page.addView(Ui.strong(activity, "目标思维导图", Theme.PAGE, Theme.INK));
        Ui.add(page, Ui.text(activity, "从人生目标，看见每一件事情的去向。",
                Theme.META, Theme.MUTED), -1, -2, 0, 5, 0, 0);

        final MindMapView map = new MindMapView(activity, activity.store);

        LinearLayout controls = Ui.row(activity);
        final Spinner spinner = Ui.spinner(activity,
                Arrays.asList("全部时间", "今日", "本周", "本月", "今年"));
        controls.addView(spinner, new LinearLayout.LayoutParams(0, Ui.dp(activity, 42), 1.0f));

        TextView reset = Ui.button(activity, "复位", Theme.ACCENT_SOFT, Theme.ACCENT);
        reset.setOnClickListener(view -> map.reset());
        LinearLayout.LayoutParams resetParams = new LinearLayout.LayoutParams(-2, Ui.dp(activity, 38));
        resetParams.leftMargin = Ui.dp(activity, 10);
        controls.addView(reset, resetParams);
        Ui.add(page, controls, -1, -2, 0, 14, 0, 12);

        page.addView(map, new LinearLayout.LayoutParams(-1, 0, 1.0f));

        TextView hint = Ui.text(activity, "点击目标展开或收起 · 拖动查看 · 双指缩放",
                Theme.TINY, Theme.MUTED);
        hint.setGravity(Gravity.CENTER);
        Ui.add(page, hint, -1, 26, 0, 6, 0, 0);

        spinner.setOnItemSelectedListener(new SimpleItemSelected() {
            @Override
            public void onItemSelected(int position) {
                map.setFilter(position);
            }
        });
        return page;
    }
}
