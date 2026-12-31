package com.shixu.ui;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Event;
import com.shixu.data.Goal;
import com.shixu.data.Store;

import java.util.ArrayList;

/** 新建 / 编辑事件的弹窗；大类只在这里设置。 */
public final class EventDialog {

    private EventDialog() {
    }

    public static void show(final MainActivity activity, final Event event) {
        final Store store = activity.store;
        LinearLayout form = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        form.setPadding(side, Ui.dp(activity, 4), side, 0);

        final EditText name = Ui.input(activity, "事件名称，例如：阅读");
        if (event != null) {
            name.setText(event.name);
        }
        form.addView(name, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 46)));

        Ui.add(form, Ui.text(activity, "大类（仅用于统计，不在记录页显示）",
                Theme.CAPTION, Theme.MUTED), -1, -2, 0, 16, 0, 6);

        final ArrayList<Goal> goals = store.goals();
        final ArrayList<String> names = new ArrayList<>();
        int selected = 0;
        for (int i = 0; i < goals.size(); i++) {
            names.add(goals.get(i).name);
            if (event != null && goals.get(i).id.equals(event.goalId)) {
                selected = i;
            }
        }
        final Spinner spinner = Ui.spinner(activity, names);
        spinner.setSelection(selected);
        form.addView(spinner, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 44)));

        Ui.add(form, Ui.text(activity, "重要 / 紧急（决定四象限位置）", Theme.CAPTION, Theme.MUTED),
                -1, -2, 0, 16, 0, 6);
        final boolean[] flags = {event == null || event.important, event != null && event.urgent};
        final TextView importantChip = Ui.pill(activity, "重要");
        final TextView urgentChip = Ui.pill(activity, "紧急");
        applyToggle(activity, importantChip, flags[0]);
        applyToggle(activity, urgentChip, flags[1]);
        importantChip.setOnClickListener(view -> {
            flags[0] = !flags[0];
            applyToggle(activity, importantChip, flags[0]);
        });
        urgentChip.setOnClickListener(view -> {
            flags[1] = !flags[1];
            applyToggle(activity, urgentChip, flags[1]);
        });
        LinearLayout toggles = Ui.row(activity);
        LinearLayout.LayoutParams chipParams = new LinearLayout.LayoutParams(-2, -2);
        chipParams.rightMargin = Ui.dp(activity, 8);
        toggles.addView(importantChip, chipParams);
        toggles.addView(urgentChip, new LinearLayout.LayoutParams(-2, -2));
        form.addView(toggles, new LinearLayout.LayoutParams(-1, -2));
        Ui.add(form, Ui.text(activity, "都不选即「不重要不紧急」", Theme.TINY, Theme.MUTED),
                -1, -2, 0, 8, 0, 0);

        final AlertDialog[] holder = new AlertDialog[1];
        if (event != null) {
            TextView archive = Ui.text(activity, event.archived ? "取消归档" : "归档该事件",
                    Theme.CAPTION, Theme.ACCENT);
            archive.setPadding(0, Ui.dp(activity, 16), 0, Ui.dp(activity, 2));
            archive.setOnClickListener(view -> {
                event.archived = !event.archived;
                store.saveEvent(event);
                if (holder[0] != null) {
                    holder[0].dismiss();
                }
                activity.render();
                Ui.toast(activity, event.archived ? "事件已归档" : "已取消归档");
            });
            form.addView(archive);
        }

        ScrollView scroll = new ScrollView(activity);
        scroll.addView(form);

        AlertDialog.Builder builder = new AlertDialog.Builder(activity)
                .setTitle(event == null ? "新建事件" : "编辑事件")
                .setView(scroll)
                .setNegativeButton("取消", null)
                .setPositiveButton("保存", null);
        if (event != null) {
            builder.setNeutralButton("删除", null);
        }
        final AlertDialog dialog = builder.create();
        holder[0] = dialog;
        dialog.show();

        if (event != null) {
            dialog.getButton(DialogInterface.BUTTON_NEUTRAL).setOnClickListener(view -> {
                dialog.dismiss();
                confirmDelete(activity, event);
            });
        }

        dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener(view -> {
            String title = name.getText().toString().trim();
            if (title.isEmpty()) {
                name.setError("请填写事件名称");
                return;
            }
            if (goals.isEmpty()) {
                Ui.toast(activity, "请先点首页上方的「＋ 大类」新建一个大类");
                return;
            }
            Event result = new Event();
            result.id = event == null ? "event-" + System.currentTimeMillis() : event.id;
            result.name = title;
            result.goalId = goals.get(spinner.getSelectedItemPosition()).id;
            result.important = flags[0];
            result.urgent = flags[1];
            store.saveEvent(result);
            dialog.dismiss();
            activity.render();
            Ui.toast(activity, "事件已保存");
        });
    }

    private static void applyToggle(MainActivity activity, TextView chip, boolean on) {
        chip.setTextColor(on ? Theme.ACCENT : Theme.MUTED);
        chip.setBackground(Ui.shape(on ? Theme.ACCENT_SOFT : Theme.FIELD, 20f, activity));
    }

    private static void confirmDelete(final MainActivity activity, final Event event) {
        new AlertDialog.Builder(activity)
                .setTitle("删除这个事件？")
                .setMessage("“" + event.name + "”会从记录页移除，已记录的时间与统计数据保留。")
                .setNegativeButton("取消", null)
                .setPositiveButton("删除", (dialog, which) -> {
                    activity.store.deleteEvent(event.id);
                    activity.render();
                    Ui.toast(activity, "事件已删除");
                })
                .show();
    }
}
