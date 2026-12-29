package com.qingying;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.qingying.AccountStore;
import java.util.List;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public class LoginActivity extends Activity {
    private static final int MODE_LOGIN = 0;
    private static final int MODE_REGISTER = 1;
    private LinearLayout accountsBox;
    private LinearLayout accountsList;
    private EditText confirmInput;
    private EditText emailInput;
    private TextView errorText;
    private int mode = MODE_LOGIN;
    private EditText passwordInput;
    private TextView submitBtn;
    private TextView switchBtn;

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* renamed from: com.qingying.LoginActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements TextWatcher {
        public AnonymousClass1() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            LoginActivity.this.errorText.setVisibility(8);
        }
    }

    private void applyMode() {
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        int i2 = this.mode;
        int i3 = MODE_LOGIN;
        boolean z = true;
        if (i2 != MODE_REGISTER) {
            z = MODE_LOGIN;
        }
        EditText editText = this.confirmInput;
        if (!z) {
            i3 = 8;
        }
        editText.setVisibility(i3);
        EditText editText2 = this.passwordInput;
        if (z) {
            str = "至少 6 位";
        } else {
            str = "输入密码";
        }
        editText2.setHint(str);
        EditText editText3 = this.passwordInput;
        if (z) {
            i = 5;
        } else {
            i = 6;
        }
        editText3.setImeOptions(i);
        TextView textView = this.submitBtn;
        if (z) {
            str2 = "注册并登录";
        } else {
            str2 = "登录";
        }
        textView.setText(str2);
        TextView textView2 = this.switchBtn;
        if (z) {
            str3 = "已有账号？去登录";
        } else {
            str3 = "没有账号？立即注册";
        }
        textView2.setText(str3);
        TextView textView3 = (TextView) findViewById(R.id.loginSubtitle);
        if (z) {
            str4 = "首次使用请注册邮箱账号，原有收藏与进度会自动带入";
        } else {
            str4 = "邮箱登录 · 收藏、进度与文件夹设置按账号分别保存";
        }
        textView3.setText(str4);
    }

    private int dp(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        submit();
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        int i;
        if (this.mode == 0) {
            i = MODE_REGISTER;
        } else {
            i = MODE_LOGIN;
        }
        this.mode = i;
        this.errorText.setVisibility(8);
        this.confirmInput.setText("");
        applyMode();
    }

    public /* synthetic */ boolean lambda$onCreate$2(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            submit();
            return true;
        }
        return false;
    }

    public /* synthetic */ boolean lambda$onCreate$3(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6 && this.mode == 0) {
            submit();
            return true;
        }
        return false;
    }

    public /* synthetic */ void lambda$renderAccounts$4(String str, View view) {
        this.emailInput.setText(str);
        this.emailInput.setSelection(str.length());
        this.errorText.setVisibility(8);
        this.passwordInput.requestFocus();
    }

    private void renderAccounts() {
        List<AccountStore.Account> knownAccounts = AccountStore.knownAccounts(this);
        this.accountsList.removeAllViews();
        if (knownAccounts.isEmpty()) {
            this.accountsBox.setVisibility(8);
            return;
        }
        LinearLayout linearLayout = this.accountsBox;
        linearLayout.setVisibility(MODE_LOGIN);
        if (this.mode == 0 && this.emailInput.getText().length() == 0) {
            this.emailInput.setText(knownAccounts.get(MODE_LOGIN).email);
            EditText editText = this.emailInput;
            editText.setSelection(editText.getText().length());
            this.passwordInput.requestFocus();
        }
        int min = Math.min(knownAccounts.size(), 4);
        for (int i = MODE_LOGIN; i < min; i += MODE_REGISTER) {
            String str = knownAccounts.get(i).email;
            TextView textView = new TextView(this);
            textView.setText(str);
            textView.setTextSize(13.0f);
            textView.setTextColor(getResources().getColor(R.color.text));
            textView.setBackgroundResource(R.drawable.bg_chip);
            textView.setGravity(16);
            textView.setPadding(dp(14), dp(10), dp(14), dp(10));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = dp(8);
            textView.setLayoutParams(layoutParams);
            textView.setOnClickListener(new p(this, str, 3));
            this.accountsList.addView(textView);
        }
    }

    private void submit() {
        AccountStore.Result login;
        String obj = this.emailInput.getText().toString();
        String obj2 = this.passwordInput.getText().toString();
        String obj3 = this.confirmInput.getText().toString();
        if (this.mode == MODE_REGISTER) {
            login = AccountStore.register(this, obj, obj2, obj3);
        } else {
            login = AccountStore.login(this, obj, obj2);
        }
        if (!login.ok) {
            this.errorText.setText(login.message);
            this.errorText.setVisibility(MODE_LOGIN);
            return;
        }
        if (login.migrated) {
            Toast.makeText(this, "已把原有收藏、进度和文件夹设置带入该账号", MODE_REGISTER).show();
        }
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(268468224);
        startActivity(intent);
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_login);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(16);
        }
        this.emailInput = (EditText) findViewById(R.id.emailInput);
        this.passwordInput = (EditText) findViewById(R.id.passwordInput);
        this.confirmInput = (EditText) findViewById(R.id.confirmInput);
        this.errorText = (TextView) findViewById(R.id.errorText);
        this.submitBtn = (TextView) findViewById(R.id.submitBtn);
        this.switchBtn = (TextView) findViewById(R.id.switchBtn);
        this.accountsBox = (LinearLayout) findViewById(R.id.accountsBox);
        this.accountsList = (LinearLayout) findViewById(R.id.accountsList);
        this.mode = AccountStore.knownAccounts(this).isEmpty() ? 1 : 0;
        applyMode();
        TextView textView = this.submitBtn;
        final int i = MODE_LOGIN;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.a
            public final /* synthetic */ LoginActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.b.lambda$onCreate$0(view);
                        return;
                    default:
                        this.b.lambda$onCreate$1(view);
                        return;
                }
            }
        });
        TextView textView2 = this.switchBtn;
        final int i2 = MODE_REGISTER;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.a
            public final /* synthetic */ LoginActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.b.lambda$onCreate$0(view);
                        return;
                    default:
                        this.b.lambda$onCreate$1(view);
                        return;
                }
            }
        });
        AnonymousClass1 anonymousClass1 = new TextWatcher() { // from class: com.qingying.LoginActivity.1
            public AnonymousClass1() {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i3, int i22, int i32) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i3, int i22, int i32) {
                LoginActivity.this.errorText.setVisibility(8);
            }
        };
        this.emailInput.addTextChangedListener(anonymousClass1);
        this.passwordInput.addTextChangedListener(anonymousClass1);
        this.confirmInput.addTextChangedListener(anonymousClass1);
        EditText editText = this.confirmInput;
        final int i3 = MODE_LOGIN;
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: com.qingying.b
            public final /* synthetic */ LoginActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                boolean lambda$onCreate$2;
                boolean lambda$onCreate$3;
                switch (i3) {
                    case 0:
                        lambda$onCreate$2 = this.b.lambda$onCreate$2(textView3, i4, keyEvent);
                        return lambda$onCreate$2;
                    default:
                        lambda$onCreate$3 = this.b.lambda$onCreate$3(textView3, i4, keyEvent);
                        return lambda$onCreate$3;
                }
            }
        });
        EditText editText2 = this.passwordInput;
        final int i4 = MODE_REGISTER;
        editText2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: com.qingying.b
            public final /* synthetic */ LoginActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i42, KeyEvent keyEvent) {
                boolean lambda$onCreate$2;
                boolean lambda$onCreate$3;
                switch (i4) {
                    case 0:
                        lambda$onCreate$2 = this.b.lambda$onCreate$2(textView3, i42, keyEvent);
                        return lambda$onCreate$2;
                    default:
                        lambda$onCreate$3 = this.b.lambda$onCreate$3(textView3, i42, keyEvent);
                        return lambda$onCreate$3;
                }
            }
        });
        renderAccounts();
    }
}
