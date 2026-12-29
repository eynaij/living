package com.qingying;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.qingying.MemberStore;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public class MemberActivity extends Activity {
    private static final int PLAN_DEFAULT = 3;
    private TextView statusText;
    private int selectedPlan = PLAN_DEFAULT;
    private final List<View> planViews = new ArrayList();

    private void applySelection() {
        int i;
        for (int i2 = 0; i2 < this.planViews.size(); i2++) {
            View view = this.planViews.get(i2);
            if (MemberStore.PLANS[i2].id == this.selectedPlan) {
                i = R.drawable.bg_plan_on;
            } else {
                i = R.drawable.bg_plan;
            }
            view.setBackgroundResource(i);
        }
    }

    private void buildPlans() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.plansBox);
        linearLayout.removeAllViews();
        this.planViews.clear();
        for (MemberStore.Plan plan : MemberStore.PLANS) {
            View createPlanView = createPlanView(plan);
            this.planViews.add(createPlanView);
            createPlanView.setOnClickListener(new p(this, plan, 1));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = dp(10);
            linearLayout.addView(createPlanView, layoutParams);
        }
        applySelection();
    }

    private void copyText(String str) {
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("轻影会员", str));
            Toast.makeText(this, "已复制，发给卖家即可", 0).show();
        }
    }

    private View createPlanView(MemberStore.Plan plan) {
        String str;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(dp(16), dp(14), dp(16), dp(14));
        linearLayout.setBackgroundResource(R.drawable.bg_plan);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(this);
        textView.setText(plan.name);
        textView.setTextSize(15.0f);
        textView.setTextColor(getResources().getColor(R.color.text));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        TextView textView2 = new TextView(this);
        if (plan.days == 0) {
            str = "一次买断 · 长期有效";
        } else {
            str = plan.days + " 天 · " + plan.tag;
        }
        textView2.setText(str);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(getResources().getColor(R.color.sub));
        textView2.setPadding(0, dp(PLAN_DEFAULT), 0, 0);
        linearLayout2.addView(textView);
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(this);
        textView3.setText("¥" + plan.price);
        textView3.setTextSize(20.0f);
        textView3.setTextColor(getResources().getColor(R.color.accent2));
        textView3.setTypeface(typeface);
        linearLayout.addView(textView3);
        return linearLayout;
    }

    private int dp(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    public /* synthetic */ void lambda$buildPlans$3(MemberStore.Plan plan, View view) {
        this.selectedPlan = plan.id;
        applySelection();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        showPayInfo();
    }

    public /* synthetic */ void lambda$onCreate$2(View view) {
        showActivateDialog();
    }

    public /* synthetic */ void lambda$showActivateDialog$5(EditText editText, AlertDialog alertDialog, View view) {
        String obj = editText.getText().toString();
        if (obj.trim().isEmpty()) {
            editText.setError("请输入激活码");
            return;
        }
        MemberStore.Result activate = MemberStore.activate(this, obj);
        if (!activate.ok) {
            editText.setError(activate.message);
            return;
        }
        alertDialog.dismiss();
        refreshStatus();
        new AlertDialog.Builder(this).setTitle("开通成功").setMessage(activate.message + "\n\n会员功能已立即生效。").setPositiveButton("好的", (DialogInterface.OnClickListener) null).show();
    }

    public /* synthetic */ void lambda$showPayInfo$4(MemberStore.Plan plan, String str, DialogInterface dialogInterface, int i) {
        copyText("轻影会员 " + plan.name + " ／ " + str);
    }

    private void refreshStatus() {
        this.statusText.setText(MemberStore.statusText(this));
    }

    private void showActivateDialog() {
        EditText editText = new EditText(this);
        editText.setSingleLine(true);
        editText.setInputType(4097);
        editText.setHint("例如 QY-AB12-CD34-EF56-GH78");
        editText.setTextSize(15.0f);
        FrameLayout frameLayout = new FrameLayout(this);
        int dp = dp(20);
        frameLayout.setPadding(dp, dp / PLAN_DEFAULT, dp, 0);
        frameLayout.addView(editText, new FrameLayout.LayoutParams(-1, -2));
        AlertDialog create = new AlertDialog.Builder(this).setTitle("输入激活码").setMessage("激活码会绑定到当前账号：" + AccountStore.currentEmail(this)).setView(frameLayout).setPositiveButton("激活", (DialogInterface.OnClickListener) null).setNegativeButton("取消", (DialogInterface.OnClickListener) null).create();
        create.show();
        create.getButton(-1).setOnClickListener(new k(this, editText, create, PLAN_DEFAULT));
    }

    private void showPayInfo() {
        String str;
        MemberStore.Plan plan = MemberStore.plan(this.selectedPlan);
        String currentEmail = AccountStore.currentEmail(this);
        StringBuilder sb = new StringBuilder("已选择：");
        sb.append(plan.name);
        sb.append("\u3000¥");
        sb.append(plan.price);
        if (plan.days == 0) {
            str = "（长期有效）";
        } else {
            str = "（" + plan.days + " 天）";
        }
        sb.append(str);
        sb.append("\n\n付款请使用卖家提供的收款方式，付款后把下面这行发给卖家：\n\n轻影会员 ");
        sb.append(plan.name);
        sb.append(" ／ ");
        sb.append(currentEmail);
        sb.append("\n\n收到激活码后，回到本页点「输入激活码开通」即可。激活码不区分大小写，连字符可省略。");
        new AlertDialog.Builder(this).setTitle("获取激活码").setMessage(sb.toString()).setPositiveButton("复制账号信息", new d(this, plan, currentEmail)).setNegativeButton("知道了", (DialogInterface.OnClickListener) null).show();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_member);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(16);
        }
        this.statusText = (TextView) findViewById(R.id.statusText);
        final int i = 0;
        findViewById(R.id.backBtn).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.q
            public final /* synthetic */ MemberActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.b.lambda$onCreate$0(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$1(view);
                        return;
                    default:
                        this.b.lambda$onCreate$2(view);
                        return;
                }
            }
        });
        final int i2 = 1;
        findViewById(R.id.getCodeBtn).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.q
            public final /* synthetic */ MemberActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.b.lambda$onCreate$0(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$1(view);
                        return;
                    default:
                        this.b.lambda$onCreate$2(view);
                        return;
                }
            }
        });
        final int i3 = 2;
        findViewById(R.id.activateBtn).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.q
            public final /* synthetic */ MemberActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.b.lambda$onCreate$0(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$1(view);
                        return;
                    default:
                        this.b.lambda$onCreate$2(view);
                        return;
                }
            }
        });
        int planId = MemberStore.planId(this);
        if (planId != 0) {
            this.selectedPlan = planId;
        }
        buildPlans();
        refreshStatus();
    }
}
