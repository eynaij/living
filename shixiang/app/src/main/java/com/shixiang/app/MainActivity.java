package com.shixiang.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class MainActivity extends Activity {
    private static final int MATCH = ViewGroup.LayoutParams.MATCH_PARENT;
    private static final int WRAP = ViewGroup.LayoutParams.WRAP_CONTENT;

    private interface DateCallback {
        void onPick(String value);
    }

    Store store;
    int statsType = TimeUtil.WEEK;
    LocalDate statsAnchor = LocalDate.now();

    private LinearLayout root;
    private FrameLayout pageContainer;
    private LinearLayout quadrantPage;
    private LinearLayout goalPage;
    private FrameLayout recordPage;
    private LinearLayout mapPage;
    private FrameLayout statsPage;

    private LinearLayout quadrantGrid;
    private TextView quadStatsPill;
    private LinearLayout goalContainer;
    private MindMapView mapView;
    private TextView mapStats;
    private TimeMapView timeMapView;
    private LinearLayout relationWrap;
    private LinearLayout timeWrap;
    private TextView mapAddButton;
    private TextView mapRelTab;
    private TextView mapTimeTab;
    private int mapMode = 0;
    private final TextView[] timePeriodChips = new TextView[5];

    private TextView tickingView;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            if (tickingView != null) {
                Store.Active active = store.active();
                if (active != null) {
                    tickingView.setText(TimeUi.clock(active.elapsed(System.currentTimeMillis())));
                }
            }
            handler.postDelayed(this, 500);
        }
    };

    private final ImageView[] navIcons = new ImageView[5];
    private final TextView[] navLabels = new TextView[5];
    private int currentTab = 0;
    private int goalFilter = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        store = new Store(this);
        store.load();

        Window window = getWindow();
        window.setStatusBarColor(getColor(R.color.background));
        window.setNavigationBarColor(getColor(R.color.background));
        window.getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);

        buildUi();
        applyInsets();
        showTab(0);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (store == null) {
            return;
        }
        handler.removeCallbacks(ticker);
        handler.post(ticker);
        refreshAll();
    }

    @Override
    protected void onPause() {
        handler.removeCallbacks(ticker);
        super.onPause();
    }

    private void buildUi() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Ui.BG);

        pageContainer = new FrameLayout(this);
        quadrantPage = buildQuadrantPage();
        goalPage = buildGoalPage();
        recordPage = new FrameLayout(this);
        mapPage = buildMapPage();
        statsPage = new FrameLayout(this);
        pageContainer.addView(quadrantPage, new FrameLayout.LayoutParams(MATCH, MATCH));
        pageContainer.addView(goalPage, new FrameLayout.LayoutParams(MATCH, MATCH));
        pageContainer.addView(recordPage, new FrameLayout.LayoutParams(MATCH, MATCH));
        pageContainer.addView(mapPage, new FrameLayout.LayoutParams(MATCH, MATCH));
        pageContainer.addView(statsPage, new FrameLayout.LayoutParams(MATCH, MATCH));

        root.addView(pageContainer, Ui.lp(MATCH, 0, 1f));
        root.addView(buildBottomNav(), Ui.lp(MATCH, WRAP));
        setContentView(root);
    }

    private void applyInsets() {
        if (Build.VERSION.SDK_INT >= 35) {
            root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public WindowInsets onApplyWindowInsets(View view, WindowInsets insets) {
                    view.setPadding(0, insets.getSystemWindowInsetTop(), 0,
                            insets.getSystemWindowInsetBottom());
                    return insets;
                }
            });
        }
    }

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    private void toast(String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }

    private View buildPageTitle(String title, String subtitle) {
        LinearLayout left = new LinearLayout(this);
        left.setOrientation(LinearLayout.VERTICAL);
        left.addView(Ui.tv(this, title, 25, Ui.INK, true));
        TextView sub = Ui.tv(this, subtitle, 12, Ui.SUB, false);
        LinearLayout.LayoutParams sp = Ui.lp(WRAP, WRAP);
        sp.topMargin = dp(2);
        left.addView(sub, sp);
        return left;
    }

    // ---------------------------------------------------------------------
    // 四象限页
    // ---------------------------------------------------------------------

    private LinearLayout buildQuadrantPage() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);

        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(dp(20), dp(12), dp(20), dp(8));
        View titleBlock = buildPageTitle("四象限", Ui.todayLabel() + " · 先做重要的事");
        head.addView(titleBlock, Ui.lp(0, WRAP, 1f));
        quadStatsPill = Ui.pill(this, "开始规划", Ui.PRIMARY_SOFT, Ui.PRIMARY, 11.5f);
        head.addView(quadStatsPill);
        page.addView(head, Ui.lp(MATCH, WRAP));

        quadrantGrid = new LinearLayout(this);
        quadrantGrid.setOrientation(LinearLayout.VERTICAL);
        quadrantGrid.setPadding(dp(11), dp(4), dp(11), dp(8));
        page.addView(quadrantGrid, Ui.lp(MATCH, 0, 1f));
        return page;
    }

    private void renderQuadrants() {
        if (quadrantGrid == null) {
            return;
        }
        quadrantGrid.removeAllViews();
        int total = store.tasks().size();
        int done = 0;
        for (TaskItem t : store.tasks()) {
            if (t.done) {
                done++;
            }
        }
        quadStatsPill.setText(total == 0 ? "开始规划" : ("完成 " + done + " / " + total));

        for (int row = 0; row < 2; row++) {
            LinearLayout rowView = new LinearLayout(this);
            rowView.setOrientation(LinearLayout.HORIZONTAL);
            for (int col = 0; col < 2; col++) {
                int q = row * 2 + col;
                View card = buildQuadrantCard(q);
                LinearLayout.LayoutParams lp = Ui.lp(0, MATCH, 1f);
                lp.setMargins(dp(5), dp(5), dp(5), dp(5));
                rowView.addView(card, lp);
            }
            quadrantGrid.addView(rowView, Ui.lp(MATCH, 0, 1f));
        }
    }

    private View buildQuadrantCard(final int q) {
        final int color = Ui.Q_COLORS[q];
        final int soft = Ui.Q_SOFT[q];

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 20));
        card.setPadding(dp(11), dp(11), dp(10), dp(8));

        final List<TaskItem> list = new ArrayList<>();
        for (TaskItem t : store.tasks()) {
            if (t.quadrant == q) {
                list.add(t);
            }
        }
        Collections.sort(list, (a, b) -> {
            if (a.done != b.done) {
                return a.done ? 1 : -1;
            }
            if (!a.done) {
                boolean ad = a.dueDate == null || a.dueDate.isEmpty();
                boolean bd = b.dueDate == null || b.dueDate.isEmpty();
                if (ad != bd) {
                    return ad ? 1 : -1;
                }
                if (!ad && !a.dueDate.equals(b.dueDate)) {
                    return a.dueDate.compareTo(b.dueDate);
                }
                return Long.compare(b.createdAt, a.createdAt);
            }
            return Long.compare(b.completedAt, a.completedAt);
        });

        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        View dot = new View(this);
        dot.setBackground(Ui.round(this, color, 100));
        head.addView(dot, Ui.lp(dp(8), dp(8)));
        TextView title = Ui.tv(this, Ui.Q_NAMES[q], 12.5f, color, true);
        LinearLayout.LayoutParams titleLp = Ui.lp(0, WRAP, 1f);
        titleLp.leftMargin = dp(5);
        head.addView(title, titleLp);
        TextView count = Ui.tv(this, String.valueOf(list.size()), 10.5f, Ui.SUB, true);
        LinearLayout.LayoutParams countLp = Ui.lp(WRAP, WRAP);
        countLp.rightMargin = dp(4);
        head.addView(count, countLp);
        TextView add = Ui.tv(this, "+", 20, color, true);
        add.setGravity(Gravity.CENTER);
        add.setIncludeFontPadding(false);
        add.setClickable(true);
        add.setFocusable(true);
        Ui.ripple(add, Ui.round(this, soft, 100));
        add.setOnClickListener(v -> showTaskDialog(null, q));
        head.addView(add, Ui.lp(dp(26), dp(26)));
        card.addView(head, Ui.lp(MATCH, WRAP));

        int pending = 0;
        for (TaskItem t : list) {
            if (!t.done) {
                pending++;
            }
        }
        String hintText = Ui.Q_HINTS[q] + (pending == 0 ? " · 暂无待办" : " · " + pending + " 项待办");
        TextView hint = Ui.tv(this, hintText, 10.5f, Ui.SUB, false);
        LinearLayout.LayoutParams hintLp = Ui.lp(MATCH, WRAP);
        hintLp.topMargin = dp(2);
        hintLp.leftMargin = dp(1);
        card.addView(hint, hintLp);

        ScrollView sv = new ScrollView(this);
        sv.setVerticalScrollBarEnabled(false);
        sv.setClipToPadding(false);
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(0, dp(4), 0, 0);
        if (list.isEmpty()) {
            TextView empty = Ui.tv(this, "暂无事项\n点右上角 + 添加", 11f, Ui.MUTED, false);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(0, dp(18), 0, dp(18));
            body.addView(empty, Ui.lp(MATCH, WRAP));
        } else {
            for (TaskItem t : list) {
                body.addView(buildTaskRow(t, q));
            }
        }
        sv.addView(body, new ScrollView.LayoutParams(MATCH, WRAP));
        LinearLayout.LayoutParams svLp = Ui.lp(MATCH, 0, 1f);
        svLp.topMargin = dp(4);
        card.addView(sv, svLp);
        return card;
    }

    private View buildTaskRow(final TaskItem t, final int q) {
        final int color = Ui.Q_COLORS[q];
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(2), dp(7), dp(2), dp(7));
        setRowRipple(row);

        final TextView check = new TextView(this);
        check.setGravity(Gravity.CENTER);
        check.setTextSize(11);
        check.setTextColor(Color.WHITE);
        check.setIncludeFontPadding(false);
        check.setText(t.done ? "✓" : "");
        if (t.done) {
            check.setBackground(Ui.round(this, color, 100));
        } else {
            check.setBackground(Ui.roundStroke(this, Ui.CARD, withAlpha(color, 170), 1.5f, 100));
        }
        check.setClickable(true);
        check.setFocusable(true);
        check.setOnClickListener(v -> {
            store.toggleTask(t);
            refreshAll();
        });
        row.addView(check, Ui.lp(dp(19), dp(19)));

        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams colLp = Ui.lp(0, WRAP, 1f);
        colLp.leftMargin = dp(8);
        row.addView(col, colLp);

        TextView title = Ui.tv(this, t.title, 13f, t.done ? Ui.SUB : Ui.INK, !t.done);
        title.setMaxLines(2);
        title.setEllipsize(android.text.TextUtils.TruncateAt.END);
        if (t.done) {
            title.setPaintFlags(title.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        col.addView(title, Ui.lp(MATCH, WRAP));

        String dueText = Ui.dueLabel(t.dueDate, t.done);
        List<Goal> linked = t.done ? new ArrayList<>() : store.goalsLinkedToTask(t.id);
        if (!dueText.isEmpty() || !linked.isEmpty()) {
            LinearLayout meta = new LinearLayout(this);
            meta.setOrientation(LinearLayout.HORIZONTAL);
            meta.setGravity(Gravity.CENTER_VERTICAL);
            LinearLayout.LayoutParams metaLp = Ui.lp(MATCH, WRAP);
            metaLp.topMargin = dp(2);
            col.addView(meta, metaLp);
            if (!dueText.isEmpty()) {
                boolean overdue = Ui.isOverdue(t.dueDate, t.done);
                meta.addView(Ui.tv(this, dueText, 10.5f, overdue ? Ui.RED : Ui.SUB, overdue));
            }
            if (!linked.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < linked.size(); i++) {
                    if (i > 0) {
                        sb.append("、");
                    }
                    sb.append(linked.get(i).title);
                }
                TextView goalTv = Ui.tv(this, "→ " + sb, 10.5f, Ui.PRIMARY, false);
                goalTv.setMaxLines(1);
                goalTv.setEllipsize(android.text.TextUtils.TruncateAt.END);
                LinearLayout.LayoutParams glp = Ui.lp(0, WRAP, 1f);
                glp.leftMargin = dueText.isEmpty() ? 0 : dp(6);
                meta.addView(goalTv, glp);
            }
        }

        row.setOnClickListener(v -> showTaskDialog(t, t.quadrant));
        return row;
    }

    private static final int REQ_IMPORT = 4201;

    private void pickImportFile() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        try {
            startActivityForResult(intent, REQ_IMPORT);
        } catch (Exception e) {
            toast("无法打开文件选择器");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQ_IMPORT) {
            return;
        }
        if (resultCode != RESULT_OK || data == null || data.getData() == null) {
            return;
        }
        InputStream in = null;
        try {
            in = getContentResolver().openInputStream(data.getData());
            if (in == null) {
                throw new IllegalStateException("无法读取文件");
            }
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            int total = 0;
            while ((n = in.read(buf)) != -1) {
                total += n;
                if (total > 20 * 1024 * 1024) {
                    throw new IllegalStateException("文件过大");
                }
                bos.write(buf, 0, n);
            }
            String raw = new String(bos.toByteArray(), StandardCharsets.UTF_8);
            promptImportMode(raw);
        } catch (Exception e) {
            new AlertDialog.Builder(this)
                    .setTitle("读取失败")
                    .setMessage("无法读取所选文件，请重新选择从「时序」或「四象」导出的 JSON 文件。")
                    .setPositiveButton("知道了", null)
                    .show();
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (Exception ignored) {
                }
            }
        }
    }

    private void promptImportMode(final String raw) {
        new AlertDialog.Builder(this)
                .setTitle("选择导入方式")
                .setMessage("覆盖：先清空时象现有的事项、目标、时间记录与联系，再导入备份，适合首次迁移。\n\n合并：保留现有内容，追加备份数据并自动跳过重复记录。")
                .setItems(new String[]{"覆盖当前数据（推荐首次迁移）", "合并到当前数据"}, (d, which) -> performImport(raw, which == 0))
                .setNegativeButton("取消", null)
                .show();
    }

    private void performImport(String raw, boolean replace) {
        try {
            Migrator.Result result = Migrator.importJson(store, raw, replace);
            refreshAll();
            final String source = result.source;
            new AlertDialog.Builder(this)
                    .setTitle("导入完成")
                    .setMessage(result.summary())
                    .setPositiveButton("去查看", (d, w) -> showTab("时序".equals(source) ? 2 : 0))
                    .setNegativeButton("关闭", null)
                    .show();
        } catch (Exception e) {
            String msg = e.getMessage();
            if (msg == null || msg.trim().isEmpty()) {
                msg = "文件格式不正确，请选择从「时序」或「四象」导出的 JSON 备份。";
            }
            new AlertDialog.Builder(this)
                    .setTitle("导入失败")
                    .setMessage(msg)
                    .setPositiveButton("知道了", null)
                    .show();
        }
    }

    // ---------------------------------------------------------------------
    // 目标页
    // ---------------------------------------------------------------------

    private LinearLayout buildGoalPage() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);

        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(dp(20), dp(12), dp(20), dp(8));
        head.addView(buildPageTitle("目标", "长期方向 · 短期行动 · 进度可追踪"), Ui.lp(0, WRAP, 1f));
        TextView importBtn = Ui.outlineButton(this, "导入", Ui.PRIMARY, 12.5f);
        importBtn.setPadding(dp(11), dp(9), dp(11), dp(9));
        importBtn.setOnClickListener(v -> pickImportFile());
        LinearLayout.LayoutParams ilp = Ui.lp(WRAP, WRAP);
        ilp.rightMargin = dp(6);
        head.addView(importBtn, ilp);
        TextView add = Ui.button(this, "＋ 新建", Ui.PRIMARY, Color.WHITE, 12.5f);
        add.setOnClickListener(v -> showGoalDialog(null));
        head.addView(add);
        page.addView(head, Ui.lp(MATCH, WRAP));

        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(true);
        sv.setClipToPadding(false);
        sv.setVerticalScrollBarEnabled(false);
        goalContainer = new LinearLayout(this);
        goalContainer.setOrientation(LinearLayout.VERTICAL);
        goalContainer.setPadding(dp(20), dp(4), dp(20), dp(26));
        sv.addView(goalContainer, new ScrollView.LayoutParams(MATCH, WRAP));
        page.addView(sv, Ui.lp(MATCH, 0, 1f));
        return page;
    }

    private void renderGoals() {
        if (goalContainer == null) {
            return;
        }
        goalContainer.removeAllViews();

        int longCount = 0;
        int shortCount = 0;
        double progressSum = 0;
        for (Goal g : store.goals()) {
            if (g.type == Goal.LONG) {
                longCount++;
            } else {
                shortCount++;
            }
            progressSum += g.progress();
        }
        int avg = store.goals().isEmpty() ? 0 : (int) Math.round(progressSum / store.goals().size() * 100);

        LinearLayout stats = new LinearLayout(this);
        stats.setOrientation(LinearLayout.HORIZONTAL);
        stats.setGravity(Gravity.CENTER_VERTICAL);
        stats.setBackground(Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 20));
        stats.setPadding(dp(6), dp(14), dp(6), dp(14));
        stats.addView(buildStatColumn(String.valueOf(longCount), "长期目标", Ui.PURPLE), Ui.lp(0, WRAP, 1f));
        stats.addView(buildVLine());
        stats.addView(buildStatColumn(String.valueOf(shortCount), "短期目标", Ui.SKY), Ui.lp(0, WRAP, 1f));
        stats.addView(buildVLine());
        stats.addView(buildStatColumn(avg + "%", "平均进度", Ui.PRIMARY), Ui.lp(0, WRAP, 1f));
        goalContainer.addView(stats, Ui.lp(MATCH, WRAP));

        LinearLayout chips = new LinearLayout(this);
        chips.setOrientation(LinearLayout.HORIZONTAL);
        final String[] chipNames = {"全部", "长期目标", "短期目标"};
        final int[] chipValues = {-1, Goal.LONG, Goal.SHORT};
        for (int i = 0; i < chipNames.length; i++) {
            final int value = chipValues[i];
            boolean selected = goalFilter == value;
            TextView chip = Ui.tv(this, chipNames[i], 12f, selected ? Color.WHITE : Ui.SUB, selected);
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(dp(14), dp(7), dp(14), dp(7));
            chip.setClickable(true);
            chip.setFocusable(true);
            if (selected) {
                Ui.ripple(chip, Ui.round(this, Ui.INK, 100));
            } else {
                Ui.ripple(chip, Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 100));
            }
            chip.setOnClickListener(v -> {
                if (goalFilter != value) {
                    goalFilter = value;
                    renderGoals();
                }
            });
            LinearLayout.LayoutParams clp = Ui.lp(WRAP, WRAP);
            clp.rightMargin = dp(8);
            chips.addView(chip, clp);
        }
        LinearLayout.LayoutParams chipsLp = Ui.lp(MATCH, WRAP);
        chipsLp.topMargin = dp(14);
        goalContainer.addView(chips, chipsLp);

        List<Goal> filtered = new ArrayList<>();
        for (Goal g : store.goals()) {
            if (goalFilter == -1 || g.type == goalFilter) {
                filtered.add(g);
            }
        }
        if (filtered.isEmpty()) {
            LinearLayout empty = new LinearLayout(this);
            empty.setOrientation(LinearLayout.VERTICAL);
            empty.setGravity(Gravity.CENTER);
            empty.setBackground(Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 20));
            empty.setPadding(dp(18), dp(26), dp(18), dp(26));
            String msg;
            if (store.goals().isEmpty()) {
                msg = "还没有目标\n把想做的事拆成长期方向和短期行动";
            } else if (goalFilter == Goal.LONG) {
                msg = "还没有长期目标";
            } else {
                msg = "还没有短期目标";
            }
            TextView tv = Ui.tv(this, msg, 12.5f, Ui.SUB, false);
            tv.setGravity(Gravity.CENTER);
            empty.addView(tv, Ui.lp(MATCH, WRAP));
            TextView btn = Ui.button(this, "创建目标", Ui.PRIMARY, Color.WHITE, 12.5f);
            LinearLayout.LayoutParams blp = Ui.lp(WRAP, WRAP);
            blp.topMargin = dp(14);
            empty.addView(btn, blp);
            btn.setOnClickListener(v -> showGoalDialog(null));
            LinearLayout.LayoutParams elp = Ui.lp(MATCH, WRAP);
            elp.topMargin = dp(14);
            goalContainer.addView(empty, elp);
            return;
        }
        for (Goal g : filtered) {
            LinearLayout.LayoutParams glp = Ui.lp(MATCH, WRAP);
            glp.topMargin = dp(12);
            goalContainer.addView(buildGoalCard(g), glp);
        }
    }

    private View buildStatColumn(String value, String label, int color) {
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setGravity(Gravity.CENTER);
        TextView v = Ui.tv(this, value, 20f, color, true);
        v.setGravity(Gravity.CENTER);
        col.addView(v);
        TextView l = Ui.tv(this, label, 10.5f, Ui.SUB, false);
        l.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams lp = Ui.lp(WRAP, WRAP);
        lp.topMargin = dp(2);
        col.addView(l, lp);
        return col;
    }

    private View buildVLine() {
        View v = new View(this);
        v.setBackgroundColor(Ui.LINE);
        v.setLayoutParams(new LinearLayout.LayoutParams(Math.max(1, dp(0.8f)), dp(28)));
        return v;
    }

    private View buildGoalCard(final Goal g) {
        final boolean done = g.isDone();
        final boolean isLong = g.type == Goal.LONG;
        final int typeColor = isLong ? Ui.PURPLE : Ui.SKY;
        final int typeDark = isLong ? Ui.PURPLE_DARK : Ui.SKY_DARK;
        final int typeSoft = isLong ? Ui.PURPLE_SOFT : Ui.SKY_SOFT;
        final int barColor = done ? Ui.GREEN : typeColor;

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 20));
        card.setPadding(dp(16), dp(14), dp(16), dp(14));
        card.setClickable(true);
        card.setFocusable(true);
        card.setOnClickListener(v -> showGoalDetail(g.id));

        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);
        top.addView(Ui.pill(this, isLong ? "长期目标" : "短期目标", typeSoft, typeDark, 10.5f));
        if (done) {
            TextView donePill = Ui.pill(this, "已达成", Ui.GREEN_SOFT, Ui.GREEN, 10.5f);
            LinearLayout.LayoutParams dlp = Ui.lp(WRAP, WRAP);
            dlp.leftMargin = dp(6);
            top.addView(donePill, dlp);
        }
        top.addView(new View(this), Ui.lp(0, 1, 1f));
        top.addView(Ui.tv(this, (int) Math.round(g.progress() * 100) + "%", 14f, barColor, true));
        card.addView(top, Ui.lp(MATCH, WRAP));

        TextView title = Ui.tv(this, g.title, 16f, Ui.INK, true);
        title.setMaxLines(2);
        title.setEllipsize(android.text.TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams tlp = Ui.lp(MATCH, WRAP);
        tlp.topMargin = dp(8);
        card.addView(title, tlp);

        if (g.desc != null && !g.desc.isEmpty()) {
            TextView desc = Ui.tv(this, g.desc, 12f, Ui.SUB, false);
            desc.setMaxLines(2);
            desc.setEllipsize(android.text.TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams dlp = Ui.lp(MATCH, WRAP);
            dlp.topMargin = dp(4);
            card.addView(desc, dlp);
        }

        ProgressBar bar = makeProgressBar(barColor, g.progress());
        LinearLayout.LayoutParams blp = Ui.lp(MATCH, dp(7));
        blp.topMargin = dp(12);
        card.addView(bar, blp);

        LinearLayout numbers = new LinearLayout(this);
        numbers.setOrientation(LinearLayout.HORIZONTAL);
        numbers.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams nlp = Ui.lp(MATCH, WRAP);
        nlp.topMargin = dp(8);
        card.addView(numbers, nlp);
        TextView amountTv = Ui.tv(this, "当前 " + amount(g.current, g.unit) + " / " + amount(g.target, g.unit),
                12f, Ui.INK, false);
        numbers.addView(amountTv, Ui.lp(0, WRAP, 1f));
        boolean overdue = Ui.isOverdue(g.deadline, done);
        TextView deadlineTv = Ui.tv(this, goalDeadlineText(g), 11f, overdue ? Ui.RED : Ui.SUB, overdue);
        numbers.addView(deadlineTv);

        TimeUtil.Range weekRange = TimeUtil.range(TimeUtil.WEEK, LocalDate.now());
        long invested = store.totalForGoal(g.id, weekRange.startMs, weekRange.endMs);
        if (invested > 0 || g.weeklyTargetMinutes > 0) {
            String timeText = "本周投入 " + TimeUi.duration(invested);
            if (g.weeklyTargetMinutes > 0) {
                timeText += " / 目标 " + TimeUi.duration(g.weeklyTargetMinutes * 60000L);
            }
            TextView timeTv = Ui.tv(this, timeText, 11.5f, Ui.SUB, false);
            LinearLayout.LayoutParams tl = Ui.lp(MATCH, WRAP);
            tl.topMargin = dp(6);
            card.addView(timeTv, tl);
        }

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        actions.setGravity(Gravity.END);
        LinearLayout.LayoutParams alp = Ui.lp(MATCH, WRAP);
        alp.topMargin = dp(12);
        card.addView(actions, alp);
        TextView progressBtn = Ui.button(this, "记录进展", typeSoft, typeDark, 12f);
        progressBtn.setPadding(dp(13), dp(7), dp(13), dp(7));
        progressBtn.setOnClickListener(v -> showProgressDialog(g.id));
        actions.addView(progressBtn);
        TextView editBtn = Ui.outlineButton(this, "编辑", Ui.SUB, 12f);
        editBtn.setPadding(dp(13), dp(7), dp(13), dp(7));
        LinearLayout.LayoutParams elp = Ui.lp(WRAP, WRAP);
        elp.leftMargin = dp(8);
        editBtn.setOnClickListener(v -> showGoalDialog(g));
        actions.addView(editBtn, elp);
        return card;
    }

    private String goalDeadlineText(Goal g) {
        if (g.deadline == null || g.deadline.isEmpty()) {
            return "未设截止";
        }
        if (g.isDone()) {
            return "已完成";
        }
        if (Ui.isOverdue(g.deadline, false)) {
            return "已截止 " + Ui.dateShort(g.deadline);
        }
        if (Store.dateAfterDays(0).equals(g.deadline)) {
            return "今天截止";
        }
        return "截止 " + Ui.dateShort(g.deadline);
    }

    private ProgressBar makeProgressBar(int color, double progress) {
        ProgressBar pb = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        pb.setMax(1000);
        pb.setProgress((int) Math.round(progress * 1000));
        pb.setProgressTintList(ColorStateList.valueOf(color));
        pb.setProgressBackgroundTintList(ColorStateList.valueOf(0xFFEDEFF5));
        pb.setMinimumHeight(dp(7));
        pb.setMaxHeight(dp(7));
        return pb;
    }

    // ---------------------------------------------------------------------
    // 思维导图页
    // ---------------------------------------------------------------------

    private LinearLayout buildMapPage() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);

        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(dp(20), dp(12), dp(20), dp(6));
        head.addView(buildPageTitle("思维导图", "关系网与时间树，两种视角看规划"), Ui.lp(0, WRAP, 1f));
        mapAddButton = Ui.button(this, "＋ 联系", Ui.PRIMARY, Color.WHITE, 12.5f);
        mapAddButton.setOnClickListener(v -> showLinkDialog(null));
        head.addView(mapAddButton);
        page.addView(head, Ui.lp(MATCH, WRAP));

        LinearLayout modeRow = new LinearLayout(this);
        modeRow.setOrientation(LinearLayout.HORIZONTAL);
        modeRow.setPadding(dp(20), 0, dp(20), dp(6));
        mapRelTab = Ui.tv(this, "关系导图", 12.5f, Ui.SUB, false);
        mapTimeTab = Ui.tv(this, "时间导图", 12.5f, Ui.SUB, false);
        TextView[] modeTabs = {mapRelTab, mapTimeTab};
        for (int i = 0; i < 2; i++) {
            final int mode = i;
            TextView tab = modeTabs[i];
            tab.setGravity(Gravity.CENTER);
            tab.setPadding(dp(4), dp(8), dp(4), dp(8));
            tab.setClickable(true);
            tab.setFocusable(true);
            tab.setOnClickListener(v -> setMapMode(mode));
            LinearLayout.LayoutParams tlp = Ui.lp(0, WRAP, 1f);
            tlp.setMargins(dp(3), 0, dp(3), 0);
            modeRow.addView(tab, tlp);
        }
        page.addView(modeRow, Ui.lp(MATCH, WRAP));

        relationWrap = new LinearLayout(this);
        relationWrap.setOrientation(LinearLayout.VERTICAL);

        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.HORIZONTAL);
        info.setGravity(Gravity.CENTER_VERTICAL);
        info.setPadding(dp(20), 0, dp(12), dp(2));
        mapStats = Ui.tv(this, "0 个节点 · 0 条联系", 11.5f, Ui.SUB, false);
        info.addView(mapStats, Ui.lp(0, WRAP, 1f));
        TextView relayout = Ui.tv(this, "重新布局", 12f, Ui.PRIMARY, true);
        relayout.setPadding(dp(8), dp(6), dp(8), dp(6));
        relayout.setClickable(true);
        relayout.setOnClickListener(v -> {
            mapView.setGraph(store.tasks(), store.goals(), store.links(), true);
            refreshMapInfo();
            toast("已重新布局");
        });
        info.addView(relayout);
        TextView reset = Ui.tv(this, "重置视图", 12f, Ui.SUB, true);
        reset.setPadding(dp(8), dp(6), dp(8), dp(6));
        reset.setClickable(true);
        reset.setOnClickListener(v -> mapView.resetView());
        info.addView(reset);
        relationWrap.addView(info, Ui.lp(MATCH, WRAP));

        FrameLayout card = new FrameLayout(this);
        card.setBackground(Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 22));
        card.setClipToOutline(true);

        mapView = new MindMapView(this);
        card.addView(mapView, new FrameLayout.LayoutParams(MATCH, MATCH));
        mapView.setOnNodeTapListener(id -> {
            if (id == null || id.isEmpty()) {
                showMapIntroDialog();
            } else {
                showNodeDialog(id);
            }
        });

        TextView hint = Ui.tv(this, "双指缩放 · 拖拽平移 · 点击节点查看", 10.5f, Ui.MUTED, false);
        FrameLayout.LayoutParams hintLp = new FrameLayout.LayoutParams(WRAP, WRAP,
                Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        hintLp.bottomMargin = dp(12);
        card.addView(hint, hintLp);

        LinearLayout.LayoutParams cardLp = new LinearLayout.LayoutParams(MATCH, 0, 1f);
        cardLp.setMargins(dp(16), dp(4), dp(16), dp(14));
        relationWrap.addView(card, cardLp);
        page.addView(relationWrap, Ui.lp(MATCH, 0, 1f));

        timeWrap = new LinearLayout(this);
        timeWrap.setOrientation(LinearLayout.VERTICAL);
        timeWrap.setVisibility(View.GONE);

        LinearLayout periodRow = new LinearLayout(this);
        periodRow.setOrientation(LinearLayout.HORIZONTAL);
        periodRow.setGravity(Gravity.CENTER_VERTICAL);
        periodRow.setPadding(dp(18), 0, dp(12), dp(4));
        String[] periods = {"全部", "今日", "本周", "本月", "今年"};
        for (int i = 0; i < periods.length; i++) {
            final int value = i;
            TextView chip = Ui.tv(this, periods[i], 11.5f, Ui.SUB, false);
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(0, dp(6), 0, dp(6));
            chip.setClickable(true);
            chip.setFocusable(true);
            chip.setOnClickListener(v -> {
                if (timeMapView != null) {
                    timeMapView.setPeriod(value);
                }
                styleTimePeriodChips(value);
            });
            timePeriodChips[i] = chip;
            LinearLayout.LayoutParams lp = Ui.lp(0, WRAP, 1f);
            lp.setMargins(dp(2), 0, dp(2), 0);
            periodRow.addView(chip, lp);
        }
        TextView timeReset = Ui.tv(this, "重置", 11.5f, Ui.PRIMARY, true);
        timeReset.setPadding(dp(8), dp(6), dp(4), dp(6));
        timeReset.setClickable(true);
        timeReset.setOnClickListener(v -> {
            if (timeMapView != null) {
                timeMapView.resetView();
            }
        });
        periodRow.addView(timeReset);
        timeWrap.addView(periodRow, Ui.lp(MATCH, WRAP));

        FrameLayout timeCard = new FrameLayout(this);
        timeCard.setBackground(Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 22));
        timeCard.setClipToOutline(true);
        timeMapView = new TimeMapView(this, store);
        timeCard.addView(timeMapView, new FrameLayout.LayoutParams(MATCH, MATCH));
        TextView timeHint = Ui.tv(this, "点击目标展开事情 · 双指缩放 · 拖拽平移", 10.5f, Ui.MUTED, false);
        FrameLayout.LayoutParams thLp = new FrameLayout.LayoutParams(WRAP, WRAP,
                Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        thLp.bottomMargin = dp(12);
        timeCard.addView(timeHint, thLp);
        LinearLayout.LayoutParams timeCardLp = new LinearLayout.LayoutParams(MATCH, 0, 1f);
        timeCardLp.setMargins(dp(16), dp(4), dp(16), dp(14));
        timeWrap.addView(timeCard, timeCardLp);
        page.addView(timeWrap, Ui.lp(MATCH, 0, 1f));

        styleMapTabs();
        styleTimePeriodChips(0);
        return page;
    }

    private void setMapMode(int mode) {
        mapMode = mode;
        if (relationWrap != null) {
            relationWrap.setVisibility(mode == 0 ? View.VISIBLE : View.GONE);
        }
        if (timeWrap != null) {
            timeWrap.setVisibility(mode == 1 ? View.VISIBLE : View.GONE);
        }
        if (mapAddButton != null) {
            mapAddButton.setVisibility(mode == 0 ? View.VISIBLE : View.GONE);
        }
        styleMapTabs();
        if (mode == 1 && timeMapView != null) {
            timeMapView.refreshData();
        }
    }

    private void styleMapTabs() {
        if (mapRelTab == null || mapTimeTab == null) {
            return;
        }
        boolean rel = mapMode == 0;
        mapRelTab.setTextColor(rel ? Color.WHITE : Ui.SUB);
        mapRelTab.setTypeface(rel ? Ui.medium() : Typeface.DEFAULT);
        mapRelTab.setBackground(rel ? Ui.round(this, Ui.PRIMARY, 12)
                : Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 12));
        mapTimeTab.setTextColor(rel ? Ui.SUB : Color.WHITE);
        mapTimeTab.setTypeface(rel ? Typeface.DEFAULT : Ui.medium());
        mapTimeTab.setBackground(rel ? Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 12)
                : Ui.round(this, Ui.PRIMARY, 12));
    }

    private void styleTimePeriodChips(int selected) {
        for (int i = 0; i < timePeriodChips.length; i++) {
            TextView chip = timePeriodChips[i];
            if (chip == null) {
                continue;
            }
            boolean sel = i == selected;
            chip.setTextColor(sel ? Ui.PRIMARY_DARK : Ui.SUB);
            chip.setTypeface(sel ? Ui.medium() : Typeface.DEFAULT);
            chip.setBackground(sel ? Ui.round(this, Ui.PRIMARY_SOFT, 9) : Ui.round(this, Ui.CARD, 9));
        }
    }

    private void refreshMap() {
        if (mapView == null) {
            return;
        }
        mapView.setGraph(store.tasks(), store.goals(), store.links(), false);
        if (timeMapView != null) {
            timeMapView.refreshData();
        }
        refreshMapInfo();
    }

    private void refreshMapInfo() {
        if (mapStats != null) {
            int nodes = store.tasks().size() + store.goals().size();
            mapStats.setText(nodes + " 个节点 · " + store.links().size() + " 条联系");
        }
    }

    private void showMapIntroDialog() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(12), dp(20), dp(4));
        TextView tv = Ui.tv(this,
                "关系导图：中心是「时象」总览，外围是所有的长期目标、短期目标和四象限事项。\n\n"
                        + "· 颜色：目标按自定义颜色显示，事项按所属象限着色，灰色表示已完成。\n"
                        + "· 连线：标签为「推进」「属于」「支撑」「依赖」「参考」等；没有联系的内容会自动连到中心。\n"
                        + "· 点击节点可查看详情、编辑或继续添加联系；双指缩放，单指拖拽平移。\n\n"
                        + "时间导图：按目标汇总时间投入，点击目标可展开预设事情；顶部可切换全部 / 今日 / 本周 / 本月 / 今年。",
                13f, Ui.SUB, false);
        tv.setLineSpacing(dp(4), 1f);
        box.addView(tv);
        new AlertDialog.Builder(this)
                .setTitle("关于这张导图")
                .setView(box)
                .setPositiveButton("知道了", null)
                .show();
    }

    // ---------------------------------------------------------------------
    // 底部导航与刷新
    // ---------------------------------------------------------------------

    private View buildBottomNav() {
        LinearLayout wrapper = new LinearLayout(this);
        wrapper.setOrientation(LinearLayout.VERTICAL);
        wrapper.setBackgroundColor(Ui.CARD);
        wrapper.setElevation(dp(6));
        wrapper.addView(Ui.divider(this));

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(dp(8), dp(6), dp(8), dp(6));
        String[] labels = {"四象限", "目标", "记录", "导图", "复盘"};
        int[] icons = {R.drawable.ic_quad, R.drawable.ic_goal, R.drawable.ic_timer,
                R.drawable.ic_map, R.drawable.ic_chart};
        for (int i = 0; i < 5; i++) {
            final int index = i;
            LinearLayout item = new LinearLayout(this);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER);
            item.setPadding(0, dp(4), 0, dp(4));
            item.setClickable(true);
            item.setFocusable(true);
            item.setBackground(new RippleDrawable(ColorStateList.valueOf(0x16000000), null,
                    Ui.round(this, Color.BLACK, 16)));
            ImageView iv = new ImageView(this);
            iv.setImageResource(icons[i]);
            item.addView(iv, Ui.lp(dp(22), dp(22)));
            TextView tv = Ui.tv(this, labels[i], 10f, Ui.SUB, false);
            LinearLayout.LayoutParams tvLp = Ui.lp(WRAP, WRAP);
            tvLp.topMargin = dp(3);
            item.addView(tv, tvLp);
            item.setOnClickListener(v -> showTab(index));
            row.addView(item, Ui.lp(0, WRAP, 1f));
            navIcons[i] = iv;
            navLabels[i] = tv;
        }
        wrapper.addView(row, Ui.lp(MATCH, WRAP));
        return wrapper;
    }

    private void updateNavStyle() {
        for (int i = 0; i < navLabels.length; i++) {
            boolean selected = i == currentTab;
            int color = selected ? Ui.PRIMARY : 0xFF9A9EAC;
            if (navIcons[i] != null) {
                navIcons[i].setColorFilter(color, PorterDuff.Mode.SRC_IN);
            }
            if (navLabels[i] != null) {
                navLabels[i].setTextColor(color);
                navLabels[i].setTypeface(selected ? Ui.medium() : Typeface.DEFAULT);
            }
        }
    }

    private void showTab(int index) {
        currentTab = index;
        quadrantPage.setVisibility(index == 0 ? View.VISIBLE : View.GONE);
        goalPage.setVisibility(index == 1 ? View.VISIBLE : View.GONE);
        recordPage.setVisibility(index == 2 ? View.VISIBLE : View.GONE);
        mapPage.setVisibility(index == 3 ? View.VISIBLE : View.GONE);
        statsPage.setVisibility(index == 4 ? View.VISIBLE : View.GONE);
        updateNavStyle();
        if (index == 0) {
            renderQuadrants();
        } else if (index == 1) {
            renderGoals();
        } else if (index == 2) {
            renderRecordPage();
        } else if (index == 3) {
            refreshMap();
        } else {
            renderStatsPage();
        }
    }

    void refreshAll() {
        renderQuadrants();
        renderGoals();
        if (recordPage != null) {
            renderRecordPage();
        }
        refreshMap();
        if (currentTab == 4 && statsPage != null) {
            renderStatsPage();
        }
    }

    // ---------------------------------------------------------------------
    // 时间记录页
    // ---------------------------------------------------------------------

    private void renderRecordPage() {
        if (recordPage == null) {
            return;
        }
        tickingView = null;
        recordPage.removeAllViews();
        recordPage.addView(buildRecordView(), new FrameLayout.LayoutParams(MATCH, MATCH));
    }

    private ScrollView buildRecordView() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout body = TimeUi.column(this);
        int pad = TimeUi.dp(this, 20);
        body.setPadding(pad, TimeUi.dp(this, 12), pad, TimeUi.dp(this, 28));
        scroll.addView(body, new ScrollView.LayoutParams(MATCH, WRAP));

        Store.Active active = store.active();
        TimeUtil.Range today = TimeUtil.range(TimeUtil.DAY, LocalDate.now());
        List<Store.Entry> todayEntries = store.entries(today.startMs, today.endMs);

        body.addView(TimeUi.bold(this, "记录", 25, TimeUi.INK));
        TimeUi.add(body, TimeUi.text(this, TimeUtil.today(), 12, TimeUi.MUTED), -1, -2, 0, 2, 0, 0);

        LinearLayout summary = TimeUi.card(this);
        summary.setBackground(TimeUi.rounded(TimeUi.PRIMARY, 20, this));
        LinearLayout summaryRow = TimeUi.row(this);
        LinearLayout totalBox = TimeUi.column(this);
        totalBox.addView(TimeUi.text(this, "今日已投入", 12, Color.parseColor("#D7D9FF")));
        TextView total = TimeUi.bold(this, TimeUi.duration(store.total(today.startMs, today.endMs)), 27, Color.WHITE);
        TimeUi.add(totalBox, total, -1, -2, 0, 4, 0, 0);
        summaryRow.addView(totalBox, new LinearLayout.LayoutParams(0, WRAP, 1));
        TextView count = TimeUi.text(this, todayEntries.size() + " 次记录", 12, TimeUi.PRIMARY_DARK);
        count.setPadding(dp(11), dp(6), dp(11), dp(6));
        count.setBackground(TimeUi.rounded(0xFFE4E6FF, 30, this));
        summaryRow.addView(count);
        summary.addView(summaryRow);
        LinearLayout.LayoutParams sumLp = new LinearLayout.LayoutParams(MATCH, WRAP);
        sumLp.topMargin = dp(12);
        body.addView(summary, sumLp);

        LinearLayout timerCard = TimeUi.card(this);
        if (active == null) {
            buildTimerSetup(timerCard);
        } else {
            buildRunningTimer(timerCard, active);
        }
        TimeUi.add(body, timerCard, -1, -2, 0, 14, 0, 0);

        if (active == null) {
            TimeUi.add(body, TimeUi.bold(this, "快速开始", 17, TimeUi.INK), -1, -2, 0, 22, 0, 2);
            TimeUi.add(body, TimeUi.text(this, "点击预设事情，立即开始记录", 12, TimeUi.MUTED), -1, -2, 0, 0, 0, 10);
            HorizontalScrollView horizontal = new HorizontalScrollView(this);
            horizontal.setHorizontalScrollBarEnabled(false);
            LinearLayout chips = TimeUi.row(this);
            int added = 0;
            for (Goal goal : store.goals()) {
                for (String activity : goal.activities) {
                    if (added++ >= 12) {
                        break;
                    }
                    TextView chip = TimeUi.chip(this, activity, goal.color);
                    chip.setClickable(true);
                    chip.setOnClickListener(v -> startTimer(activity, goal.id));
                    TimeUi.add(chips, chip, -2, -2, 0, 0, 8, 0);
                }
                if (added >= 12) {
                    break;
                }
            }
            horizontal.addView(chips);
            body.addView(horizontal, new LinearLayout.LayoutParams(MATCH, WRAP));
        }

        LinearLayout recentHeader = TimeUi.row(this);
        TextView recentTitle = TimeUi.bold(this, "最近记录", 17, TimeUi.INK);
        recentHeader.addView(recentTitle, new LinearLayout.LayoutParams(0, WRAP, 1));
        recentHeader.addView(TimeUi.text(this, "点击可编辑", 12, TimeUi.MUTED));
        TimeUi.add(body, recentHeader, -1, -2, 0, 24, 0, 10);
        List<Store.Entry> entries = store.entries();
        if (entries.isEmpty()) {
            LinearLayout empty = TimeUi.card(this);
            TextView emptyTitle = TimeUi.bold(this, "第一段时光，等你记录", 16, TimeUi.INK);
            emptyTitle.setGravity(Gravity.CENTER);
            empty.addView(emptyTitle);
            TextView emptyText = TimeUi.text(this, "完成计时或手动补录后，记录会出现在这里。", 13, TimeUi.MUTED);
            emptyText.setGravity(Gravity.CENTER);
            TimeUi.add(empty, emptyText, -1, -2, 0, 7, 0, 0);
            body.addView(empty);
        } else {
            int limit = Math.min(12, entries.size());
            for (int i = 0; i < limit; i++) {
                View item = buildTimeEntryRow(entries.get(i));
                TimeUi.add(body, item, -1, -2, 0, 0, 0, 9);
            }
        }
        return scroll;
    }

    private void buildTimerSetup(LinearLayout card) {
        card.addView(TimeUi.bold(this, "此刻，你在做什么？", 19, TimeUi.INK));
        TimeUi.add(card, TimeUi.text(this, "给这段时间一个名字，再归入一个目标。", 12.5f, TimeUi.MUTED),
                -1, -2, 0, 5, 0, 14);

        final List<Goal> goals = store.goals();
        final AutoCompleteTextView activityInput = new AutoCompleteTextView(this);
        activityInput.setTextSize(15);
        activityInput.setTextColor(TimeUi.INK);
        activityInput.setHintTextColor(0xFFA4A8B5);
        activityInput.setHint("例如：刷题、跑步、背单词");
        activityInput.setSingleLine(true);
        activityInput.setThreshold(1);
        activityInput.setPadding(TimeUi.dp(this, 14), 0, TimeUi.dp(this, 14), 0);
        activityInput.setBackground(TimeUi.rounded(0xFFF7F8FC, 12, this));
        TimeUi.add(card, activityInput, -1, 52, 0, 0, 0, 11);

        final Spinner goalSpinner = new Spinner(this);
        ArrayList<String> names = new ArrayList<>();
        for (Goal goal : goals) {
            names.add(goal.title);
        }
        ArrayAdapter<String> goalAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, names);
        goalAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        goalSpinner.setAdapter(goalAdapter);
        goalSpinner.setBackground(TimeUi.outlined(Color.WHITE, TimeUi.LINE, 12, this));
        goalSpinner.setPadding(TimeUi.dp(this, 10), 0, TimeUi.dp(this, 10), 0);
        TimeUi.add(card, goalSpinner, -1, 50, 0, 0, 0, 14);
        goalSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (goals.isEmpty() || position < 0 || position >= goals.size()) {
                    return;
                }
                ArrayAdapter<String> suggestions = new ArrayAdapter<>(MainActivity.this,
                        android.R.layout.simple_dropdown_item_1line,
                        store.activityNames(goals.get(position).id));
                activityInput.setAdapter(suggestions);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        if (goals.isEmpty()) {
            TimeUi.add(card, TimeUi.text(this, "还没有目标，先创建一个目标，再开始记录时间。", 12,
                    TimeUi.MUTED), -1, -2, 0, 0, 0, 10);
        }

        LinearLayout actions = TimeUi.row(this);
        TextView start = TimeUi.button(this, "开始计时", TimeUi.PRIMARY, Color.WHITE);
        start.setOnClickListener(v -> {
            if (goals.isEmpty()) {
                TimeUi.toast(this, "请先创建一个目标");
                return;
            }
            String title = activityInput.getText().toString().trim();
            if (title.isEmpty()) {
                activityInput.setError("请填写正在做的事情");
                return;
            }
            startTimer(title, goals.get(goalSpinner.getSelectedItemPosition()).id);
        });
        actions.addView(start, new LinearLayout.LayoutParams(0, TimeUi.dp(this, 50), 1));
        TextView manual = TimeUi.button(this, "手动补录", TimeUi.PALE, TimeUi.PRIMARY);
        manual.setOnClickListener(v -> TimeEditDialogs.entry(this, null));
        LinearLayout.LayoutParams manualParams = new LinearLayout.LayoutParams(0, TimeUi.dp(this, 50), 1);
        manualParams.leftMargin = TimeUi.dp(this, 10);
        actions.addView(manual, manualParams);
        card.addView(actions);
    }

    private void buildRunningTimer(LinearLayout card, Store.Active active) {
        Goal goal = store.findGoal(active.goalId);
        int color = goal == null ? TimeUi.PRIMARY : goal.color;
        LinearLayout status = TimeUi.row(this);
        View dot = new View(this);
        dot.setBackground(TimeUi.rounded(active.running ? color : TimeUi.GOLD, 20, this));
        status.addView(dot, new LinearLayout.LayoutParams(TimeUi.dp(this, 9), TimeUi.dp(this, 9)));
        TextView statusText = TimeUi.bold(this, active.running ? "正在记录" : "已暂停", 13, color);
        TimeUi.add(status, statusText, -2, -2, 7, 0, 0, 0);
        card.addView(status);
        TimeUi.add(card, TimeUi.bold(this, active.title, 22, TimeUi.INK), -1, -2, 0, 12, 0, 2);
        card.addView(TimeUi.text(this, goal == null ? "未分类" : goal.title, 13, TimeUi.MUTED));
        tickingView = TimeUi.bold(this, TimeUi.clock(active.elapsed(System.currentTimeMillis())), 40, TimeUi.INK);
        tickingView.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
        tickingView.setGravity(Gravity.CENTER);
        TimeUi.add(card, tickingView, -1, -2, 0, 14, 0, 3);
        TextView since = TimeUi.text(this, "开始于 " + TimeUi.dateTime(active.startedAt), 12, TimeUi.MUTED);
        since.setGravity(Gravity.CENTER);
        card.addView(since);

        LinearLayout actions = TimeUi.row(this);
        TextView pause = TimeUi.button(this, active.running ? "暂停" : "继续", TimeUi.PALE, TimeUi.PRIMARY);
        pause.setOnClickListener(v -> togglePause());
        actions.addView(pause, new LinearLayout.LayoutParams(0, TimeUi.dp(this, 50), 1));
        TextView finish = TimeUi.button(this, "完成并保存", TimeUi.PRIMARY, Color.WHITE);
        finish.setOnClickListener(v -> finishTimer());
        LinearLayout.LayoutParams finishParams = new LinearLayout.LayoutParams(0, TimeUi.dp(this, 50), 1.5f);
        finishParams.leftMargin = TimeUi.dp(this, 10);
        actions.addView(finish, finishParams);
        TimeUi.add(card, actions, -1, -2, 0, 18, 0, 0);
        TextView cancel = TimeUi.text(this, "放弃本次计时", 12, TimeUi.MUTED);
        cancel.setGravity(Gravity.CENTER);
        cancel.setPadding(0, dp(10), 0, dp(6));
        cancel.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("放弃本次计时？")
                .setMessage("本次经过的时间将不会保存。")
                .setNegativeButton("继续记录", null)
                .setPositiveButton("放弃", (d, w) -> {
                    store.saveActive(null);
                    refreshAll();
                }).show());
        card.addView(cancel);
    }

    private void startTimer(String title, String goalId) {
        if (store.active() != null) {
            toast("已有正在进行的计时");
            return;
        }
        Store.Active active = new Store.Active();
        active.title = title;
        active.goalId = goalId;
        active.startedAt = System.currentTimeMillis();
        active.resumedAt = active.startedAt;
        active.running = true;
        store.saveActive(active);
        if (currentTab != 2) {
            showTab(2);
        } else {
            refreshAll();
        }
    }

    private void togglePause() {
        Store.Active active = store.active();
        if (active == null) {
            return;
        }
        long now = System.currentTimeMillis();
        if (active.running) {
            active.accumulatedMs = active.elapsed(now);
            active.running = false;
        } else {
            active.resumedAt = now;
            active.running = true;
        }
        store.saveActive(active);
        refreshAll();
    }

    private void finishTimer() {
        Store.Active active = store.active();
        if (active == null) {
            return;
        }
        long duration = active.elapsed(System.currentTimeMillis());
        if (duration < 1000) {
            toast("记录不足 1 秒，请稍后再保存");
            return;
        }
        Store.Entry entry = new Store.Entry();
        entry.title = active.title;
        entry.goalId = active.goalId;
        entry.startMs = active.startedAt;
        entry.durationMs = duration;
        store.saveEntry(entry);
        store.saveActive(null);
        toast("已保存 " + TimeUi.duration(duration));
        refreshAll();
    }

    private View buildTimeEntryRow(Store.Entry entry) {
        Goal goal = store.findGoal(entry.goalId);
        int color = goal == null ? Ui.MUTED : goal.color;
        LinearLayout card = TimeUi.row(this);
        card.setPadding(TimeUi.dp(this, 14), TimeUi.dp(this, 13), TimeUi.dp(this, 14), TimeUi.dp(this, 13));
        card.setBackground(TimeUi.rounded(Color.WHITE, 16, this));
        View stripe = new View(this);
        stripe.setBackground(TimeUi.rounded(color, 8, this));
        card.addView(stripe, new LinearLayout.LayoutParams(TimeUi.dp(this, 4), TimeUi.dp(this, 42)));
        LinearLayout info = TimeUi.column(this);
        info.addView(TimeUi.bold(this, entry.title, 14.5f, TimeUi.INK));
        String subtitle = (goal == null ? "未分类" : goal.title) + "  ·  " + TimeUi.dayTime(entry.startMs);
        info.addView(TimeUi.text(this, subtitle, 12, TimeUi.MUTED));
        if (entry.note != null && !entry.note.trim().isEmpty()) {
            TextView note = TimeUi.text(this, entry.note, 12, TimeUi.MUTED);
            note.setMaxLines(1);
            info.addView(note);
        }
        LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(0, WRAP, 1);
        infoParams.leftMargin = TimeUi.dp(this, 12);
        infoParams.rightMargin = TimeUi.dp(this, 8);
        card.addView(info, infoParams);
        card.addView(TimeUi.bold(this, TimeUi.duration(entry.durationMs), 13.5f, color));
        card.setClickable(true);
        card.setOnClickListener(v -> TimeEditDialogs.entry(this, entry));
        return card;
    }

    private void renderStatsPage() {
        if (statsPage == null) {
            return;
        }
        statsPage.removeAllViews();
        statsPage.addView(StatsPage.create(this), new FrameLayout.LayoutParams(MATCH, MATCH));
    }

    // ---------------------------------------------------------------------
    // 事项对话框
    // ---------------------------------------------------------------------

    private TextView formLabel(String text) {
        TextView tv = Ui.tv(this, text, 12f, Ui.SUB, true);
        LinearLayout.LayoutParams lp = Ui.lp(MATCH, WRAP);
        lp.topMargin = dp(14);
        lp.bottomMargin = dp(6);
        tv.setLayoutParams(lp);
        return tv;
    }

    private void showTaskDialog(final TaskItem existing, int presetQuadrant) {
        final boolean isNew = existing == null;
        final int[] quadrant = {isNew ? presetQuadrant : existing.quadrant};
        final String[] dueDate = {isNew ? "" : (existing.dueDate == null ? "" : existing.dueDate)};
        final Set<String> selectedGoals = new HashSet<>();
        if (!isNew) {
            for (Goal g : store.goalsLinkedToTask(existing.id)) {
                selectedGoals.add(g.id);
            }
        }

        ScrollView scroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(6), dp(20), dp(8));
        scroll.addView(box);

        box.addView(formLabel("标题"));
        final EditText etTitle = Ui.input(this, "要做什么？", InputType.TYPE_CLASS_TEXT);
        etTitle.setSingleLine(true);
        etTitle.setText(isNew ? "" : existing.title);
        box.addView(etTitle);

        box.addView(formLabel("补充说明"));
        final EditText etNote = Ui.input(this, "写点背景或下一步（可选）",
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        etNote.setGravity(Gravity.TOP | Gravity.START);
        etNote.setMinLines(2);
        etNote.setText(isNew ? "" : existing.note);
        box.addView(etNote);

        box.addView(formLabel("象限"));
        final TextView[] qChips = new TextView[4];
        for (int rowIdx = 0; rowIdx < 2; rowIdx++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            for (int colIdx = 0; colIdx < 2; colIdx++) {
                final int q = rowIdx * 2 + colIdx;
                TextView chip = Ui.tv(this, Ui.Q_NAMES[q], 12f, Ui.SUB, false);
                chip.setGravity(Gravity.CENTER);
                chip.setPadding(dp(4), dp(9), dp(4), dp(9));
                chip.setClickable(true);
                chip.setFocusable(true);
                chip.setOnClickListener(v -> {
                    quadrant[0] = q;
                    styleQuadrantChips(qChips, quadrant[0]);
                });
                qChips[q] = chip;
                LinearLayout.LayoutParams clp = Ui.lp(0, WRAP, 1f);
                clp.setMargins(dp(3), dp(3), dp(3), dp(3));
                row.addView(chip, clp);
            }
            box.addView(row, Ui.lp(MATCH, WRAP));
        }
        styleQuadrantChips(qChips, quadrant[0]);

        box.addView(formLabel("截止日期"));
        box.addView(buildDueRow(dueDate));

        box.addView(formLabel("关联目标（点击选择，自动建立「推进」联系）"));
        final Map<String, LinearLayout> goalRows = new HashMap<>();
        final Map<String, TextView> goalMarks = new HashMap<>();
        if (store.goals().isEmpty()) {
            box.addView(Ui.tv(this, "还没有目标，可在「目标」页创建后再来关联。", 12f, Ui.MUTED, false));
        } else {
            for (final Goal g : store.goals()) {
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setPadding(dp(10), dp(8), dp(10), dp(8));
                row.setClickable(true);
                row.setFocusable(true);
                TextView mark = new TextView(this);
                mark.setGravity(Gravity.CENTER);
                mark.setTextSize(11);
                mark.setTextColor(Color.WHITE);
                mark.setIncludeFontPadding(false);
                row.addView(mark, Ui.lp(dp(18), dp(18)));
                TextView typePill = Ui.pill(this,
                        g.type == Goal.LONG ? "长期" : "短期",
                        g.type == Goal.LONG ? Ui.PURPLE_SOFT : Ui.SKY_SOFT,
                        g.type == Goal.LONG ? Ui.PURPLE_DARK : Ui.SKY_DARK, 10f);
                LinearLayout.LayoutParams plp = Ui.lp(WRAP, WRAP);
                plp.leftMargin = dp(8);
                row.addView(typePill, plp);
                TextView name = Ui.tv(this, g.title, 13f, Ui.INK, false);
                LinearLayout.LayoutParams nlp = Ui.lp(0, WRAP, 1f);
                nlp.leftMargin = dp(8);
                row.addView(name, nlp);
                row.setOnClickListener(v -> {
                    if (selectedGoals.contains(g.id)) {
                        selectedGoals.remove(g.id);
                    } else {
                        selectedGoals.add(g.id);
                    }
                    styleChoiceRow(row, mark, selectedGoals.contains(g.id));
                });
                LinearLayout.LayoutParams rowLp = Ui.lp(MATCH, WRAP);
                rowLp.topMargin = dp(6);
                box.addView(row, rowLp);
                goalRows.put(g.id, row);
                goalMarks.put(g.id, mark);
                styleChoiceRow(row, mark, selectedGoals.contains(g.id));
            }
        }

        scroll.setLayoutParams(new ViewGroup.LayoutParams(MATCH, WRAP));

        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle(isNew ? "新建事项" : "编辑事项")
                .setView(scroll)
                .setPositiveButton("保存", null)
                .setNegativeButton("取消", null);
        if (!isNew) {
            builder.setNeutralButton("删除", null);
        }
        final AlertDialog dialog = builder.create();
        dialog.setOnShowListener(d -> {
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setTextColor(Ui.PRIMARY);
            dialog.getButton(DialogInterface.BUTTON_NEGATIVE).setTextColor(Ui.SUB);
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener(v -> {
                String title = etTitle.getText().toString().trim();
                if (title.isEmpty()) {
                    toast("请输入事项标题");
                    etTitle.requestFocus();
                    return;
                }
                String note = etNote.getText().toString().trim();
                if (isNew) {
                    TaskItem t = new TaskItem();
                    t.id = store.newId();
                    t.title = title;
                    t.note = note;
                    t.quadrant = quadrant[0];
                    t.dueDate = dueDate[0];
                    t.createdAt = System.currentTimeMillis();
                    store.addTask(t);
                    store.setTaskGoals(t.id, selectedGoals);
                } else {
                    existing.title = title;
                    existing.note = note;
                    existing.quadrant = quadrant[0];
                    existing.dueDate = dueDate[0];
                    store.updateTask(existing);
                    store.setTaskGoals(existing.id, selectedGoals);
                }
                dialog.dismiss();
                refreshAll();
            });
            if (!isNew) {
                TextView del = dialog.getButton(DialogInterface.BUTTON_NEUTRAL);
                del.setTextColor(Ui.RED);
                del.setOnClickListener(v -> confirmDelete("删除事项",
                        "确定删除「" + existing.title + "」吗？相关联系也会一并移除。",
                        () -> {
                            dialog.dismiss();
                            store.deleteTask(existing.id);
                            refreshAll();
                        }));
            }
        });
        dialog.show();
    }

    private void styleQuadrantChips(TextView[] chips, int selected) {
        for (int i = 0; i < chips.length; i++) {
            if (chips[i] == null) {
                continue;
            }
            boolean sel = i == selected;
            chips[i].setTextColor(sel ? Ui.Q_COLORS[i] : Ui.SUB);
            chips[i].setTypeface(sel ? Ui.medium() : Typeface.DEFAULT);
            chips[i].setBackground(sel
                    ? Ui.roundStroke(this, Ui.Q_SOFT[i], Ui.Q_COLORS[i], 1.5f, 12)
                    : Ui.roundStroke(this, Ui.SOFT, Ui.LINE, 1f, 12));
            chips[i].invalidate();
        }
    }

    private void styleChoiceRow(LinearLayout row, TextView mark, boolean selected) {
        if (selected) {
            row.setBackground(Ui.roundStroke(this, Ui.PRIMARY_SOFT, Ui.PRIMARY, 1f, 12));
            mark.setText("✓");
            mark.setBackground(Ui.round(this, Ui.PRIMARY, 100));
        } else {
            row.setBackground(Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 12));
            mark.setText("");
            mark.setBackground(Ui.roundStroke(this, Ui.CARD, 0xFFC9CDD9, 1.2f, 100));
        }
    }

    private View buildDueRow(final String[] dateRef) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        final TextView value = Ui.tv(this, "", 13.5f, Ui.INK, false);
        value.setPadding(dp(12), dp(10), dp(12), dp(10));
        value.setBackground(Ui.roundStroke(this, Ui.SOFT, Ui.LINE, 1f, 12));
        final TextView clear = Ui.tv(this, "清除", 12f, Ui.PRIMARY, true);
        clear.setPadding(dp(12), dp(10), dp(4), dp(10));
        final Runnable refresh = () -> {
            boolean has = !dateRef[0].isEmpty();
            value.setText(has ? dateRef[0] : "未设置（点击选择）");
            value.setTextColor(has ? Ui.INK : Ui.MUTED);
            clear.setVisibility(has ? View.VISIBLE : View.GONE);
        };
        value.setClickable(true);
        value.setOnClickListener(v -> showDatePicker(dateRef[0], picked -> {
            dateRef[0] = picked;
            refresh.run();
        }));
        clear.setClickable(true);
        clear.setOnClickListener(v -> {
            dateRef[0] = "";
            refresh.run();
        });
        row.addView(value, Ui.lp(0, WRAP, 1f));
        row.addView(clear);
        refresh.run();
        return row;
    }

    private void showDatePicker(String current, final DateCallback callback) {
        Calendar c = Calendar.getInstance();
        if (current != null && current.length() >= 10) {
            try {
                SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
                c.setTime(f.parse(current));
            } catch (Exception ignored) {
                // 使用今天作为默认日期。
            }
        }
        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> callback.onPick(
                        String.format(Locale.CHINA, "%04d-%02d-%02d", year, month + 1, dayOfMonth)),
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void confirmDelete(String title, String message, final Runnable onConfirm) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("删除", (d, w) -> {
                    d.dismiss();
                    onConfirm.run();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    // ---------------------------------------------------------------------
    // 目标对话框、详情与进展记录
    // ---------------------------------------------------------------------

    private void showGoalDialog(final Goal existing) {
        final boolean isNew = existing == null;
        int defaultType = goalFilter == Goal.SHORT ? Goal.SHORT : Goal.LONG;
        final int[] type = {isNew ? defaultType : existing.type};
        final String[] parentId = {isNew ? "" : store.parentGoalOf(existing.id)};
        final String[] deadline = {isNew ? "" : (existing.deadline == null ? "" : existing.deadline)};

        ScrollView scroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(6), dp(20), dp(8));
        scroll.addView(box);

        box.addView(formLabel("目标名称"));
        final EditText etTitle = Ui.input(this, "想达成什么？", InputType.TYPE_CLASS_TEXT);
        etTitle.setSingleLine(true);
        etTitle.setText(isNew ? "" : existing.title);
        box.addView(etTitle);

        box.addView(formLabel("描述"));
        final EditText etDesc = Ui.input(this, "为什么要做、怎么衡量（可选）",
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        etDesc.setGravity(Gravity.TOP | Gravity.START);
        etDesc.setMinLines(2);
        etDesc.setText(isNew ? "" : existing.desc);
        box.addView(etDesc);

        final Map<String, TextView> parentMarks = new HashMap<>();
        final LinearLayout parentBox = new LinearLayout(this);

        box.addView(formLabel("目标类型"));
        final TextView[] typeChips = new TextView[2];
        LinearLayout typeRow = new LinearLayout(this);
        typeRow.setOrientation(LinearLayout.HORIZONTAL);
        String[] typeNames = {"长期目标", "短期目标"};
        for (int i = 0; i < 2; i++) {
            final int t = i;
            TextView chip = Ui.tv(this, typeNames[i], 12.5f, Ui.SUB, false);
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(dp(4), dp(9), dp(4), dp(9));
            chip.setClickable(true);
            chip.setFocusable(true);
            chip.setOnClickListener(v -> {
                type[0] = t;
                if (t == Goal.LONG) {
                    parentId[0] = "";
                }
                styleGoalTypeChips(typeChips, type[0]);
                styleParentRows(parentBox, parentMarks, parentId[0], type[0]);
            });
            typeChips[i] = chip;
            LinearLayout.LayoutParams clp = Ui.lp(0, WRAP, 1f);
            clp.setMargins(dp(3), dp(3), dp(3), dp(3));
            typeRow.addView(chip, clp);
        }
        box.addView(typeRow, Ui.lp(MATCH, WRAP));
        styleGoalTypeChips(typeChips, type[0]);

        parentBox.setOrientation(LinearLayout.VERTICAL);
        parentBox.addView(formLabel("所属长期目标（可选，建立「属于」联系）"));
        List<Goal> longGoals = new ArrayList<>();
        for (Goal pg : store.goals()) {
            if (pg.type == Goal.LONG && (existing == null || !pg.id.equals(existing.id))) {
                longGoals.add(pg);
            }
        }
        if (longGoals.isEmpty()) {
            parentBox.addView(Ui.tv(this, "暂无其他长期目标；保存后可随时在导图中添加联系。", 12f, Ui.MUTED, false));
        } else {
            for (final Goal pg : longGoals) {
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setPadding(dp(10), dp(8), dp(10), dp(8));
                row.setClickable(true);
                row.setFocusable(true);
                TextView mark = new TextView(this);
                mark.setGravity(Gravity.CENTER);
                mark.setTextSize(11);
                mark.setTextColor(Color.WHITE);
                mark.setIncludeFontPadding(false);
                row.addView(mark, Ui.lp(dp(18), dp(18)));
                TextView name = Ui.tv(this, "◆ " + pg.title, 13f, Ui.INK, false);
                LinearLayout.LayoutParams nlp = Ui.lp(0, WRAP, 1f);
                nlp.leftMargin = dp(8);
                row.addView(name, nlp);
                row.setOnClickListener(v -> {
                    if (parentId[0].equals(pg.id)) {
                        parentId[0] = "";
                    } else {
                        parentId[0] = pg.id;
                    }
                    styleParentRows(parentBox, parentMarks, parentId[0], type[0]);
                });
                LinearLayout.LayoutParams rowLp = Ui.lp(MATCH, WRAP);
                rowLp.topMargin = dp(6);
                parentBox.addView(row, rowLp);
                parentMarks.put(pg.id, mark);
                styleParentRow(row, mark, parentId[0].equals(pg.id));
            }
        }
        box.addView(parentBox, Ui.lp(MATCH, WRAP));
        styleParentRows(parentBox, parentMarks, parentId[0], type[0]);

        box.addView(formLabel("量化目标"));
        LinearLayout valueRow = new LinearLayout(this);
        valueRow.setOrientation(LinearLayout.HORIZONTAL);
        final EditText etTarget = Ui.input(this, "目标值，如 12", InputType.TYPE_CLASS_NUMBER
                | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        etTarget.setSingleLine(true);
        etTarget.setText(isNew ? "" : Ui.num(existing.target));
        valueRow.addView(etTarget, Ui.lp(0, WRAP, 1.15f));
        final EditText etUnit = Ui.input(this, "单位，如 章", InputType.TYPE_CLASS_TEXT);
        etUnit.setSingleLine(true);
        etUnit.setText(isNew ? "" : existing.unit);
        LinearLayout.LayoutParams ulp = Ui.lp(0, WRAP, 0.85f);
        ulp.leftMargin = dp(8);
        valueRow.addView(etUnit, ulp);
        box.addView(valueRow, Ui.lp(MATCH, WRAP));

        box.addView(formLabel("当前值（修改会直接同步，不计入进展记录）"));
        final EditText etCurrent = Ui.input(this, "默认 0", InputType.TYPE_CLASS_NUMBER
                | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        etCurrent.setSingleLine(true);
        etCurrent.setText(isNew ? "" : Ui.num(existing.current));
        box.addView(etCurrent);

        box.addView(formLabel("截止日期"));
        box.addView(buildDueRow(deadline));

        final int[] palette = {0xFF7C3AED, 0xFF0EA5E9, 0xFF0E9F6E, 0xFFD97706, 0xFFE5484D, 0xFF14B8A6};
        final int[] selectedColor = {isNew ? Ui.PURPLE : (existing.color != 0 ? existing.color : Ui.PURPLE)};
        box.addView(formLabel("目标颜色（用于统计与时间导图）"));
        LinearLayout colorRow = new LinearLayout(this);
        colorRow.setOrientation(LinearLayout.HORIZONTAL);
        colorRow.setPadding(dp(2), dp(2), dp(2), dp(2));
        final ArrayList<View> swatches = new ArrayList<>();
        for (int i = 0; i < palette.length; i++) {
            final int color = palette[i];
            View swatch = new View(this);
            swatch.setBackground(colorSwatch(color, color == selectedColor[0]));
            swatch.setClickable(true);
            swatch.setOnClickListener(v -> {
                selectedColor[0] = color;
                for (int j = 0; j < swatches.size(); j++) {
                    swatches.get(j).setBackground(colorSwatch(palette[j], palette[j] == selectedColor[0]));
                }
            });
            swatches.add(swatch);
            LinearLayout.LayoutParams swlp = Ui.lp(dp(34), dp(34));
            swlp.rightMargin = dp(12);
            colorRow.addView(swatch, swlp);
        }
        box.addView(colorRow, Ui.lp(MATCH, WRAP));

        box.addView(formLabel("每周时间目标（小时，可选，用于计时与复盘）"));
        final EditText etWeekly = Ui.input(this, "例如 7", InputType.TYPE_CLASS_NUMBER
                | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        etWeekly.setSingleLine(true);
        if (!isNew && existing.weeklyTargetMinutes > 0) {
            etWeekly.setText(Ui.num(existing.weeklyTargetMinutes / 60.0));
        }
        box.addView(etWeekly);

        box.addView(formLabel("预设事情（用逗号分隔，计时时可直接选择）"));
        final EditText etActivities = Ui.input(this, "例如：刷题，背单词，专业课", InputType.TYPE_CLASS_TEXT);
        etActivities.setSingleLine(true);
        if (!isNew && !existing.activities.isEmpty()) {
            StringBuilder acts = new StringBuilder();
            for (int i = 0; i < existing.activities.size(); i++) {
                if (i > 0) {
                    acts.append("，");
                }
                acts.append(existing.activities.get(i));
            }
            etActivities.setText(acts);
        }
        box.addView(etActivities);

        scroll.setLayoutParams(new ViewGroup.LayoutParams(MATCH, WRAP));

        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle(isNew ? "新建目标" : "编辑目标")
                .setView(scroll)
                .setPositiveButton("保存", null)
                .setNegativeButton("取消", null);
        if (!isNew) {
            builder.setNeutralButton("删除", null);
        }
        final AlertDialog dialog = builder.create();
        dialog.setOnShowListener(d -> {
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setTextColor(Ui.PRIMARY);
            dialog.getButton(DialogInterface.BUTTON_NEGATIVE).setTextColor(Ui.SUB);
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener(v -> {
                String title = etTitle.getText().toString().trim();
                if (title.isEmpty()) {
                    toast("请输入目标名称");
                    etTitle.requestFocus();
                    return;
                }
                double target;
                try {
                    target = Double.parseDouble(etTarget.getText().toString().trim().replace(',', '.'));
                } catch (Exception e) {
                    toast("请输入有效的目标值");
                    etTarget.requestFocus();
                    return;
                }
                if (Double.isNaN(target) || Double.isInfinite(target) || target <= 0) {
                    toast("目标值必须大于 0");
                    etTarget.requestFocus();
                    return;
                }
                double current = 0;
                String currentRaw = etCurrent.getText().toString().trim();
                if (!currentRaw.isEmpty()) {
                    try {
                        current = Double.parseDouble(currentRaw.replace(',', '.'));
                    } catch (Exception e) {
                        toast("请输入有效的当前值");
                        etCurrent.requestFocus();
                        return;
                    }
                    if (Double.isNaN(current) || Double.isInfinite(current) || current < 0) {
                        toast("当前值不能小于 0");
                        etCurrent.focusSearch(View.FOCUS_UP);
                        etCurrent.requestFocus();
                        return;
                    }
                }
                long weeklyMinutes = 0;
                String weeklyRaw = etWeekly.getText().toString().trim();
                if (!weeklyRaw.isEmpty()) {
                    double hours;
                    try {
                        hours = Double.parseDouble(weeklyRaw.replace(',', '.'));
                    } catch (Exception e) {
                        toast("请输入有效的每周时间目标");
                        etWeekly.requestFocus();
                        return;
                    }
                    if (Double.isNaN(hours) || Double.isInfinite(hours) || hours < 0 || hours > 168) {
                        toast("每周时间目标应在 0 到 168 小时之间");
                        etWeekly.requestFocus();
                        return;
                    }
                    weeklyMinutes = Math.round(hours * 60.0);
                }
                List<String> parsedActivities = new ArrayList<>();
                for (String part : etActivities.getText().toString().split("[，,、;；\\n]+")) {
                    String item = part.trim();
                    if (!item.isEmpty() && !parsedActivities.contains(item)) {
                        parsedActivities.add(item);
                    }
                }
                String desc = etDesc.getText().toString().trim();
                String unit = etUnit.getText().toString().trim();
                String parent = type[0] == Goal.SHORT ? parentId[0] : "";
                if (isNew) {
                    Goal g = new Goal();
                    g.id = store.newId();
                    g.title = title;
                    g.desc = desc;
                    g.type = type[0];
                    g.target = target;
                    g.current = current;
                    g.unit = unit;
                    g.deadline = deadline[0];
                    g.createdAt = System.currentTimeMillis();
                    g.color = selectedColor[0];
                    g.weeklyTargetMinutes = weeklyMinutes;
                    g.activities.addAll(parsedActivities);
                    store.addGoal(g);
                    if (!parent.isEmpty()) {
                        store.setGoalParent(g.id, parent);
                    }
                } else {
                    boolean wasLong = existing.type == Goal.LONG;
                    existing.title = title;
                    existing.desc = desc;
                    existing.type = type[0];
                    existing.target = target;
                    existing.current = current;
                    existing.unit = unit;
                    existing.deadline = deadline[0];
                    existing.color = selectedColor[0];
                    existing.weeklyTargetMinutes = weeklyMinutes;
                    existing.activities.clear();
                    existing.activities.addAll(parsedActivities);
                    store.updateGoal(existing);
                    if (type[0] == Goal.SHORT && wasLong) {
                        store.clearBelongLinksTargeting(existing.id);
                    }
                    store.setGoalParent(existing.id, parent);
                }
                dialog.dismiss();
                refreshAll();
            });
            if (!isNew) {
                TextView del = dialog.getButton(DialogInterface.BUTTON_NEUTRAL);
                del.setTextColor(Ui.RED);
                del.setOnClickListener(v -> {
                    Store.Active active = store.active();
                    if (store.hasTimeEntries(existing.id)
                            || (active != null && existing.id.equals(active.goalId))) {
                        toast("该目标已有时间记录或正在计时，暂不能删除");
                        return;
                    }
                    confirmDelete("删除目标",
                            "确定删除「" + existing.title + "」吗？进展记录与相关联系也会一并移除。",
                            () -> {
                                dialog.dismiss();
                                store.deleteGoal(existing.id);
                                refreshAll();
                            });
                });
            }
        });
        dialog.show();
        styleParentRows(parentBox, parentMarks, parentId[0], type[0]);
    }

    private GradientDrawable colorSwatch(int color, boolean selected) {
        GradientDrawable d = Ui.round(this, color, 100);
        if (selected) {
            d.setStroke(dp(3), Ui.INK);
        }
        return d;
    }

    private void styleGoalTypeChips(TextView[] chips, int selected) {
        for (int i = 0; i < chips.length; i++) {
            boolean sel = i == selected;
            int color = i == Goal.LONG ? Ui.PURPLE : Ui.SKY;
            int soft = i == Goal.LONG ? Ui.PURPLE_SOFT : Ui.SKY_SOFT;
            int dark = i == Goal.LONG ? Ui.PURPLE_DARK : Ui.SKY_DARK;
            chips[i].setTextColor(sel ? dark : Ui.SUB);
            chips[i].setTypeface(sel ? Ui.medium() : Typeface.DEFAULT);
            chips[i].setBackground(sel
                    ? Ui.roundStroke(this, soft, color, 1.5f, 12)
                    : Ui.roundStroke(this, Ui.SOFT, Ui.LINE, 1f, 12));
        }
    }

    private void styleParentRows(LinearLayout parentBox, Map<String, TextView> marks, String parentId, int type) {
        if (parentBox == null) {
            return;
        }
        parentBox.setVisibility(type == Goal.SHORT ? View.VISIBLE : View.GONE);
        for (Map.Entry<String, TextView> entry : marks.entrySet()) {
            String gid = entry.getKey();
            TextView mark = entry.getValue();
            LinearLayout row = (LinearLayout) mark.getParent();
            if (row != null) {
                styleParentRow(row, mark, gid.equals(parentId));
            }
        }
    }

    private void styleParentRow(LinearLayout row, TextView mark, boolean selected) {
        if (selected) {
            row.setBackground(Ui.roundStroke(this, Ui.PURPLE_SOFT, Ui.PURPLE, 1f, 12));
            mark.setText("✓");
            mark.setBackground(Ui.round(this, Ui.PURPLE, 100));
        } else {
            row.setBackground(Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 12));
            mark.setText("");
            mark.setBackground(Ui.roundStroke(this, Ui.CARD, 0xFFC9CDD9, 1.2f, 100));
        }
    }

    private void showGoalDetail(final String goalId) {
        final Goal g = store.findGoal(goalId);
        if (g == null) {
            return;
        }
        final boolean done = g.isDone();
        final boolean isLong = g.type == Goal.LONG;
        final int typeColor = done ? Ui.GREEN : (isLong ? Ui.PURPLE : Ui.SKY);
        final int typeSoft = done ? Ui.GREEN_SOFT : (isLong ? Ui.PURPLE_SOFT : Ui.SKY_SOFT);
        final int typeDark = done ? 0xFF0B6B4C : (isLong ? Ui.PURPLE_DARK : Ui.SKY_DARK);

        ScrollView scroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(10), dp(20), dp(6));
        scroll.addView(box);

        LinearLayout badgeRow = new LinearLayout(this);
        badgeRow.setOrientation(LinearLayout.HORIZONTAL);
        badgeRow.setGravity(Gravity.CENTER_VERTICAL);
        badgeRow.addView(Ui.pill(this, isLong ? "长期目标" : "短期目标",
                isLong ? Ui.PURPLE_SOFT : Ui.SKY_SOFT,
                isLong ? Ui.PURPLE_DARK : Ui.SKY_DARK, 10.5f));
        if (done) {
            TextView donePill = Ui.pill(this, "已达成", Ui.GREEN_SOFT, Ui.GREEN, 10.5f);
            LinearLayout.LayoutParams dlp = Ui.lp(WRAP, WRAP);
            dlp.leftMargin = dp(6);
            badgeRow.addView(donePill, dlp);
        }
        box.addView(badgeRow, Ui.lp(MATCH, WRAP));

        TextView title = Ui.tv(this, g.title, 19f, Ui.INK, true);
        LinearLayout.LayoutParams tlp = Ui.lp(MATCH, WRAP);
        tlp.topMargin = dp(10);
        box.addView(title, tlp);

        if (g.desc != null && !g.desc.isEmpty()) {
            TextView desc = Ui.tv(this, g.desc, 13f, Ui.SUB, false);
            LinearLayout.LayoutParams dlp = Ui.lp(MATCH, WRAP);
            dlp.topMargin = dp(6);
            box.addView(desc, dlp);
        }

        LinearLayout progressBox = new LinearLayout(this);
        progressBox.setOrientation(LinearLayout.VERTICAL);
        progressBox.setBackground(Ui.round(this, Ui.SOFT, 14));
        progressBox.setPadding(dp(14), dp(12), dp(14), dp(12));
        LinearLayout.LayoutParams pblp = Ui.lp(MATCH, WRAP);
        pblp.topMargin = dp(14);
        box.addView(progressBox, pblp);
        LinearLayout pRow = new LinearLayout(this);
        pRow.setOrientation(LinearLayout.HORIZONTAL);
        pRow.setGravity(Gravity.CENTER_VERTICAL);
        pRow.addView(Ui.tv(this, "当前 " + amount(g.current, g.unit) + " / " + amount(g.target, g.unit),
                13f, Ui.INK, true), Ui.lp(0, WRAP, 1f));
        pRow.addView(Ui.tv(this, (int) Math.round(g.progress() * 100) + "%", 14f, typeColor, true));
        progressBox.addView(pRow, Ui.lp(MATCH, WRAP));
        ProgressBar bar = makeProgressBar(typeColor, g.progress());
        LinearLayout.LayoutParams blp = Ui.lp(MATCH, dp(7));
        blp.topMargin = dp(10);
        progressBox.addView(bar, blp);
        boolean overdue = Ui.isOverdue(g.deadline, done);
        TextView deadlineTv = Ui.tv(this, goalDeadlineText(g), 11.5f, overdue ? Ui.RED : Ui.SUB, overdue);
        LinearLayout.LayoutParams ddlp = Ui.lp(MATCH, WRAP);
        ddlp.topMargin = dp(8);
        progressBox.addView(deadlineTv, ddlp);

        final AlertDialog[] dialogRef = new AlertDialog[1];
        TimeUtil.Range weekRange = TimeUtil.range(TimeUtil.WEEK, LocalDate.now());
        long invested = store.totalForGoal(g.id, weekRange.startMs, weekRange.endMs);
        LinearLayout timeBox = new LinearLayout(this);
        timeBox.setOrientation(LinearLayout.VERTICAL);
        timeBox.setBackground(Ui.round(this, Ui.SOFT, 14));
        timeBox.setPadding(dp(14), dp(12), dp(14), dp(12));
        LinearLayout.LayoutParams tblp = Ui.lp(MATCH, WRAP);
        tblp.topMargin = dp(12);
        box.addView(timeBox, tblp);
        LinearLayout tRow = new LinearLayout(this);
        tRow.setOrientation(LinearLayout.HORIZONTAL);
        tRow.setGravity(Gravity.CENTER_VERTICAL);
        tRow.addView(Ui.tv(this, "本周时间投入", 12.5f, Ui.INK, true), Ui.lp(0, WRAP, 1f));
        String timeValue = TimeUi.duration(invested);
        if (g.weeklyTargetMinutes > 0) {
            timeValue += " / " + TimeUi.duration(g.weeklyTargetMinutes * 60000L);
        }
        tRow.addView(Ui.tv(this, timeValue, 12.5f, g.color != 0 ? g.color : typeColor, true));
        timeBox.addView(tRow, Ui.lp(MATCH, WRAP));
        if (g.weeklyTargetMinutes > 0) {
            double ratio = invested * 1.0 / (g.weeklyTargetMinutes * 60000.0);
            ProgressBar timeBar = makeProgressBar(g.color != 0 ? g.color : typeColor, Math.min(1.0, ratio));
            LinearLayout.LayoutParams tbl = Ui.lp(MATCH, dp(7));
            tbl.topMargin = dp(9);
            timeBox.addView(timeBar, tbl);
        }
        if (!g.activities.isEmpty()) {
            StringBuilder acts = new StringBuilder();
            for (int i = 0; i < g.activities.size(); i++) {
                if (i > 0) {
                    acts.append(" · ");
                }
                acts.append(g.activities.get(i));
            }
            TextView actsTv = Ui.tv(this, "预设事情：" + acts, 11.5f, Ui.SUB, false);
            LinearLayout.LayoutParams al = Ui.lp(MATCH, WRAP);
            al.topMargin = dp(8);
            timeBox.addView(actsTv, al);
        }
        TextView timerBtn = Ui.button(this, "开始计时", Ui.PRIMARY_SOFT, Ui.PRIMARY, 12.5f);
        timerBtn.setPadding(dp(13), dp(7), dp(13), dp(7));
        timerBtn.setOnClickListener(v -> {
            if (store.active() != null) {
                toast("已有正在进行的计时，请先在「记录」页完成或放弃");
                return;
            }
            if (dialogRef[0] != null) {
                dialogRef[0].dismiss();
            }
            String timerTitle = g.activities.isEmpty() ? g.title : g.activities.get(0);
            startTimer(timerTitle, g.id);
        });
        LinearLayout.LayoutParams tbtnLp = Ui.lp(WRAP, WRAP);
        tbtnLp.topMargin = dp(10);
        timeBox.addView(timerBtn, tbtnLp);

        box.addView(formLabel("进展记录（" + g.logs.size() + "）"));
        if (g.logs.isEmpty()) {
            box.addView(Ui.tv(this, "还没有进展记录，点下方「记录进展」开始积累。", 12.5f, Ui.MUTED, false));
        } else {
            for (int i = g.logs.size() - 1; i >= 0; i--) {
                ProgressLog log = g.logs.get(i);
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setPadding(0, dp(8), 0, dp(8));
                View dot = new View(this);
                dot.setBackground(Ui.round(this, typeColor, 100));
                LinearLayout.LayoutParams dotLp = Ui.lp(dp(8), dp(8));
                dotLp.topMargin = dp(5);
                row.addView(dot, dotLp);
                LinearLayout col = new LinearLayout(this);
                col.setOrientation(LinearLayout.VERTICAL);
                LinearLayout.LayoutParams clp = Ui.lp(0, WRAP, 1f);
                clp.leftMargin = dp(10);
                row.addView(col, clp);
                LinearLayout line1 = new LinearLayout(this);
                line1.setOrientation(LinearLayout.HORIZONTAL);
                line1.setGravity(Gravity.CENTER_VERTICAL);
                String sign = log.delta >= 0 ? "+" : "";
                String deltaText = sign + amount(log.delta, g.unit);
                line1.addView(Ui.tv(this, deltaText, 13f, log.delta < 0 ? Ui.RED : Ui.INK, true),
                        Ui.lp(0, WRAP, 1f));
                line1.addView(Ui.tv(this, Ui.formatTime(log.time), 10.5f, Ui.MUTED, false));
                col.addView(line1, Ui.lp(MATCH, WRAP));
                if (log.note != null && !log.note.isEmpty()) {
                    TextView note = Ui.tv(this, log.note, 12f, Ui.SUB, false);
                    LinearLayout.LayoutParams nlp = Ui.lp(MATCH, WRAP);
                    nlp.topMargin = dp(2);
                    col.addView(note, nlp);
                }
                box.addView(row, Ui.lp(MATCH, WRAP));
                if (i > 0) {
                    box.addView(Ui.divider(this));
                }
            }
        }

        scroll.setLayoutParams(new ViewGroup.LayoutParams(MATCH, WRAP));
        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(scroll)
                .setPositiveButton("记录进展", null)
                .setNeutralButton("编辑", null)
                .setNegativeButton("关闭", null)
                .create();
        dialogRef[0] = dialog;
        dialog.setOnShowListener(d -> {
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setTextColor(Ui.PRIMARY);
            dialog.getButton(DialogInterface.BUTTON_NEUTRAL).setTextColor(Ui.PRIMARY);
            dialog.getButton(DialogInterface.BUTTON_NEGATIVE).setTextColor(Ui.SUB);
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener(v -> {
                dialog.dismiss();
                showProgressDialog(g.id);
            });
            dialog.getButton(DialogInterface.BUTTON_NEUTRAL).setOnClickListener(v -> {
                dialog.dismiss();
                showGoalDialog(g);
            });
        });
        dialog.show();
    }

    private void showProgressDialog(final String goalId) {
        final Goal g = store.findGoal(goalId);
        if (g == null) {
            return;
        }
        ScrollView scroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(6), dp(20), dp(8));
        scroll.addView(box);

        box.addView(Ui.tv(this, g.title, 16f, Ui.INK, true));
        TextView summary = Ui.tv(this, "当前 " + amount(g.current, g.unit) + " / " + amount(g.target, g.unit)
                + "（" + (int) Math.round(g.progress() * 100) + "%）", 12f, Ui.SUB, false);
        LinearLayout.LayoutParams slp = Ui.lp(MATCH, WRAP);
        slp.topMargin = dp(4);
        box.addView(summary, slp);

        box.addView(formLabel("本次进展（填负数可修正）"));
        final EditText etDelta = Ui.input(this, "例如 1 或 0.5", InputType.TYPE_CLASS_NUMBER
                | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
        etDelta.setSingleLine(true);
        box.addView(etDelta);

        LinearLayout quick = new LinearLayout(this);
        quick.setOrientation(LinearLayout.HORIZONTAL);
        String[] quickVals = {"1", "2", "5", "-1"};
        for (String qv : quickVals) {
            TextView chip = Ui.tv(this, (qv.startsWith("-") ? qv : "+" + qv), 12f,
                    qv.startsWith("-") ? Ui.RED : Ui.PRIMARY, true);
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(0, dp(6), 0, dp(6));
            chip.setBackground(Ui.roundStroke(this, Ui.CARD, Ui.LINE, 1f, 10));
            chip.setClickable(true);
            chip.setFocusable(true);
            chip.setOnClickListener(v -> {
                etDelta.setText(qv);
                etDelta.setSelection(qv.length());
            });
            LinearLayout.LayoutParams qlp = Ui.lp(0, WRAP, 1f);
            qlp.setMargins(dp(3), dp(8), dp(3), 0);
            quick.addView(chip, qlp);
        }
        box.addView(quick, Ui.lp(MATCH, WRAP));

        box.addView(formLabel("备注（可选）"));
        final EditText etNote = Ui.input(this, "这次完成了什么？", InputType.TYPE_CLASS_TEXT);
        etNote.setSingleLine(true);
        box.addView(etNote);

        scroll.setLayoutParams(new ViewGroup.LayoutParams(MATCH, WRAP));
        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("记录进展")
                .setView(scroll)
                .setPositiveButton("记录", null)
                .setNegativeButton("取消", null)
                .create();
        dialog.setOnShowListener(d -> {
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setTextColor(Ui.PRIMARY);
            dialog.getButton(DialogInterface.BUTTON_NEGATIVE).setTextColor(Ui.SUB);
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener(v -> {
                String raw = etDelta.getText().toString().trim().replace(',', '.');
                double delta;
                try {
                    delta = Double.parseDouble(raw);
                } catch (Exception e) {
                    toast("请输入有效的进展数值");
                    etDelta.requestFocus();
                    return;
                }
                if (Double.isNaN(delta) || Double.isInfinite(delta) || Math.abs(delta) < 1e-9) {
                    toast("请输入非零的进展数值");
                    etDelta.requestFocus();
                    return;
                }
                if (Math.abs(delta - Math.rint(delta)) < 1e-6) {
                    delta = Math.rint(delta);
                }
                boolean wasDone = g.isDone();
                boolean ok = store.recordProgress(g, delta, etNote.getText().toString());
                if (!ok) {
                    toast("进展没有变化");
                    return;
                }
                dialog.dismiss();
                toast(g.isDone() && !wasDone ? "目标已达成！" : "已记录进展");
                refreshAll();
            });
        });
        dialog.show();
    }

    // ---------------------------------------------------------------------
    // 思维导图节点与联系对话框
    // ---------------------------------------------------------------------

    private void showNodeDialog(final String nodeId) {
        final TaskItem task = store.findTask(nodeId);
        final Goal goal = store.findGoal(nodeId);
        if (task == null && goal == null) {
            return;
        }
        final boolean isTask = task != null;
        final int accent = isTask ? Ui.Q_COLORS[Math.max(0, Math.min(3, task.quadrant))]
                : (goal.isDone() ? Ui.GREEN : (goal.type == Goal.LONG ? Ui.PURPLE : Ui.SKY));
        final int accentSoft = isTask ? Ui.Q_SOFT[Math.max(0, Math.min(3, task.quadrant))]
                : (goal.isDone() ? Ui.GREEN_SOFT : (goal.type == Goal.LONG ? Ui.PURPLE_SOFT : Ui.SKY_SOFT));

        ScrollView scroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(10), dp(20), dp(6));
        scroll.addView(box);

        if (isTask) {
            box.addView(Ui.pill(this, "事项 · " + Ui.Q_NAMES[Math.max(0, Math.min(3, task.quadrant))]
                    + (task.done ? " · 已完成" : ""), accentSoft, accent, 10.5f));
            TextView title = Ui.tv(this, task.title, 18f, Ui.INK, true);
            LinearLayout.LayoutParams tlp = Ui.lp(MATCH, WRAP);
            tlp.topMargin = dp(10);
            box.addView(title, tlp);
            if (task.note != null && !task.note.isEmpty()) {
                TextView note = Ui.tv(this, task.note, 13f, Ui.SUB, false);
                LinearLayout.LayoutParams nlp = Ui.lp(MATCH, WRAP);
                nlp.topMargin = dp(6);
                box.addView(note, nlp);
            }
            String due = Ui.dueLabel(task.dueDate, task.done);
            if (!due.isEmpty()) {
                TextView dueTv = Ui.tv(this, "截止日期：" + task.dueDate + "（" + due + "）", 12f,
                        Ui.isOverdue(task.dueDate, task.done) ? Ui.RED : Ui.SUB, false);
                LinearLayout.LayoutParams dlp = Ui.lp(MATCH, WRAP);
                dlp.topMargin = dp(6);
                box.addView(dueTv, dlp);
            }
        } else {
            box.addView(Ui.pill(this, goal.type == Goal.LONG ? "长期目标" : "短期目标",
                    goal.type == Goal.LONG ? Ui.PURPLE_SOFT : Ui.SKY_SOFT,
                    goal.type == Goal.LONG ? Ui.PURPLE_DARK : Ui.SKY_DARK, 10.5f));
            TextView title = Ui.tv(this, goal.title, 18f, Ui.INK, true);
            LinearLayout.LayoutParams tlp = Ui.lp(MATCH, WRAP);
            tlp.topMargin = dp(10);
            box.addView(title, tlp);
            if (goal.desc != null && !goal.desc.isEmpty()) {
                TextView desc = Ui.tv(this, goal.desc, 13f, Ui.SUB, false);
                LinearLayout.LayoutParams dlp = Ui.lp(MATCH, WRAP);
                dlp.topMargin = dp(6);
                box.addView(desc, dlp);
            }
            TextView progressTv = Ui.tv(this, "当前 " + amount(goal.current, goal.unit) + " / "
                    + amount(goal.target, goal.unit) + " · " + (int) Math.round(goal.progress() * 100) + "%"
                    + (goal.isDone() ? " · 已达成" : ""), 12.5f, accent, true);
            LinearLayout.LayoutParams plp = Ui.lp(MATCH, WRAP);
            plp.topMargin = dp(10);
            box.addView(progressTv, plp);
            String dl = goalDeadlineText(goal);
            if (!dl.isEmpty()) {
                LinearLayout.LayoutParams dlp = Ui.lp(MATCH, WRAP);
                dlp.topMargin = dp(4);
                box.addView(Ui.tv(this, "截止：" + (goal.deadline == null || goal.deadline.isEmpty() ? "未设置" : goal.deadline),
                        12f, Ui.SUB, false), dlp);
            }
            TimeUtil.Range weekRange = TimeUtil.range(TimeUtil.WEEK, LocalDate.now());
            long invested = store.totalForGoal(goal.id, weekRange.startMs, weekRange.endMs);
            String timeText = "本周时间投入 " + TimeUi.duration(invested);
            if (goal.weeklyTargetMinutes > 0) {
                timeText += " / 目标 " + TimeUi.duration(goal.weeklyTargetMinutes * 60000L);
            }
            LinearLayout.LayoutParams wtlp = Ui.lp(MATCH, WRAP);
            wtlp.topMargin = dp(6);
            box.addView(Ui.tv(this, timeText, 12f, Ui.SUB, false), wtlp);
            if (!goal.activities.isEmpty()) {
                StringBuilder acts = new StringBuilder();
                for (int i = 0; i < goal.activities.size(); i++) {
                    if (i > 0) {
                        acts.append(" · ");
                    }
                    acts.append(goal.activities.get(i));
                }
                LinearLayout.LayoutParams atlp = Ui.lp(MATCH, WRAP);
                atlp.topMargin = dp(2);
                box.addView(Ui.tv(this, "预设事情：" + acts, 12f, Ui.MUTED, false), atlp);
            }
        }

        List<LinkItem> rels = store.linksOf(nodeId);
        box.addView(formLabel("联系（" + rels.size() + "）"));
        final AlertDialog[] holder = new AlertDialog[1];
        if (rels.isEmpty()) {
            box.addView(Ui.tv(this, "还没有联系。点击下方「添加联系」，把它和其他事项或目标连起来。",
                    12.5f, Ui.MUTED, false));
        } else {
            for (final LinkItem l : rels) {
                final boolean outgoing = l.fromId.equals(nodeId);
                final String otherId = outgoing ? l.toId : l.fromId;
                String otherTitle = store.titleOf(otherId);
                String otherKind = kindLabel(store.kindOf(otherId));
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setBackground(Ui.round(this, Ui.SOFT, 12));
                row.setPadding(dp(10), dp(8), dp(6), dp(8));
                LinearLayout col = new LinearLayout(this);
                col.setOrientation(LinearLayout.VERTICAL);
                TextView line1 = Ui.tv(this, (outgoing ? "→ " : "← ") + l.label + " · " + otherKind,
                        11.5f, linkColor(l.label), true);
                col.addView(line1, Ui.lp(MATCH, WRAP));
                TextView line2 = Ui.tv(this, otherTitle, 13f, Ui.INK, false);
                line2.setMaxLines(2);
                line2.setEllipsize(android.text.TextUtils.TruncateAt.END);
                LinearLayout.LayoutParams l2lp = Ui.lp(MATCH, WRAP);
                l2lp.topMargin = dp(2);
                col.addView(line2, l2lp);
                row.addView(col, Ui.lp(0, WRAP, 1f));
                TextView remove = Ui.tv(this, "移除", 11.5f, Ui.RED, true);
                remove.setPadding(dp(8), dp(8), dp(8), dp(8));
                remove.setClickable(true);
                remove.setOnClickListener(v -> {
                    if (holder[0] != null) {
                        holder[0].dismiss();
                    }
                    store.deleteLink(l.id);
                    refreshAll();
                    showNodeDialog(nodeId);
                });
                row.addView(remove);
                row.setClickable(true);
                row.setOnClickListener(v -> {
                    if (holder[0] != null) {
                        holder[0].dismiss();
                    }
                    showNodeDialog(otherId);
                });
                LinearLayout.LayoutParams rlp = Ui.lp(MATCH, WRAP);
                rlp.topMargin = dp(6);
                box.addView(row, rlp);
            }
        }

        scroll.setLayoutParams(new ViewGroup.LayoutParams(MATCH, WRAP));
        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(scroll)
                .setPositiveButton("编辑", null)
                .setNeutralButton("添加联系", null)
                .setNegativeButton("关闭", null)
                .create();
        holder[0] = dialog;
        dialog.setOnShowListener(d -> {
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setTextColor(Ui.PRIMARY);
            dialog.getButton(DialogInterface.BUTTON_NEUTRAL).setTextColor(Ui.PRIMARY);
            dialog.getButton(DialogInterface.BUTTON_NEGATIVE).setTextColor(Ui.SUB);
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener(v -> {
                dialog.dismiss();
                if (isTask) {
                    showTaskDialog(task, task.quadrant);
                } else {
                    showGoalDialog(goal);
                }
            });
            dialog.getButton(DialogInterface.BUTTON_NEUTRAL).setOnClickListener(v -> {
                dialog.dismiss();
                showLinkDialog(nodeId);
            });
        });
        dialog.show();
    }

    private void showLinkDialog(final String presetFromId) {
        final List<String> ids = new ArrayList<>();
        final List<String> labels = new ArrayList<>();
        for (Goal g : store.goals()) {
            ids.add(g.id);
            labels.add((g.type == Goal.LONG ? "长期目标" : "短期目标") + "｜" + g.title);
        }
        for (TaskItem t : store.tasks()) {
            ids.add(t.id);
            labels.add("事项｜" + t.title);
        }
        if (ids.size() < 2) {
            toast("至少需要两个事项或目标才能建立联系");
            return;
        }

        ScrollView scroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(6), dp(20), dp(8));
        scroll.addView(box);

        box.addView(formLabel("起点"));
        final Spinner spFrom = new Spinner(this);
        spFrom.setAdapter(makeSpinnerAdapter(labels));
        box.addView(wrapSpinner(spFrom), Ui.lp(MATCH, WRAP));

        box.addView(formLabel("终点"));
        final Spinner spTo = new Spinner(this);
        spTo.setAdapter(makeSpinnerAdapter(labels));
        box.addView(wrapSpinner(spTo), Ui.lp(MATCH, WRAP));

        int fromIndex = presetFromId == null ? 0 : Math.max(0, ids.indexOf(presetFromId));
        spFrom.setSelection(fromIndex);
        spTo.setSelection((fromIndex + 1) % ids.size());

        box.addView(formLabel("关系标签"));
        final EditText etLabel = Ui.input(this, "如 推进、属于、支撑", InputType.TYPE_CLASS_TEXT);
        etLabel.setSingleLine(true);
        etLabel.setText("推进");
        etLabel.setSelection(etLabel.getText().length());
        box.addView(etLabel);

        LinearLayout quick = new LinearLayout(this);
        quick.setOrientation(LinearLayout.HORIZONTAL);
        String[] suggestions = {"推进", "属于", "支撑", "依赖", "参考"};
        for (final String s : suggestions) {
            TextView chip = Ui.tv(this, s, 11.5f, linkColor(s), true);
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(0, dp(6), 0, dp(6));
            chip.setBackground(Ui.roundStroke(this, Ui.SOFT, Ui.LINE, 1f, 10));
            chip.setClickable(true);
            chip.setFocusable(true);
            chip.setOnClickListener(v -> {
                etLabel.setText(s);
                etLabel.setSelection(s.length());
            });
            LinearLayout.LayoutParams qlp = Ui.lp(0, WRAP, 1f);
            qlp.setMargins(dp(2), dp(8), dp(2), 0);
            quick.addView(chip, qlp);
        }
        box.addView(quick, Ui.lp(MATCH, WRAP));

        TextView tip = Ui.tv(this, "标签相同且方向相同视为同一条联系；连线颜色由标签决定。", 11f, Ui.MUTED, false);
        LinearLayout.LayoutParams tlp = Ui.lp(MATCH, WRAP);
        tlp.topMargin = dp(10);
        box.addView(tip, tlp);

        scroll.setLayoutParams(new ViewGroup.LayoutParams(MATCH, WRAP));
        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("添加联系")
                .setView(scroll)
                .setPositiveButton("建立联系", null)
                .setNegativeButton("取消", null)
                .create();
        dialog.setOnShowListener(d -> {
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setTextColor(Ui.PRIMARY);
            dialog.getButton(DialogInterface.BUTTON_NEGATIVE).setTextColor(Ui.SUB);
            dialog.getButton(DialogInterface.BUTTON_POSITIVE).setOnClickListener(v -> {
                int fi = spFrom.getSelectedItemPosition();
                int ti = spTo.getSelectedItemPosition();
                if (fi < 0 || ti < 0 || fi >= ids.size() || ti >= ids.size()) {
                    return;
                }
                if (fi == ti) {
                    toast("起点和终点不能相同");
                    return;
                }
                String label = etLabel.getText().toString().trim();
                if (label.isEmpty()) {
                    label = "关联";
                }
                if (store.addLink(ids.get(fi), ids.get(ti), label)) {
                    dialog.dismiss();
                    refreshAll();
                    toast("已建立联系");
                } else {
                    toast("这两个节点之间已存在相同的联系");
                }
            });
        });
        dialog.show();
    }

    private ArrayAdapter<String> makeSpinnerAdapter(List<String> labels) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, labels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return adapter;
    }

    private View wrapSpinner(Spinner spinner) {
        FrameLayout frame = new FrameLayout(this);
        frame.setBackground(Ui.roundStroke(this, Ui.SOFT, Ui.LINE, 1f, 12));
        frame.setPadding(dp(4), dp(2), dp(4), dp(2));
        spinner.setBackground(null);
        frame.addView(spinner, new FrameLayout.LayoutParams(MATCH, WRAP));
        return frame;
    }

    private String kindLabel(String kindKey) {
        if ("long".equals(kindKey)) {
            return "长期目标";
        }
        if ("short".equals(kindKey)) {
            return "短期目标";
        }
        if ("task".equals(kindKey)) {
            return "事项";
        }
        return "节点";
    }

    private static int linkColor(String label) {
        if ("推进".equals(label)) {
            return Ui.PRIMARY;
        }
        if ("属于".equals(label)) {
            return Ui.SKY;
        }
        if ("支撑".equals(label)) {
            return Ui.GREEN;
        }
        if ("依赖".equals(label)) {
            return Ui.AMBER;
        }
        if ("参考".equals(label)) {
            return 0xFF8B5CF6;
        }
        return Ui.SLATE;
    }

    private static String amount(double value, String unit) {
        String n = Ui.num(value);
        if (unit == null || unit.isEmpty()) {
            return n;
        }
        return n + " " + unit;
    }

    private void setRowRipple(View view) {
        view.setClickable(true);
        view.setFocusable(true);
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(0x16000000), null,
                Ui.round(this, Color.BLACK, 10)));
    }

    private static int withAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }
}
