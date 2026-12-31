package com.qingying;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

/** 会员中心：套餐价格、当前状态与激活码开通。 */
public class MemberActivity extends Activity {

    private static final int PLAN_DEFAULT = MemberStore.PLAN_YEAR;

    private int selectedPlan = PLAN_DEFAULT;
    private final List<View> planViews = new ArrayList<>();
    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        }

        statusText = findViewById(R.id.statusText);
        findViewById(R.id.backBtn).setOnClickListener(v -> finish());
        findViewById(R.id.getCodeBtn).setOnClickListener(v -> showPayInfo());
        findViewById(R.id.activateBtn).setOnClickListener(v -> showActivateDialog());

        int plan = MemberStore.planId(this);
        if (plan != MemberStore.PLAN_NONE) selectedPlan = plan;

        buildPlans();
        refreshStatus();
    }

    private void refreshStatus() {
        String status = MemberStore.statusText(this);
        statusText.setText(status);
    }

    private void buildPlans() {
        LinearLayout box = findViewById(R.id.plansBox);
        box.removeAllViews();
        planViews.clear();
        for (final MemberStore.Plan plan : MemberStore.PLANS) {
            View card = createPlanView(plan);
            planViews.add(card);
            card.setOnClickListener(v -> {
                selectedPlan = plan.id;
                applySelection();
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.bottomMargin = dp(10);
            box.addView(card, lp);
        }
        applySelection();
    }

    private View createPlanView(MemberStore.Plan plan) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(16), dp(14), dp(16), dp(14));
        card.setBackgroundResource(R.drawable.bg_plan);

        LinearLayout left = new LinearLayout(this);
        left.setOrientation(LinearLayout.VERTICAL);
        TextView name = new TextView(this);
        name.setText(plan.name);
        name.setTextSize(15);
        name.setTextColor(getResources().getColor(R.color.text));
        name.setTypeface(Typeface.DEFAULT_BOLD);
        TextView meta = new TextView(this);
        meta.setText(plan.days == 0 ? "一次买断 · 长期有效" : plan.days + " 天 · " + plan.tag);
        meta.setTextSize(12);
        meta.setTextColor(getResources().getColor(R.color.sub));
        meta.setPadding(0, dp(3), 0, 0);
        left.addView(name);
        left.addView(meta);
        card.addView(left, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView price = new TextView(this);
        price.setText("¥" + plan.price);
        price.setTextSize(20);
        price.setTextColor(getResources().getColor(R.color.accent2));
        price.setTypeface(Typeface.DEFAULT_BOLD);
        card.addView(price);

        return card;
    }

    private void applySelection() {
        for (int i = 0; i < planViews.size(); i++) {
            View card = planViews.get(i);
            boolean on = MemberStore.PLANS[i].id == selectedPlan;
            card.setBackgroundResource(on ? R.drawable.bg_plan_on : R.drawable.bg_plan);
        }
    }

    private void showPayInfo() {
        MemberStore.Plan plan = MemberStore.plan(selectedPlan);
        String email = AccountStore.currentEmail(this);
        String message = "已选择：" + plan.name + "　¥" + plan.price
                + (plan.days == 0 ? "（长期有效）" : "（" + plan.days + " 天）")
                + "\n\n付款请使用卖家提供的收款方式，付款后把下面这行发给卖家：\n\n"
                + "轻影会员 " + plan.name + " ／ " + email
                + "\n\n收到激活码后，回到本页点「输入激活码开通」即可。激活码不区分大小写，连字符可省略。";
        new AlertDialog.Builder(this)
                .setTitle("获取激活码")
                .setMessage(message)
                .setPositiveButton("复制账号信息", (dialog, which) -> copyText(
                        "轻影会员 " + plan.name + " ／ " + email))
                .setNegativeButton("知道了", null)
                .show();
    }

    private void copyText(String text) {
        android.content.ClipboardManager manager =
                (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        if (manager != null) {
            manager.setPrimaryClip(android.content.ClipData.newPlainText("轻影会员", text));
            Toast.makeText(this, "已复制，发给卖家即可", Toast.LENGTH_SHORT).show();
        }
    }

    private void showActivateDialog() {
        final EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
        input.setHint("例如 QY-AB12-CD34-EF56-GH78");
        input.setTextSize(15);

        FrameLayout container = new FrameLayout(this);
        int padding = dp(20);
        container.setPadding(padding, padding / 3, padding, 0);
        container.addView(input, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("输入激活码")
                .setMessage("激活码会绑定到当前账号：" + AccountStore.currentEmail(this))
                .setView(container)
                .setPositiveButton("激活", null)
                .setNegativeButton("取消", null)
                .create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String code = input.getText().toString();
            if (code.trim().isEmpty()) {
                input.setError("请输入激活码");
                return;
            }
            MemberStore.Result result = MemberStore.activate(this, code);
            if (!result.ok) {
                input.setError(result.message);
                return;
            }
            dialog.dismiss();
            refreshStatus();
            new AlertDialog.Builder(this)
                    .setTitle("开通成功")
                    .setMessage(result.message + "\n\n会员功能已立即生效。")
                    .setPositiveButton("好的", null)
                    .show();
        });
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
