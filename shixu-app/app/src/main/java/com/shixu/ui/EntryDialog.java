package com.shixu.ui;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Entry;
import com.shixu.data.Event;
import com.shixu.data.Goal;
import com.shixu.data.Store;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

/** 手动补录 / 编辑时间记录的弹窗：只选事件，不显示所属大类。 */
public final class EntryDialog {

    private EntryDialog() {
    }

    public static void show(final MainActivity activity, final Entry entry) {
        final Store store = activity.store;
        LinearLayout form = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        form.setPadding(side, Ui.dp(activity, 4), side, 0);

        final ArrayList<Event> events = store.events();
        final HashMap<String, Integer> colors = new HashMap<>();
        for (Goal goal : store.goals()) {
            colors.put(goal.id, goal.color);
        }

        final AutoCompleteTextView title = Ui.autocomplete(activity, "选择事件");
        title.setAdapter(Ui.eventDropdown(activity, events, colors));
        title.setTextColor(Theme.INK);
        if (entry != null) {
            title.setText(entry.title);
            Integer color = colors.get(entry.goalId);
            if (color != null) {
                title.setTextColor(color);
            }
        }
        form.addView(title, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 46)));
        title.setOnClickListener(view -> title.showDropDown());
        title.setOnFocusChangeListener((view, hasFocus) -> {
            if (hasFocus) {
                title.showDropDown();
            }
        });
        title.setOnItemClickListener((parent, view, position, id) -> {
            Event item = (Event) parent.getItemAtPosition(position);
            if (item != null) {
                Integer color = colors.get(item.goalId);
                title.setTextColor(color == null ? Theme.INK : color);
            }
        });

        Ui.add(form, Ui.text(activity, "开始时间", Theme.CAPTION, Theme.MUTED), -1, -2, 0, 16, 0, 6);
        final long[] startAt = {entry == null ? System.currentTimeMillis() - 1800000L : entry.start};
        final TextView timeField = Ui.field(activity, Ui.dateTimeCn(startAt[0]));
        timeField.setGravity(android.view.Gravity.CENTER_VERTICAL);
        timeField.setOnClickListener(view -> {
            final Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(startAt[0]);
            new DatePickerDialog(activity, (datePicker, year, month, day) -> {
                final Calendar picked = Calendar.getInstance();
                picked.setTimeInMillis(startAt[0]);
                picked.set(year, month, day);
                new TimePickerDialog(activity, (timePicker, hour, minute) -> {
                    picked.set(Calendar.HOUR_OF_DAY, hour);
                    picked.set(Calendar.MINUTE, minute);
                    picked.set(Calendar.SECOND, 0);
                    picked.set(Calendar.MILLISECOND, 0);
                    startAt[0] = picked.getTimeInMillis();
                    timeField.setText(Ui.dateTimeCn(startAt[0]));
                }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)).show();
        });
        form.addView(timeField, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 44)));

        Ui.add(form, Ui.text(activity, "持续时长", Theme.CAPTION, Theme.MUTED), -1, -2, 0, 16, 0, 6);
        LinearLayout durationRow = Ui.row(activity);
        final EditText minutes = Ui.input(activity, "30");
        minutes.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        minutes.setText(String.valueOf(entry == null ? 30L
                : Math.max(1L, Math.round(entry.duration / 60000.0d))));
        durationRow.addView(minutes, new LinearLayout.LayoutParams(0, Ui.dp(activity, 44), 1.0f));
        TextView unit = Ui.text(activity, "分钟", Theme.BODY, Theme.MUTED);
        LinearLayout.LayoutParams unitParams = new LinearLayout.LayoutParams(-2, -2);
        unitParams.leftMargin = Ui.dp(activity, 8);
        durationRow.addView(unit, unitParams);
        form.addView(durationRow, new LinearLayout.LayoutParams(-1, -2));

        // 常见时长，点一下直接填入
        LinearLayout presets = Ui.row(activity);
        final int[] presetMinutes = {30, 60, 120, 180};
        final String[] presetLabels = {"30分钟", "1小时", "2小时", "3小时"};
        for (int i = 0; i < presetLabels.length; i++) {
            final int value = presetMinutes[i];
            TextView chip = Ui.pill(activity, presetLabels[i]);
            chip.setOnClickListener(view -> {
                minutes.setText(String.valueOf(value));
                minutes.setSelection(minutes.getText().length());
            });
            LinearLayout.LayoutParams chipParams = new LinearLayout.LayoutParams(-2, -2);
            chipParams.rightMargin = Ui.dp(activity, 8);
            presets.addView(chip, chipParams);
        }
        Ui.add(form, presets, -1, -2, 0, 10, 0, 0);

        final EditText note = Ui.textArea(activity, "备注：这段时间完成了什么？");
        if (entry != null) {
            note.setText(entry.note);
        }
        Ui.add(form, note, -1, -2, 0, 14, 0, 4);

        ScrollView scroll = new ScrollView(activity);
        scroll.addView(form);

        AlertDialog.Builder builder = new AlertDialog.Builder(activity)
                .setTitle(entry == null ? "补录一段时间" : "编辑时间记录")
                .setView(scroll)
                .setNegativeButton("取消", null)
                .setPositiveButton("保存", null);
        if (entry != null) {
            builder.setNeutralButton("删除", (dialog, which) -> confirmDelete(activity, entry));
        }
        final AlertDialog dialog = builder.create();
        dialog.show();
        dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener(view -> {
            String text = title.getText().toString().trim();
            if (text.isEmpty()) {
                title.setError("请选择事件");
                return;
            }
            Event matched = null;
            for (Event item : events) {
                if (item.name.equals(text)) {
                    matched = item;
                    break;
                }
            }
            String goalId = matched == null ? null : matched.goalId;
            if (goalId == null && entry != null && entry.title.equals(text)) {
                goalId = entry.goalId;
            }
            if (goalId == null) {
                title.setError("请从列表中选择已有事件");
                return;
            }
            long value;
            try {
                value = Long.parseLong(minutes.getText().toString().trim());
            } catch (NumberFormatException e) {
                minutes.setError("请输入有效分钟数");
                return;
            }
            if (value <= 0 || value > 144000) {
                minutes.setError("请输入有效的持续时长");
                return;
            }
            Entry result = new Entry();
            if (entry != null) {
                result.id = entry.id;
            }
            result.title = text;
            result.goalId = goalId;
            result.start = startAt[0];
            result.duration = value * 60000L;
            result.note = note.getText().toString().trim();
            store.upsertEntry(result);
            dialog.dismiss();
            activity.render();
            Ui.toast(activity, "已补录 " + text + " " + Ui.duration(result.duration));
        });
    }

    private static void confirmDelete(final MainActivity activity, final Entry entry) {
        new AlertDialog.Builder(activity)
                .setTitle("删除这条记录？")
                .setMessage("“" + entry.title + "”的 " + Ui.duration(entry.duration) + " 将被移除。")
                .setNegativeButton("取消", null)
                .setPositiveButton("删除", (dialog, which) -> {
                    activity.store.deleteEntry(entry.id);
                    activity.render();
                    Ui.toast(activity, "记录已删除");
                })
                .show();
    }
}
