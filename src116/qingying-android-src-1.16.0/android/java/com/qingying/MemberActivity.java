package com.qingying;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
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
    private static final long POLL_INTERVAL_MS = 2000L;
    private static final int POLL_MAX_ATTEMPTS = 150;

    private int selectedPlan = PLAN_DEFAULT;
    private final List<View> planViews = new ArrayList<>();
    private TextView statusText;
    private TextView payHint;
    private final Handler ui = new Handler(Looper.getMainLooper());
    private boolean paying;
    private int pollAttempts;
    private Runnable pollTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        }

        statusText = findViewById(R.id.statusText);
        payHint = findViewById(R.id.payHint);
        findViewById(R.id.backBtn).setOnClickListener(v -> finish());
        findViewById(R.id.getCodeBtn).setOnClickListener(v -> showPayInfo());
        findViewById(R.id.activateBtn).setOnClickListener(v -> showActivateDialog());
        findViewById(R.id.payWechatBtn).setOnClickListener(v -> startPay("wechat"));
        findViewById(R.id.payAlipayBtn).setOnClickListener(v -> startPay("alipay"));
        // 长按提示文字可修改支付服务地址（模拟环境用）
        payHint.setOnLongClickListener(v -> {
            showServerDialog();
            return true;
        });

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

    // ------------------------------------------------------------ 在线支付

    /** 创建订单并打开收银台，支付完成后轮询自动激活。 */
    private void startPay(final String channel) {
        if (paying) return;
        setPaying(true);
        payHint.setText("正在创建订单…");
        PaymentClient.createOrder(this, selectedPlan, channel, new PaymentClient.ResultCallback<String[]>() {
            @Override
            public void onSuccess(String[] value) {
                openPayPage(value[0], value[1]);
            }

            @Override
            public void onFailure(String message) {
                setPaying(false);
                payHint.setText("下单失败：" + message);
            }
        });
    }

    private void openPayPage(final String orderId, String payUrl) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(payUrl)));
        } catch (ActivityNotFoundException e) {
            setPaying(false);
            payHint.setText("没有可用的浏览器，无法打开收银台");
            return;
        }
        payHint.setText("已打开收银台，支付完成后会自动开通…");
        startPolling(orderId);
    }

    private void startPolling(final String orderId) {
        pollAttempts = 0;
        pollTask = new Runnable() {
            @Override
            public void run() {
                PaymentClient.queryOrder(MemberActivity.this, orderId, new PaymentClient.ResultCallback<String>() {
                    @Override
                    public void onSuccess(String code) {
                        if (code != null && !code.isEmpty()) {
                            finishPay(code);
                        } else if (pollAttempts++ < POLL_MAX_ATTEMPTS) {
                            ui.postDelayed(pollTask, POLL_INTERVAL_MS);
                        } else {
                            setPaying(false);
                            payHint.setText("订单超时，如已付款请稍后重试");
                        }
                    }

                    @Override
                    public void onFailure(String message) {
                        if (pollAttempts++ < POLL_MAX_ATTEMPTS) {
                            ui.postDelayed(pollTask, POLL_INTERVAL_MS);
                        } else {
                            setPaying(false);
                            payHint.setText("查询订单失败：" + message);
                        }
                    }
                });
            }
        };
        ui.postDelayed(pollTask, 1200L);
    }

    private void finishPay(String code) {
        stopPolling();
        setPaying(false);
        MemberStore.Result result = MemberStore.activate(this, code);
        refreshStatus();
        if (result.ok) {
            payHint.setText("支付成功，会员已开通");
            new AlertDialog.Builder(this)
                    .setTitle("开通成功")
                    .setMessage(result.message + "\n\n会员功能已立即生效。")
                    .setPositiveButton("好的", null)
                    .show();
        } else {
            payHint.setText("支付成功，但自动开通失败");
            new AlertDialog.Builder(this)
                    .setTitle("需要手动开通")
                    .setMessage("订单已支付，自动激活失败：" + result.message
                            + "\n\n激活码：\n" + code)
                    .setPositiveButton("复制激活码", (dialog, which) -> {
                        android.content.ClipboardManager manager =
                                (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                        if (manager != null) {
                            manager.setPrimaryClip(android.content.ClipData.newPlainText("轻影激活码", code));
                        }
                        Toast.makeText(this, "激活码已复制", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("关闭", null)
                    .show();
        }
    }

    private void setPaying(boolean value) {
        paying = value;
        View wechat = findViewById(R.id.payWechatBtn);
        View alipay = findViewById(R.id.payAlipayBtn);
        wechat.setEnabled(!value);
        alipay.setEnabled(!value);
        wechat.setAlpha(value ? 0.5f : 1f);
        alipay.setAlpha(value ? 0.5f : 1f);
    }

    private void stopPolling() {
        if (pollTask != null) {
            ui.removeCallbacks(pollTask);
            pollTask = null;
        }
    }

    @Override
    protected void onDestroy() {
        stopPolling();
        super.onDestroy();
    }

    /** 模拟环境用：长按支付提示，修改服务端地址。 */
    private void showServerDialog() {
        final EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        input.setText(PaymentClient.getBaseUrl(this));
        input.setSelection(input.getText().length());

        FrameLayout container = new FrameLayout(this);
        int padding = dp(20);
        container.setPadding(padding, padding / 3, padding, 0);
        container.addView(input, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        new AlertDialog.Builder(this)
                .setTitle("支付服务地址")
                .setMessage("模拟环境填电脑的局域网地址，例如 http://192.168.1.10:8787")
                .setView(container)
                .setPositiveButton("保存", (dialog, which) -> {
                    String url = input.getText().toString().trim();
                    while (url.endsWith("/")) url = url.substring(0, url.length() - 1);
                    if (!url.startsWith("http://") && !url.startsWith("https://")) {
                        Toast.makeText(this, "地址需以 http:// 或 https:// 开头", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    PaymentClient.setBaseUrl(this, url);
                    Toast.makeText(this, "已保存", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
