package com.shixu.ui;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Entry;
import com.shixu.data.Event;
import com.shixu.data.Goal;
import com.shixu.data.Store;

import java.util.ArrayList;
import java.util.Calendar;

/** 手动补录 / 编辑时间记录的弹窗。 */
public final class EntryDialog {

    private EntryDialog() {
    }

    public static void show(final MainActivity activity, final Entry entry) {
        final Store store = activity.store;
        LinearLayout form = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        form.setPadding(side, Ui.dp(activity, 4), side, 0);

        final ArrayList<Event> events = store.events();
        final ArrayList<String> eventNames = new ArrayList<>();
        for (Event item : events) {
            if (!eventNames.contains(item.name)) {
                eventNames.add(item.name);
            }
        }
        final AutoCompleteTextView title = Ui.autocomplete(activity,
                "事件名称，可从已创建事件中选择");
        title.setAdapter(Ui.dropdown(activity, eventNames));
        if (entry != null) {
            title.setText(entry.title);
        }
        form.addView(title, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 46)));
        title.setOnClickListener(view -> title.showDropDown());
        title.setOnFocusChangeListener((view, hasFocus) -> {
            if (hasFocus) {
                title.showDropDown();
            }
        });

        Ui.add(form, Ui.text(activity, "所属大类（选中已有事件时自动带出）",
                Theme.CAPTION, Theme.MUTED), -1, -2, 0, 14, 0, 6);
        final ArrayList<Goal> goals = store.goals();
        final ArrayList<String> names = new ArrayList<>();
        int selected = 0;
        for (int i = 0; i < goals.size(); i++) {
            names.add(goals.get(i).name);
            if (entry != null && goals.get(i).id.equals(entry.goalId)) {
                selected = i;
            }
        }
        final Spinner spinner = Ui.spinner(activity, names);
        spinner.setSelection(selected);
        form.addView(spinner, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 44)));

        title.setOnItemClickListener((parent, view, position, id) -> {
            String picked = (String) parent.getItemAtPosition(position);
            for (Event item : events) {
                if (!item.name.equals(picked)) {
                    continue;
                }
                for (int i = 0; i < goals.size(); i++) {
                    if (goals.get(i).id.equals(item.goalId)) {
                        spinner.setSelection(i);
                    }
                }
            }
        });

        Ui.add(form, Ui.text(activity, "开始时间", Theme.CAPTION, Theme.MUTED), -1, -2, 0, 14, 0, 6);
        final long[] startAt = {entry == null ? System.currentTimeMillis() - 1800000L : entry.start};
        final TextView timeField = Ui.field(activity, Ui.dateTime(startAt[0]));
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
                    timeField.setText(Ui.dateTime(startAt[0]));
                }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)).show();
        });
        form.addView(timeField, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 44)));

        final EditText minutes = Ui.input(activity, "投入时长（分钟）");
        minutes.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        minutes.setText(String.valueOf(entry == null ? 30L
                : Math.max(1L, Math.round(entry.duration / 60000.0d))));
        Ui.add(form, minutes, -1, 44, 0, 12, 0, 0);

        final EditText note = Ui.textArea(activity, "备注：这段时间完成了什么？");
        if (entry != null) {
            note.setText(entry.note);
        }
        Ui.add(form, note, -1, -2, 0, 12, 0, 4);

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
                title.setError("请填写事情名称");
                return;
            }
            if (goals.isEmpty()) {
                Ui.toast(activity, "请先创建目标");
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
                minutes.setError("请输入有效的投入时长");
                return;
            }
            Entry result = new Entry();
            if (entry != null) {
                result.id = entry.id;
            }
            result.title = text;
            result.goalId = goals.get(spinner.getSelectedItemPosition()).id;
            result.start = startAt[0];
            result.duration = value * 60000L;
            result.note = note.getText().toString().trim();
            store.upsertEntry(result);
            dialog.dismiss();
            activity.render();
            Ui.toast(activity, "时间记录已保存");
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
