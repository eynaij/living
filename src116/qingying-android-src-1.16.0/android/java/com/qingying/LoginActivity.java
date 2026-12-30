package com.qingying;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

/** 邮箱登录 / 注册页：账号只保存在本机，登录后各账号数据互相独立。 */
public class LoginActivity extends Activity {

    private static final int MODE_LOGIN = 0;
    private static final int MODE_REGISTER = 1;

    private EditText emailInput;
    private EditText passwordInput;
    private EditText confirmInput;
    private TextView errorText;
    private TextView submitBtn;
    private TextView switchBtn;
    private LinearLayout accountsBox;
    private LinearLayout accountsList;

    private int mode = MODE_LOGIN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        }

        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        confirmInput = findViewById(R.id.confirmInput);
        errorText = findViewById(R.id.errorText);
        submitBtn = findViewById(R.id.submitBtn);
        switchBtn = findViewById(R.id.switchBtn);
        accountsBox = findViewById(R.id.accountsBox);
        accountsList = findViewById(R.id.accountsList);

        // 本机没有任何账号时直接进入注册模式
        mode = AccountStore.knownAccounts(this).isEmpty() ? MODE_REGISTER : MODE_LOGIN;
        applyMode();

        submitBtn.setOnClickListener(v -> submit());
        switchBtn.setOnClickListener(v -> {
            mode = mode == MODE_LOGIN ? MODE_REGISTER : MODE_LOGIN;
            errorText.setVisibility(View.GONE);
            confirmInput.setText("");
            applyMode();
        });
        TextWatcher clearError = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                errorText.setVisibility(View.GONE);
            }

            @Override
            public void afterTextChanged(Editable s) { }
        };
        emailInput.addTextChangedListener(clearError);
        passwordInput.addTextChangedListener(clearError);
        confirmInput.addTextChangedListener(clearError);
        confirmInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                submit();
                return true;
            }
            return false;
        });
        passwordInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE && mode == MODE_LOGIN) {
                submit();
                return true;
            }
            return false;
        });

        renderAccounts();
    }

    private void applyMode() {
        boolean register = mode == MODE_REGISTER;
        confirmInput.setVisibility(register ? View.VISIBLE : View.GONE);
        passwordInput.setHint(register ? "至少 6 位" : "输入密码");
        passwordInput.setImeOptions(register
                ? EditorInfo.IME_ACTION_NEXT : EditorInfo.IME_ACTION_DONE);
        submitBtn.setText(register ? "注册并登录" : "登录");
        switchBtn.setText(register ? "已有账号？去登录" : "没有账号？立即注册");
        ((TextView) findViewById(R.id.loginSubtitle)).setText(register
                ? "首次使用请注册邮箱账号，原有收藏与进度会自动带入"
                : "邮箱登录 · 收藏、进度与文件夹设置按账号分别保存");
    }

    private void submit() {
        String email = emailInput.getText().toString();
        String password = passwordInput.getText().toString();
        String confirm = confirmInput.getText().toString();

        AccountStore.Result result = mode == MODE_REGISTER
                ? AccountStore.register(this, email, password, confirm)
                : AccountStore.login(this, email, password);

        if (!result.ok) {
            errorText.setText(result.message);
            errorText.setVisibility(View.VISIBLE);
            return;
        }
        if (result.migrated) {
            Toast.makeText(this, "已把原有收藏、进度和文件夹设置带入该账号", Toast.LENGTH_LONG).show();
        }

        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    /** 本机已登录过的账号：点一下填入邮箱，省得重复输入。 */
    private void renderAccounts() {
        List<AccountStore.Account> accounts = AccountStore.knownAccounts(this);
        accountsList.removeAllViews();
        if (accounts.isEmpty()) {
            accountsBox.setVisibility(View.GONE);
            return;
        }
        accountsBox.setVisibility(View.VISIBLE);
        if (mode == MODE_LOGIN && emailInput.getText().length() == 0) {
            emailInput.setText(accounts.get(0).email);
            emailInput.setSelection(emailInput.getText().length());
            passwordInput.requestFocus();
        }
        int limit = Math.min(accounts.size(), 4);
        for (int i = 0; i < limit; i++) {
            final String email = accounts.get(i).email;
            TextView chip = new TextView(this);
            chip.setText(email);
            chip.setTextSize(13);
            chip.setTextColor(getResources().getColor(R.color.text));
            chip.setBackgroundResource(R.drawable.bg_chip);
            chip.setGravity(Gravity.CENTER_VERTICAL);
            chip.setPadding(dp(14), dp(10), dp(14), dp(10));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.bottomMargin = dp(8);
            chip.setLayoutParams(lp);
            chip.setOnClickListener(v -> {
                emailInput.setText(email);
                emailInput.setSelection(email.length());
                errorText.setVisibility(View.GONE);
                passwordInput.requestFocus();
            });
            accountsList.addView(chip);
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
