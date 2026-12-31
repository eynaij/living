package com.shixu.ui;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.shixu.MainActivity;
import com.shixu.data.Goal;
import com.shixu.data.Store;

import java.util.ArrayList;

/** 新建 / 编辑目标的弹窗。 */
public final class GoalDialog {

    private GoalDialog() {
    }

    public static void show(final MainActivity activity, final Goal goal) {
        final Store store = activity.store;
        LinearLayout form = Ui.column(activity);
        int side = Ui.dp(activity, 20);
        form.setPadding(side, Ui.dp(activity, 4), side, 0);

        final EditText name = Ui.input(activity, "目标名称，例如：健康活力");
        if (goal != null) {
            name.setText(goal.name);
        }
        form.addView(name, new LinearLayout.LayoutParams(-1, Ui.dp(activity, 46)));

        final EditText target = Ui.input(activity, "每周目标小时数，例如：7");
        target.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        if (goal != null) {
            target.setText(String.valueOf(goal.weeklyTarget / 60.0d));
        }
        Ui.add(form, target, -1, 46, 0, 10, 0, 0);

        Ui.add(form, Ui.text(activity, "目标颜色", Theme.CAPTION, Theme.MUTED),
                -1, -2, 0, 16, 0, 8);

        final int[] selected = {goal == null ? Theme.GOAL_COLORS[0] : goal.color};
        final LinearLayout palette = Ui.row(activity);
        final ArrayList<View> swatches = new ArrayList<>();
        for (final int color : Theme.GOAL_COLORS) {
            final View swatch = new View(activity);
            swatch.setBackground(swatchDrawable(activity, color, color == selected[0]));
            swatch.setOnClickListener(view -> {
                selected[0] = color;
                for (int i = 0; i < swatches.size(); i++) {
                    View item = swatches.get(i);
                    item.setBackground(swatchDrawable(activity, Theme.GOAL_COLORS[i],
                            Theme.GOAL_COLORS[i] == selected[0]));
                }
            });
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    Ui.dp(activity, 28), Ui.dp(activity, 28));
            params.rightMargin = Ui.dp(activity, 10);
            palette.addView(swatch, params);
            swatches.add(swatch);
        }
        form.addView(palette);

        final EditText activities = Ui.textArea(activity,
                "预设事情，用逗号分隔\n例如：阅读学习，课程精进，复盘思考");
        if (goal != null) {
            StringBuilder builder = new StringBuilder();
            for (String item : goal.activities) {
                if (builder.length() > 0) {
                    builder.append("，");
                }
                builder.append(item);
            }
            activities.setText(builder.toString());
        }
        Ui.add(form, activities, -1, -2, 0, 16, 0, 4);

        final AlertDialog[] holder = new AlertDialog[1];
        if (goal != null) {
            TextView archive = Ui.text(activity, goal.archived ? "取消归档" : "归档该大类",
                    Theme.CAPTION, Theme.ACCENT);
            archive.setPadding(0, Ui.dp(activity, 16), 0, Ui.dp(activity, 2));
            archive.setOnClickListener(view -> {
                goal.archived = !goal.archived;
                store.saveGoal(goal);
                if (holder[0] != null) {
                    holder[0].dismiss();
                }
                activity.render();
                Ui.toast(activity, goal.archived ? "大类已归档" : "已取消归档");
            });
            form.addView(archive);
        }

        ScrollView scroll = new ScrollView(activity);
        scroll.addView(form);

        AlertDialog.Builder builder = new AlertDialog.Builder(activity)
                .setTitle(goal == null ? "新建目标" : "编辑目标")
                .setView(scroll)
                .setNegativeButton("取消", null)
                .setPositiveButton("保存", null);
        if (goal != null) {
            builder.setNeutralButton("删除", null);
        }
        final AlertDialog dialog = builder.create();
        holder[0] = dialog;
        dialog.show();

        if (goal != null) {
            dialog.getButton(DialogInterface.BUTTON_NEUTRAL).setOnClickListener(view -> {
                dialog.dismiss();
                confirmDelete(activity, goal);
            });
        }

        dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener(view -> {
            String title = name.getText().toString().trim();
            if (title.isEmpty()) {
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
            if (hours < 0.0d || hours > 168.0d) {
                target.setError("每周目标应在 0 到 168 小时之间");
                return;
            }
            Goal result = new Goal();
            result.id = goal == null ? "goal-" + System.currentTimeMillis() : goal.id;
            result.name = title;
            result.color = selected[0];
            result.weeklyTarget = Math.round(hours * 60.0d);
            for (String item : activities.getText().toString().split("[，,、;；\\n]+")) {
                String trimmed = item.trim();
                if (!trimmed.isEmpty() && !result.activities.contains(trimmed)) {
                    result.activities.add(trimmed);
                }
            }
            store.saveGoal(result);
            dialog.dismiss();
            activity.render();
            Ui.toast(activity, "目标已保存");
        });
    }

    private static GradientDrawable swatchDrawable(MainActivity activity, int color, boolean chosen) {
        GradientDrawable drawable = Ui.shape(color, 30f, activity);
        if (chosen) {
            drawable.setStroke(Ui.dp(activity, 2), Theme.INK);
        }
        return drawable;
    }

    private static void confirmDelete(final MainActivity activity, final Goal goal) {
        boolean used = activity.store.hasEntries(goal.id);
        String message = used
                ? "“" + goal.name + "”下已有时间记录。删除后这些记录仍保留在最近记录与复盘里，但不再计入大类统计；该大类下的事件会一并删除。"
                : "将删除“" + goal.name + "”及其下的事件。";
        new AlertDialog.Builder(activity)
                .setTitle("删除大类？")
                .setMessage(message)
                .setNegativeButton("取消", null)
                .setPositiveButton("删除", (dialog, which) -> {
                    String filter = activity.recordFilter;
                    if (activity.store.deleteGoal(goal.id)) {
                        if (goal.id.equals(filter)) {
                            activity.recordFilter = null;
                        }
                        activity.render();
                        Ui.toast(activity, "大类已删除");
                    } else {
                        Ui.toast(activity, "删除失败，请重试");
                    }
                })
                .show();
    }
}
