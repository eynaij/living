package com.shixiang.app;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.graphics.Color;
import android.text.InputType;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

final class TimeEditDialogs {
    private TimeEditDialogs() { }

    static void entry(MainActivity activity, Store.Entry original) {
        Store store = activity.store;
        final Store.Entry editing = original;
        LinearLayout form = TimeUi.column(activity);
        int pad = TimeUi.dp(activity, 20);
        form.setPadding(pad, TimeUi.dp(activity, 4), pad, 0);

        final EditText title = TimeUi.input(activity, "事情名称");
        if (editing != null) {
            title.setText(editing.title);
        }
        form.addView(title, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                TimeUi.dp(activity, 50)));
        TimeUi.add(form, TimeUi.text(activity, "所属目标", 12, TimeUi.MUTED), -1, -2, 0, 14, 0, 6);

        final List<Goal> goals = store.goals();
        ArrayList<String> names = new ArrayList<>();
        int selectedGoal = 0;
        for (int i = 0; i < goals.size(); i++) {
            names.add(goals.get(i).title);
            if (editing != null && goals.get(i).id.equals(editing.goalId)) {
                selectedGoal = i;
            }
        }
        final Spinner goal = new Spinner(activity);
        ArrayAdapter<String> goalAdapter = new ArrayAdapter<>(activity,
                android.R.layout.simple_spinner_item, names);
        goalAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        goal.setAdapter(goalAdapter);
        goal.setSelection(selectedGoal);
        goal.setBackground(TimeUi.outlined(Color.WHITE, TimeUi.LINE, 12, activity));
        form.addView(goal, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                TimeUi.dp(activity, 50)));

        final long[] start = {editing == null ? System.currentTimeMillis() - 30 * 60000L : editing.startMs};
        final TextView startButton = TimeUi.button(activity, TimeUi.dateTime(start[0]),
                0xFFF7F8FC, TimeUi.INK);
        startButton.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(start[0]);
            new DatePickerDialog(activity, (view, year, month, day) -> {
                Calendar picked = Calendar.getInstance();
                picked.setTimeInMillis(start[0]);
                picked.set(year, month, day);
                new TimePickerDialog(activity, (timeView, hour, minute) -> {
                    picked.set(Calendar.HOUR_OF_DAY, hour);
                    picked.set(Calendar.MINUTE, minute);
                    picked.set(Calendar.SECOND, 0);
                    picked.set(Calendar.MILLISECOND, 0);
                    start[0] = picked.getTimeInMillis();
                    startButton.setText(TimeUi.dateTime(start[0]));
                }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)).show();
        });
        TimeUi.add(form, TimeUi.text(activity, "开始时间", 12, TimeUi.MUTED), -1, -2, 0, 14, 0, 6);
        form.addView(startButton, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                TimeUi.dp(activity, 48)));

        final EditText duration = TimeUi.input(activity, "投入时长（分钟）");
        duration.setInputType(InputType.TYPE_CLASS_NUMBER);
        duration.setText(String.valueOf(editing == null ? 30 : Math.max(1, Math.round(editing.durationMs / 60000.0))));
        TimeUi.add(form, duration, -1, 50, 0, 12, 0, 0);
        final EditText note = TimeUi.multiline(activity, "备注：这段时间完成了什么？");
        if (editing != null) {
            note.setText(editing.note);
        }
        TimeUi.add(form, note, -1, -2, 0, 12, 0, 12);

        ScrollView scroll = new ScrollView(activity);
        scroll.addView(form);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity)
                .setTitle(editing == null ? "补录一段时间" : "编辑时间记录")
                .setView(scroll)
                .setNegativeButton("取消", null)
                .setPositiveButton("保存", null);
        if (editing != null) {
            builder.setNeutralButton("删除", (dialog, which) -> confirmDeleteEntry(activity, editing));
        }
        AlertDialog dialog = builder.create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(TimeUi.MUTED);
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(TimeUi.PRIMARY);
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = title.getText().toString().trim();
            if (name.isEmpty()) {
                title.setError("请填写事情名称");
                return;
            }
            if (goals.isEmpty()) {
                TimeUi.toast(activity, "请先创建目标");
                return;
            }
            long minutes;
            try {
                minutes = Long.parseLong(duration.getText().toString().trim());
            } catch (NumberFormatException e) {
                duration.setError("请输入有效分钟数");
                return;
            }
            if (minutes <= 0 || minutes > 144000) {
                duration.setError("请输入有效的投入时长");
                return;
            }
            Store.Entry value = new Store.Entry();
            if (editing != null) {
                value.id = editing.id;
            }
            value.title = name;
            value.goalId = goals.get(goal.getSelectedItemPosition()).id;
            value.startMs = start[0];
            value.durationMs = minutes * 60000L;
            value.note = note.getText().toString().trim();
            store.saveEntry(value);
            dialog.dismiss();
            activity.refreshAll();
            TimeUi.toast(activity, "时间记录已保存");
        });
    }

    private static void confirmDeleteEntry(MainActivity activity, Store.Entry entry) {
        new AlertDialog.Builder(activity)
                .setTitle("删除这条记录？")
                .setMessage("“" + entry.title + "”的 " + TimeUi.duration(entry.durationMs) + " 将被移除。")
                .setNegativeButton("取消", null)
                .setPositiveButton("删除", (dialog, which) -> {
                    activity.store.deleteEntry(entry.id);
                    activity.refreshAll();
                    TimeUi.toast(activity, "记录已删除");
                }).show();
    }
}
