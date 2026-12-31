package com.shixu;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.View;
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

final class EditDialogs {
    private EditDialogs() { }

    static void entry(MainActivity activity, Store.Entry original) {
        Store store = activity.store;
        Store.Entry editing = original;
        LinearLayout form = Ui.column(activity);
        int pad = Ui.dp(activity, 20);
        form.setPadding(pad, Ui.dp(activity, 4), pad, 0);

        EditText title = Ui.input(activity, "事情名称");
        if (editing != null) title.setText(editing.title);
        form.addView(title, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(activity, 50)));
        Ui.add(form, Ui.text(activity, "所属目标", 12, Ui.MUTED), -1, -2, 0, 14, 0, 6);

        List<Store.Goal> goals = store.goals();
        ArrayList<String> names = new ArrayList<>();
        int selectedGoal = 0;
        for (int i = 0; i < goals.size(); i++) {
            names.add(goals.get(i).name);
            if (editing != null && goals.get(i).id.equals(editing.goalId)) selectedGoal = i;
        }
        Spinner goal = new Spinner(activity);
        ArrayAdapter<String> goalAdapter = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, names);
        goalAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        goal.setAdapter(goalAdapter);
        goal.setSelection(selectedGoal);
        goal.setBackground(Ui.outlined(Color.WHITE, Ui.LINE, 12, activity));
        form.addView(goal, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(activity, 50)));

        long[] start = {editing == null ? System.currentTimeMillis() - 30 * 60000L : editing.startMs};
        TextView startButton = Ui.button(activity, Ui.dateTime(start[0]), Color.parseColor("#F4F6F3"), Ui.INK);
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
                    startButton.setText(Ui.dateTime(start[0]));
                }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
        });
        Ui.add(form, Ui.text(activity, "开始时间", 12, Ui.MUTED), -1, -2, 0, 14, 0, 6);
        form.addView(startButton, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(activity, 48)));

        EditText duration = Ui.input(activity, "投入时长（分钟）");
        duration.setInputType(InputType.TYPE_CLASS_NUMBER);
        duration.setText(String.valueOf(editing == null ? 30 : Math.max(1, Math.round(editing.durationMs / 60000.0))));
        Ui.add(form, duration, -1, 50, 0, 12, 0, 0);
        EditText note = Ui.multiline(activity, "备注：这段时间完成了什么？");
        if (editing != null) note.setText(editing.note);
        Ui.add(form, note, -1, -2, 0, 12, 0, 12);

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
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = title.getText().toString().trim();
            if (name.isEmpty()) {
                title.setError("请填写事情名称");
                return;
            }
            if (goals.isEmpty()) {
                Ui.toast(activity, "请先创建目标");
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
            if (editing != null) value.id = editing.id;
            value.title = name;
            value.goalId = goals.get(goal.getSelectedItemPosition()).id;
            value.startMs = start[0];
            value.durationMs = minutes * 60000L;
            value.note = note.getText().toString().trim();
            store.saveEntry(value);
            dialog.dismiss();
            activity.refresh();
            Ui.toast(activity, "时间记录已保存");
        });
    }

    private static void confirmDeleteEntry(MainActivity activity, Store.Entry entry) {
        new AlertDialog.Builder(activity)
                .setTitle("删除这条记录？")
                .setMessage("“" + entry.title + "”的 " + Ui.duration(entry.durationMs) + " 将被移除。")
                .setNegativeButton("取消", null)
                .setPositiveButton("删除", (dialog, which) -> {
                    activity.store.deleteEntry(entry.id);
                    activity.refresh();
                    Ui.toast(activity, "记录已删除");
                }).show();
    }

    static void goal(MainActivity activity, Store.Goal original) {
        Store store = activity.store;
        Store.Goal editing = original;
        LinearLayout form = Ui.column(activity);
        int pad = Ui.dp(activity, 20);
        form.setPadding(pad, Ui.dp(activity, 4), pad, 0);

        EditText name = Ui.input(activity, "目标名称，例如：健康活力");
        if (editing != null) name.setText(editing.name);
        form.addView(name, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(activity, 50)));
        EditText target = Ui.input(activity, "每周目标小时数，例如：7");
        target.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        if (editing != null) target.setText(String.valueOf(editing.weeklyTargetMinutes / 60.0));
        Ui.add(form, target, -1, 50, 0, 12, 0, 0);
        Ui.add(form, Ui.text(activity, "目标颜色", 12, Ui.MUTED), -1, -2, 0, 16, 0, 8);

        int[] palette = {Color.parseColor("#176B5B"), Color.parseColor("#6C5CE7"),
                Color.parseColor("#2D9CDB"), Color.parseColor("#20B486"),
                Color.parseColor("#F2994A"), Color.parseColor("#E56B6F")};
        int[] selectedColor = {editing == null ? palette[0] : editing.color};
        LinearLayout colors = Ui.row(activity);
        ArrayList<View> swatches = new ArrayList<>();
        for (int color : palette) {
            View swatch = new View(activity);
            swatch.setOnClickListener(v -> {
                selectedColor[0] = color;
                for (int i = 0; i < swatches.size(); i++) {
                    swatches.get(i).setBackground(colorDrawable(activity, palette[i], palette[i] == selectedColor[0]));
                }
            });
            swatch.setBackground(colorDrawable(activity, color, color == selectedColor[0]));
            swatches.add(swatch);
            Ui.add(colors, swatch, 38, 38, 0, 0, 12, 0);
        }
        form.addView(colors);

        EditText activities = Ui.multiline(activity, "预设事情，用逗号分隔\n例如：阅读学习，课程精进，复盘思考");
        if (editing != null) activities.setText(join(editing.activities));
        Ui.add(form, activities, -1, -2, 0, 16, 0, 12);
        ScrollView scroll = new ScrollView(activity);
        scroll.addView(form);

        AlertDialog.Builder builder = new AlertDialog.Builder(activity)
                .setTitle(editing == null ? "新建目标" : "编辑目标")
                .setView(scroll)
                .setNegativeButton("取消", null)
                .setPositiveButton("保存", null);
        if (editing != null) {
            builder.setNeutralButton("删除", (dialog, which) -> {
                if (store.hasEntries(editing.id)) {
                    Ui.toast(activity, "该目标已有时间记录，暂不能删除");
                } else {
                    confirmDeleteGoal(activity, editing);
                }
            });
        }
        AlertDialog dialog = builder.create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String goalName = name.getText().toString().trim();
            if (goalName.isEmpty()) {
                name.setError("请填写目标名称");
                return;
            }
            double hours;
            try {
                hours = Double.parseDouble(target.getText().toString().trim());
            } catch (NumberFormatException e) {
                target.setError("请输入每周目标小时数");
                return;
            }
            if (hours < 0 || hours > 168) {
                target.setError("每周目标应在 0 到 168 小时之间");
                return;
            }
            Store.Goal value = new Store.Goal();
            value.id = editing == null ? "goal-" + System.currentTimeMillis() : editing.id;
            value.name = goalName;
            value.color = selectedColor[0];
            value.weeklyTargetMinutes = Math.round(hours * 60);
            String[] parts = activities.getText().toString().split("[，,、;；\\n]+");
            for (String part : parts) {
                String item = part.trim();
                if (!item.isEmpty() && !value.activities.contains(item)) value.activities.add(item);
            }
            store.saveGoal(value);
            dialog.dismiss();
            activity.refresh();
            Ui.toast(activity, "目标已保存");
        });
    }

    private static GradientDrawable colorDrawable(MainActivity activity, int color, boolean selected) {
        GradientDrawable drawable = Ui.rounded(color, 30, activity);
        if (selected) drawable.setStroke(Ui.dp(activity, 3), Ui.INK);
        return drawable;
    }

    private static String join(List<String> values) {
        StringBuilder result = new StringBuilder();
        for (String value : values) {
            if (result.length() > 0) result.append("，");
            result.append(value);
        }
        return result.toString();
    }

    private static void confirmDeleteGoal(MainActivity activity, Store.Goal goal) {
        new AlertDialog.Builder(activity)
                .setTitle("删除目标？")
                .setMessage("将删除“" + goal.name + "”及其预设事情。")
                .setNegativeButton("取消", null)
                .setPositiveButton("删除", (dialog, which) -> {
                    if (!activity.store.deleteGoal(goal.id)) {
                        Ui.toast(activity, "该目标正在使用，无法删除");
                    }
                    activity.refresh();
                }).show();
    }
}
