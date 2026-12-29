package com.shixu;

import a.a0;
import a.c0;
import a.d0;
import a.e;
import a.j;
import a.k;
import a.n;
import a.o;
import a.p;
import a.q;
import a.r;
import a.u;
import a.w;
import a.y;
import a.z;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.shixu.MainActivity;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final class MainActivity extends Activity {
    public static final /* synthetic */ int k = 0;

    /* renamed from: a, reason: collision with root package name */
    public a0 f29a;
    public FrameLayout d;
    public int g;
    public TextView h;
    public int b = 1;
    public LocalDate c = LocalDate.now();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final p j = new p(this);

    public final LinearLayout a(ScrollView scrollView) {
        LinearLayout g = d0.g(this);
        int i = d0.i(this, 20.0f);
        g.setPadding(i, d0.i(this, 20.0f), i, d0.i(this, 30.0f));
        scrollView.addView(g, new FrameLayout.LayoutParams(-1, -2));
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v34, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r11v13, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r11v14, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r20v15, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r7v17, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    public final void b() {
        ScrollView a2;
        c0 c0Var;
        int i;
        int min;
        w wVar;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        int i2;
        LinearLayout linearLayout3;
        this.h = null;
        this.d.removeAllViews();
        int i3 = this.g;
        if (i3 == 0) {
            ScrollView scrollView = new ScrollView(this);
            scrollView.setFillViewport(true);
            scrollView.setClipToPadding(false);
            ?? a3 = a(scrollView);
            w a4 = this.f29a.a();
            c0 f = j.f(0, LocalDate.now());
            ArrayList c = this.f29a.c(f.c, f.d);
            int i4 = d0.b;
            a3.addView(d0.b(this, "时序", 31.0f, i4));
            String format = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy年M月d日 EEEE", Locale.CHINA));
            int i5 = d0.c;
            d0.a(a3, d0.p(this, format, 13.0f, i5), -1, -2, 0, 4, 0, 0);
            d0.a(a3, d0.p(this, "把每一天，过成看得见的样子。", 15.0f, i5), -1, -2, 0, 3, 0, 20);
            ?? d = d0.d(this);
            int i6 = d0.d;
            d.setBackground(d0.m(i6, 22.0f, this));
            LinearLayout n = d0.n(this);
            LinearLayout g = d0.g(this);
            g.addView(d0.p(this, "今日已投入", 13.0f, Color.parseColor("#C7E1D8")));
            d0.a(g, d0.b(this, d0.j(this.f29a.m(f.c, f.d)), 27.0f, -1), -1, -2, 0, 4, 0, 0);
            n.addView(g, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView e = d0.e(this, c.size() + " 次记录", i6);
            e.setBackground(d0.m(Color.parseColor("#DDF3E9"), 30.0f, this));
            n.addView(e);
            d.addView(n);
            a3.addView(d, new LinearLayout.LayoutParams(-1, -2));
            LinearLayout d2 = d0.d(this);
            if (a4 == null) {
                d2.addView(d0.b(this, "此刻，你在做什么？", 20.0f, i4));
                ?? r20 = d2;
                d0.a(r20, d0.p(this, "给这段时间一个名字，再归入一个目标。", 13.0f, i5), -1, -2, 0, 5, 0, 16);
                ArrayList f2 = this.f29a.f();
                AutoCompleteTextView autoCompleteTextView = new AutoCompleteTextView(this);
                autoCompleteTextView.setTextSize(16.0f);
                autoCompleteTextView.setTextColor(i4);
                autoCompleteTextView.setHintTextColor(Color.parseColor("#9AA59F"));
                autoCompleteTextView.setHint("例如：阅读、项目推进、晨跑");
                autoCompleteTextView.setSingleLine(true);
                autoCompleteTextView.setThreshold(1);
                autoCompleteTextView.setPadding(d0.i(this, 14.0f), 0, d0.i(this, 14.0f), 0);
                autoCompleteTextView.setBackground(d0.m(Color.parseColor("#F4F6F3"), 12.0f, this));
                d0.a(r20, autoCompleteTextView, -1, 52, 0, 0, 0, 11);
                Spinner spinner = new Spinner(this);
                ArrayList arrayList = new ArrayList();
                int size = f2.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = f2.get(i7);
                    i7++;
                    arrayList.add(((z) obj).b);
                }
                ArrayAdapter arrayAdapter = new ArrayAdapter(this, R.layout.simple_spinner_item, arrayList);
                arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter((SpinnerAdapter) arrayAdapter);
                int i8 = d0.f;
                GradientDrawable m = d0.m(-1, 12.0f, this);
                m.setStroke(d0.i(this, 1.0f), i8);
                spinner.setBackground(m);
                spinner.setPadding(d0.i(this, 10.0f), 0, d0.i(this, 10.0f), 0);
                d0.a(r20, spinner, -1, 50, 0, 0, 0, 14);
                spinner.setOnItemSelectedListener(new q(this, f2, autoCompleteTextView));
                LinearLayout n2 = d0.n(this);
                int i9 = d0.d;
                TextView c2 = d0.c(this, "开始计时", i9, -1);
                c2.setOnClickListener(new o(this, f2, autoCompleteTextView, spinner));
                n2.addView(c2, new LinearLayout.LayoutParams(0, d0.i(this, 50.0f), 1.0f));
                TextView c3 = d0.c(this, "手动补录", d0.e, i9);
                c3.setOnClickListener(new k(this, 2));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, d0.i(this, 50.0f), 1.0f);
                layoutParams.leftMargin = d0.i(this, 10.0f);
                n2.addView(c3, layoutParams);
                r20.addView(n2);
                wVar = a4;
                linearLayout = r20;
            } else {
                wVar = a4;
                z e2 = this.f29a.e(wVar.b);
                int i10 = e2 == null ? i6 : e2.c;
                LinearLayout n3 = d0.n(this);
                View view = new View(this);
                view.setBackground(d0.m(wVar.f ? i10 : d0.g, 20.0f, this));
                n3.addView(view, new LinearLayout.LayoutParams(d0.i(this, 9.0f), d0.i(this, 9.0f)));
                d0.a(n3, d0.b(this, wVar.f ? "正在记录" : "已暂停", 13.0f, i10), -2, -2, 7, 0, 0, 0);
                d2.addView(n3);
                d0.a(d2, d0.b(this, wVar.f25a, 23.0f, i4), -1, -2, 0, 13, 0, 2);
                d2.addView(d0.p(this, e2 == null ? "未分类" : e2.b, 13.0f, i5));
                TextView b = d0.b(this, d0.f(wVar.a(System.currentTimeMillis())), 43.0f, i4);
                this.h = b;
                b.setTypeface(Typeface.create("sans-serif-light", 0));
                this.h.setGravity(17);
                d0.a(d2, this.h, -1, -2, 0, 16, 0, 3);
                TextView p = d0.p(this, "开始于 " + d0.h(wVar.c), 12.0f, i5);
                p.setGravity(17);
                d2.addView(p);
                LinearLayout n4 = d0.n(this);
                TextView c4 = d0.c(this, wVar.f ? "暂停" : "继续", d0.e, i6);
                c4.setOnClickListener(new k(this, 3));
                n4.addView(c4, new LinearLayout.LayoutParams(0, d0.i(this, 50.0f), 1.0f));
                TextView c5 = d0.c(this, "完成并保存", i6, -1);
                c5.setOnClickListener(new k(this, 4));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, d0.i(this, 50.0f), 1.5f);
                layoutParams2.leftMargin = d0.i(this, 10.0f);
                n4.addView(c5, layoutParams2);
                LinearLayout linearLayout4 = d2;
                d0.a(linearLayout4, n4, -1, -2, 0, 18, 0, 0);
                TextView p2 = d0.p(this, "放弃本次计时", 12.0f, i5);
                p2.setGravity(17);
                p2.setOnClickListener(new k(this, 1));
                d0.a(linearLayout4, p2, -1, 40, 0, 6, 0, -8);
                linearLayout = linearLayout4;
            }
            d0.a(a3, linearLayout, -1, -2, 0, 14, 0, 0);
            if (wVar == null) {
                d0.a(a3, d0.b(this, "快速开始", 18.0f, d0.b), -1, -2, 0, 24, 0, 3);
                d0.a(a3, d0.p(this, "点击预设事情，立即开始记录", 12.0f, d0.c), -1, -2, 0, 0, 0, 10);
                ViewGroup viewGroup = a3;
                HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
                horizontalScrollView.setHorizontalScrollBarEnabled(false);
                LinearLayout n5 = d0.n(this);
                ArrayList f3 = this.f29a.f();
                int size2 = f3.size();
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        linearLayout3 = n5;
                        break;
                    }
                    Object obj2 = f3.get(i12);
                    i12++;
                    z zVar = (z) obj2;
                    ArrayList arrayList2 = zVar.e;
                    int size3 = arrayList2.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size3) {
                            break;
                        }
                        Object obj3 = arrayList2.get(i13);
                        i13++;
                        String str = (String) obj3;
                        int i14 = i11 + 1;
                        if (i11 >= 10) {
                            i11 = i14;
                            break;
                        }
                        TextView e3 = d0.e(this, str, zVar.c);
                        e3.setOnClickListener(new e(this, str, zVar));
                        d0.a(n5, e3, -2, -2, 0, 0, 8, 0);
                        i11 = i14;
                    }
                    linearLayout3 = n5;
                    if (i11 >= 10) {
                        break;
                    } else {
                        n5 = linearLayout3;
                    }
                }
                horizontalScrollView.addView(linearLayout3);
                i2 = -2;
                viewGroup.addView(horizontalScrollView, new LinearLayout.LayoutParams(-1, -2));
                linearLayout2 = viewGroup;
            } else {
                linearLayout2 = a3;
                i2 = -2;
            }
            LinearLayout n6 = d0.n(this);
            int i15 = d0.b;
            n6.addView(d0.b(this, "最近记录", 19.0f, i15), new LinearLayout.LayoutParams(0, i2, 1.0f));
            int i16 = d0.c;
            n6.addView(d0.p(this, "点击可编辑", 12.0f, i16));
            d0.a(linearLayout2, n6, -1, -2, 0, 27, 0, 11);
            ArrayList b2 = this.f29a.b();
            if (b2.isEmpty()) {
                LinearLayout d3 = d0.d(this);
                TextView b3 = d0.b(this, "第一段时光，等你记录", 16.0f, i15);
                b3.setGravity(17);
                d3.addView(b3);
                TextView p3 = d0.p(this, "完成计时或手动补录后，记录会出现在这里。", 13.0f, i16);
                p3.setGravity(17);
                d0.a(d3, p3, -1, -2, 0, 7, 0, 0);
                linearLayout2.addView(d3);
            } else {
                int min2 = Math.min(12, b2.size());
                int i17 = 0;
                while (i17 < min2) {
                    final y yVar = (y) b2.get(i17);
                    z e4 = this.f29a.e(yVar.c);
                    int i18 = e4 == null ? d0.c : e4.c;
                    ?? n7 = d0.n(this);
                    n7.setPadding(d0.i(this, 14.0f), d0.i(this, 13.0f), d0.i(this, 14.0f), d0.i(this, 13.0f));
                    n7.setBackground(d0.m(-1, 16.0f, this));
                    View view2 = new View(this);
                    view2.setBackground(d0.m(i18, 8.0f, this));
                    n7.addView(view2, new LinearLayout.LayoutParams(d0.i(this, 4.0f), d0.i(this, 42.0f)));
                    LinearLayout g2 = d0.g(this);
                    g2.addView(d0.b(this, yVar.b, 15.0f, d0.b));
                    StringBuilder sb = new StringBuilder();
                    sb.append(e4 == null ? "未分类" : e4.b);
                    sb.append("  ·  ");
                    ArrayList arrayList3 = b2;
                    sb.append(new SimpleDateFormat("M月d日 HH:mm", Locale.CHINA).format(new Date(yVar.d)));
                    String sb2 = sb.toString();
                    int i19 = d0.c;
                    g2.addView(d0.p(this, sb2, 12.0f, i19));
                    String str2 = yVar.f;
                    if (str2 != null && !str2.trim().isEmpty()) {
                        TextView p4 = d0.p(this, yVar.f, 12.0f, i19);
                        p4.setMaxLines(1);
                        g2.addView(p4);
                    }
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams3.leftMargin = d0.i(this, 12.0f);
                    layoutParams3.rightMargin = d0.i(this, 8.0f);
                    n7.addView(g2, layoutParams3);
                    n7.addView(d0.b(this, d0.j(yVar.e), 14.0f, i18));
                    final int i20 = 1;
                    n7.setOnClickListener(new View.OnClickListener(this) { // from class: a.m
                        public final /* synthetic */ MainActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            int i21 = i20;
                            Object obj4 = yVar;
                            MainActivity mainActivity = this.b;
                            switch (i21) {
                                case 0:
                                    int i22 = MainActivity.k;
                                    mainActivity.getClass();
                                    j.c(mainActivity, (z) obj4);
                                    break;
                                default:
                                    int i23 = MainActivity.k;
                                    mainActivity.getClass();
                                    j.b(mainActivity, (y) obj4);
                                    break;
                            }
                        }
                    });
                    d0.a(linearLayout2, n7, -1, -2, 0, 0, 0, 9);
                    i17++;
                    b2 = arrayList3;
                }
            }
            a2 = scrollView;
        } else if (i3 == 1) {
            ScrollView scrollView2 = new ScrollView(this);
            scrollView2.setFillViewport(true);
            scrollView2.setClipToPadding(false);
            ?? a5 = a(scrollView2);
            LinearLayout n8 = d0.n(this);
            LinearLayout g3 = d0.g(this);
            g3.addView(d0.b(this, "目标分类", 28.0f, d0.b));
            g3.addView(d0.p(this, "让每一份投入，都有方向。", 13.0f, d0.c));
            n8.addView(g3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView c6 = d0.c(this, "新建目标", d0.d, -1);
            c6.setOnClickListener(new k(this, 0));
            n8.addView(c6, new LinearLayout.LayoutParams(-2, d0.i(this, 44.0f)));
            a5.addView(n8);
            c0 f4 = j.f(1, LocalDate.now());
            ArrayList f5 = this.f29a.f();
            int size4 = f5.size();
            int i21 = 0;
            long j = 0;
            while (i21 < size4) {
                Object obj4 = f5.get(i21);
                i21++;
                j += ((z) obj4).d * 60000;
            }
            long m2 = this.f29a.m(f4.c, f4.d);
            LinearLayout d4 = d0.d(this);
            LinearLayout n9 = d0.n(this);
            n9.addView(d0.b(this, "本周目标投入", 15.0f, d0.b), new LinearLayout.LayoutParams(0, -2, 1.0f));
            String str3 = d0.j(m2) + " / " + d0.j(j);
            int i22 = d0.d;
            n9.addView(d0.b(this, str3, 14.0f, i22));
            d4.addView(n9);
            ProgressBar progressBar = new ProgressBar(this, null, R.attr.progressBarStyleHorizontal);
            progressBar.setMax(100);
            progressBar.setProgressTintList(ColorStateList.valueOf(i22));
            progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(d0.f));
            progressBar.setProgress(j == 0 ? 0 : (int) Math.min(100L, Math.round((m2 * 100.0d) / j)));
            d0.a(d4, progressBar, -1, 7, 0, 13, 0, 0);
            d0.a(a5, d4, -1, -2, 0, 20, 0, 16);
            int size5 = f5.size();
            int i23 = 0;
            while (i23 < size5) {
                Object obj5 = f5.get(i23);
                i23++;
                final z zVar2 = (z) obj5;
                ?? d5 = d0.d(this);
                LinearLayout n10 = d0.n(this);
                View view3 = new View(this);
                int i24 = zVar2.c;
                ArrayList arrayList4 = zVar2.e;
                view3.setBackground(d0.m(i24, 20.0f, this));
                n10.addView(view3, new LinearLayout.LayoutParams(d0.i(this, 11.0f), d0.i(this, 11.0f)));
                TextView b4 = d0.b(this, zVar2.b, 19.0f, d0.b);
                d0.a(n10, b4, -2, -2, 9, 0, 0, 0);
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) b4.getLayoutParams();
                layoutParams4.width = 0;
                layoutParams4.weight = 1.0f;
                TextView p5 = d0.p(this, "编辑", 13.0f, d0.d);
                p5.setPadding(d0.i(this, 12.0f), d0.i(this, 8.0f), 0, d0.i(this, 8.0f));
                n10.addView(p5);
                d5.addView(n10);
                long n11 = this.f29a.n(zVar2.f28a, f4.c, f4.d);
                long j2 = zVar2.d * 60000;
                if (j2 == 0) {
                    c0Var = f4;
                    i = size5;
                    min = 0;
                } else {
                    c0Var = f4;
                    i = size5;
                    min = (int) Math.min(100L, Math.round((n11 * 100.0d) / j2));
                }
                LinearLayout n12 = d0.n(this);
                ArrayList arrayList5 = f5;
                n12.addView(d0.b(this, d0.j(n11), 23.0f, zVar2.c), new LinearLayout.LayoutParams(0, -2, 1.0f));
                String str4 = "周目标 " + d0.j(j2) + "  ·  " + min + "%";
                int i25 = d0.c;
                n12.addView(d0.p(this, str4, 12.0f, i25));
                d0.a(d5, n12, -1, -2, 0, 15, 0, 7);
                int i26 = zVar2.c;
                ProgressBar progressBar2 = new ProgressBar(this, null, R.attr.progressBarStyleHorizontal);
                progressBar2.setMax(100);
                progressBar2.setProgressTintList(ColorStateList.valueOf(i26));
                progressBar2.setProgressBackgroundTintList(ColorStateList.valueOf(d0.f));
                progressBar2.setProgress(min);
                d5.addView(progressBar2, new LinearLayout.LayoutParams(-1, d0.i(this, 7.0f)));
                d0.a(d5, d0.p(this, "预设事情", 12.0f, i25), -1, -2, 0, 16, 0, 7);
                HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(this);
                horizontalScrollView2.setHorizontalScrollBarEnabled(false);
                LinearLayout n13 = d0.n(this);
                int size6 = arrayList4.size();
                int i27 = 0;
                while (i27 < size6) {
                    Object obj6 = arrayList4.get(i27);
                    i27++;
                    d0.a(n13, d0.e(this, (String) obj6, zVar2.c), -2, -2, 0, 0, 7, 0);
                }
                if (arrayList4.isEmpty()) {
                    n13.addView(d0.p(this, "尚未设置，可在编辑中添加", 12.0f, d0.c));
                }
                horizontalScrollView2.addView(n13);
                d5.addView(horizontalScrollView2);
                final int i28 = 0;
                d5.setOnClickListener(new View.OnClickListener(this) { // from class: a.m
                    public final /* synthetic */ MainActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view32) {
                        int i212 = i28;
                        Object obj42 = zVar2;
                        MainActivity mainActivity = this.b;
                        switch (i212) {
                            case 0:
                                int i222 = MainActivity.k;
                                mainActivity.getClass();
                                j.c(mainActivity, (z) obj42);
                                break;
                            default:
                                int i232 = MainActivity.k;
                                mainActivity.getClass();
                                j.b(mainActivity, (y) obj42);
                                break;
                        }
                    }
                });
                d0.a(a5, d5, -1, -2, 0, 0, 0, 12);
                f4 = c0Var;
                size5 = i;
                f5 = arrayList5;
            }
            a2 = scrollView2;
        } else if (i3 == 2) {
            ?? g4 = d0.g(this);
            g4.setPadding(d0.i(this, 20.0f), d0.i(this, 20.0f), d0.i(this, 20.0f), d0.i(this, 12.0f));
            g4.addView(d0.b(this, "目标思维导图", 28.0f, d0.b));
            int i29 = d0.c;
            g4.addView(d0.p(this, "从人生目标，看见每一件事情的去向。", 13.0f, i29));
            ?? n14 = d0.n(this);
            Spinner spinner2 = new Spinner(this);
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(this, R.layout.simple_spinner_item, new String[]{"全部时间", "今日", "本周", "本月", "今年"});
            arrayAdapter2.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
            spinner2.setAdapter((SpinnerAdapter) arrayAdapter2);
            spinner2.setSelection(0);
            n14.addView(spinner2, new LinearLayout.LayoutParams(0, d0.i(this, 48.0f), 1.0f));
            TextView c7 = d0.c(this, "复位", d0.e, d0.d);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, d0.i(this, 44.0f));
            layoutParams5.leftMargin = d0.i(this, 10.0f);
            n14.addView(c7, layoutParams5);
            d0.a(g4, n14, -1, -2, 0, 14, 0, 10);
            u uVar = new u(this, this.f29a);
            c7.setOnClickListener(new k(uVar, 7));
            spinner2.setOnItemSelectedListener(new r(uVar));
            g4.addView(uVar, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            TextView p6 = d0.p(this, "点击目标展开或收起 · 拖动查看 · 双指缩放", 12.0f, i29);
            p6.setGravity(17);
            d0.a(g4, p6, -1, 28, 0, 5, 0, 0);
            a2 = g4;
        } else {
            a2 = j.a(this);
        }
        this.d.addView(a2, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void c(int i) {
        this.g = i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                b();
                return;
            }
            int i3 = i2 == i ? 1 : 0;
            ((TextView) arrayList.get(i2)).setTextColor(i3 != 0 ? d0.d : d0.c);
            ((TextView) arrayList.get(i2)).setTypeface(Typeface.create("sans-serif", i3));
            ((View) this.f.get(i2)).setBackgroundColor(i3 != 0 ? d0.d : 0);
            i2++;
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String jSONObject;
        super.onActivityResult(i, i2, intent);
        if (i == 4101 && i2 == -1 && intent != null && intent.getData() != null) {
            OutputStream outputStream = null;
            try {
                try {
                    try {
                        OutputStream openOutputStream = getContentResolver().openOutputStream(intent.getData());
                        if (openOutputStream == null) {
                            throw new IllegalStateException("无法写入文件");
                        }
                        a0 a0Var = this.f29a;
                        synchronized (a0Var) {
                            jSONObject = a0Var.b.toString();
                        }
                        openOutputStream.write(jSONObject.getBytes(StandardCharsets.UTF_8));
                        openOutputStream.flush();
                        d0.q(this, "已导出数据，可在「时象」中导入");
                        openOutputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    d0.q(this, "导出失败，请重试");
                    if (0 != 0) {
                        outputStream.close();
                    }
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        outputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        a0 a0Var;
        super.onCreate(bundle);
        synchronized (a0.class) {
            try {
                if (a0.c == null) {
                    a0.c = new a0(getApplicationContext());
                }
                a0Var = a0.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f29a = a0Var;
        Window window = getWindow();
        int i = d0.f7a;
        window.setStatusBarColor(i);
        window.setNavigationBarColor(-1);
        window.getDecorView().setSystemUiVisibility(8192);
        LinearLayout g = d0.g(this);
        g.setBackgroundColor(i);
        FrameLayout frameLayout = new FrameLayout(this);
        this.d = frameLayout;
        g.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout g2 = d0.g(this);
        g2.setBackgroundColor(-1);
        View view = new View(this);
        view.setBackgroundColor(d0.f);
        g2.addView(view, new LinearLayout.LayoutParams(-1, d0.i(this, 1.0f)));
        LinearLayout n = d0.n(this);
        String[] strArr = {"记录", "目标", "导图", "复盘"};
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout g3 = d0.g(this);
            g3.setGravity(17);
            g3.setClickable(true);
            g3.setOnClickListener(new n(this, i2, 0));
            View view2 = new View(this);
            view2.setBackground(d0.m(d0.d, 4.0f, this));
            g3.addView(view2, new LinearLayout.LayoutParams(d0.i(this, 24.0f), d0.i(this, 3.0f)));
            TextView b = d0.b(this, strArr[i2], 13.0f, d0.c);
            b.setGravity(17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = d0.i(this, 7.0f);
            g3.addView(b, layoutParams);
            this.e.add(b);
            this.f.add(view2);
            n.addView(g3, new LinearLayout.LayoutParams(0, -1, 1.0f));
        }
        g2.addView(n, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        g.addView(g2, new LinearLayout.LayoutParams(-1, d0.i(this, 68.0f)));
        setContentView(g);
        c(0);
    }

    @Override // android.app.Activity
    public final void onPause() {
        this.i.removeCallbacks(this.j);
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        Handler handler = this.i;
        p pVar = this.j;
        handler.removeCallbacks(pVar);
        handler.post(pVar);
        FrameLayout frameLayout = this.d;
        if (frameLayout == null || frameLayout.getChildCount() <= 0) {
            return;
        }
        b();
    }
}
