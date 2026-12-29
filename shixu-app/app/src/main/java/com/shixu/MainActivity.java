package com.shixu;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.shixu.data.Session;
import com.shixu.data.Store;
import com.shixu.ui.GoalScreen;
import com.shixu.ui.MindMapScreen;
import com.shixu.ui.RecordScreen;
import com.shixu.ui.ReviewScreen;
import com.shixu.ui.Theme;
import com.shixu.ui.Ui;

import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;

public final class MainActivity extends Activity {

    private static final int REQUEST_EXPORT = 4101;
    private static final String[] TAB_TITLES = {"记录", "目标", "导图", "复盘"};

    public Store store;
    public int tab;
    /** 复盘页当前周期：0 日 / 1 周 / 2 月 / 3 年 */
    public int periodTab = 1;
    public LocalDate cursor = LocalDate.now();
    /** 计时页的大号数字，由记录页注入 */
    public TextView timerText;

    private FrameLayout content;
    private final ArrayList<TextView> tabLabels = new ArrayList<>();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            if (timerText != null) {
                Session session = store.session();
                if (session != null) {
                    timerText.setText(Ui.clock(session.elapsed(System.currentTimeMillis())));
                }
            }
            handler.postDelayed(this, 500L);
        }
    };

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        store = Store.get(this);

        Window window = getWindow();
        window.setStatusBarColor(Theme.BG);
        window.setNavigationBarColor(Theme.SURFACE);
        window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);

        LinearLayout root = Ui.column(this);
        root.setBackgroundColor(Theme.BG);

        content = new FrameLayout(this);
        root.addView(content, new LinearLayout.LayoutParams(-1, 0, 1.0f));

        root.addView(buildTabBar(), new LinearLayout.LayoutParams(-1, Ui.dp(this, 56)));

        setContentView(root);
        selectTab(0);
    }

    private LinearLayout buildTabBar() {
        LinearLayout bar = Ui.column(this);
        bar.setBackgroundColor(Theme.SURFACE);
        bar.addView(Ui.divider(this), new LinearLayout.LayoutParams(-1, Ui.dp(this, 1f)));

        LinearLayout row = Ui.row(this);
        for (int i = 0; i < TAB_TITLES.length; i++) {
            final int index = i;
            TextView label = Ui.text(this, TAB_TITLES[i], 12.5f, Theme.MUTED);
            label.setGravity(Gravity.CENTER);
            label.setSingleLine(true);
            label.setClickable(true);
            label.setOnClickListener(view -> selectTab(index));
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -1, 1.0f);
            row.addView(label, params);
            tabLabels.add(label);
        }
        bar.addView(row, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        return bar;
    }

    public void selectTab(int index) {
        tab = index;
        for (int i = 0; i < tabLabels.size(); i++) {
            boolean active = i == index;
            TextView label = tabLabels.get(i);
            label.setTextColor(active ? Theme.INK : Theme.MUTED);
            label.setTypeface(Typeface.create("sans-serif", active ? Typeface.BOLD : Typeface.NORMAL));
        }
        render();
    }

    public void render() {
        timerText = null;
        content.removeAllViews();
        View view;
        switch (tab) {
            case 0:
                view = RecordScreen.build(this);
                break;
            case 1:
                view = GoalScreen.build(this);
                break;
            case 2:
                view = MindMapScreen.build(this);
                break;
            default:
                view = ReviewScreen.build(this);
                break;
        }
        content.addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    /** 导出数据文件，供「时象」导入。 */
    public void exportData() {
        Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("application/json");
        intent.putExtra(Intent.EXTRA_TITLE, "shixu-backup-"
                + new java.text.SimpleDateFormat("yyyyMMdd-HHmm", java.util.Locale.CHINA)
                .format(new java.util.Date()) + ".json");
        try {
            startActivityForResult(intent, REQUEST_EXPORT);
        } catch (Exception e) {
            Ui.toast(this, "无法打开文件选择器");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQUEST_EXPORT || resultCode != RESULT_OK || data == null) {
            return;
        }
        Uri uri = data.getData();
        if (uri == null) {
            return;
        }
        try (OutputStream stream = getContentResolver().openOutputStream(uri)) {
            if (stream == null) {
                throw new IllegalStateException("无法写入文件");
            }
            stream.write(store.exportJson().getBytes(StandardCharsets.UTF_8));
            stream.flush();
            Ui.toast(this, "已导出数据，可在「时象」中导入");
        } catch (Exception e) {
            Ui.toast(this, "导出失败，请重试");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        handler.removeCallbacks(ticker);
        handler.post(ticker);
        if (content != null && content.getChildCount() > 0) {
            render();
        }
    }

    @Override
    protected void onPause() {
        handler.removeCallbacks(ticker);
        super.onPause();
    }
}
