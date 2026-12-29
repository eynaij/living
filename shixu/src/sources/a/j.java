package a;

import android.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.shixu.MainActivity;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public abstract class j {
    public static ScrollView a(MainActivity mainActivity) {
        int size;
        long j;
        String sb;
        c0 c0Var;
        LinearLayout linearLayout;
        String sb2;
        String optString;
        a0 a0Var = mainActivity.f29a;
        int i = mainActivity.b;
        c0 f = f(i, mainActivity.c);
        c0 f2 = f(i, g(i, mainActivity.c, -1));
        ArrayList f3 = a0Var.f();
        long m = a0Var.m(f.c, f.d);
        long m2 = a0Var.m(f2.c, f2.d);
        ArrayList c = a0Var.c(f.c, f.d);
        long j2 = f.c;
        long j3 = f.d;
        synchronized (a0Var) {
            try {
                HashSet hashSet = new HashSet();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                ArrayList c2 = a0Var.c(j2, j3);
                int size2 = c2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    hashSet.add(simpleDateFormat.format(new Date(((y) c2.get(i2)).d)));
                }
                size = hashSet.size();
            } finally {
            }
        }
        ScrollView scrollView = new ScrollView(mainActivity);
        scrollView.setFillViewport(true);
        scrollView.setClipToPadding(false);
        LinearLayout g = d0.g(mainActivity);
        int i3 = d0.i(mainActivity, 20.0f);
        g.setPadding(i3, d0.i(mainActivity, 20.0f), i3, d0.i(mainActivity, 30.0f));
        scrollView.addView(g);
        g.addView(d0.b(mainActivity, "统计复盘", 28.0f, d0.b));
        g.addView(d0.p(mainActivity, "不只记录时间，也理解时间的意义。", 13.0f, d0.c));
        LinearLayout n = d0.n(mainActivity);
        String[] strArr = {"日", "周", "月", "年"};
        int i4 = 0;
        while (i4 < 4) {
            TextView b = d0.b(mainActivity, strArr[i4], 14.0f, i == i4 ? -1 : d0.c);
            b.setGravity(17);
            b.setBackground(d0.m(i == i4 ? d0.d : 0, 12.0f, mainActivity));
            b.setOnClickListener(new n(mainActivity, i4, 1));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, d0.i(mainActivity, 40.0f), 1.0f);
            layoutParams.setMargins(d0.i(mainActivity, 3.0f), 0, d0.i(mainActivity, 3.0f), 0);
            n.addView(b, layoutParams);
            i4++;
            g = g;
            scrollView = scrollView;
        }
        LinearLayout linearLayout2 = g;
        ScrollView scrollView2 = scrollView;
        n.setBackground(d0.m(-1, 14.0f, mainActivity));
        n.setPadding(d0.i(mainActivity, 2.0f), d0.i(mainActivity, 2.0f), d0.i(mainActivity, 2.0f), d0.i(mainActivity, 2.0f));
        d0.a(linearLayout2, n, -1, -2, 0, 18, 0, 12);
        LinearLayout n2 = d0.n(mainActivity);
        int i5 = d0.d;
        TextView p = d0.p(mainActivity, "〈  上一期", 13.0f, i5);
        p.setGravity(17);
        p.setOnClickListener(new n(mainActivity, i, 2));
        n2.addView(p, new LinearLayout.LayoutParams(0, d0.i(mainActivity, 40.0f), 1.0f));
        String str = f.e;
        int i6 = d0.b;
        TextView b2 = d0.b(mainActivity, str, 15.0f, i6);
        b2.setGravity(17);
        b2.setOnClickListener(new k(mainActivity, 5));
        ArrayList arrayList = f3;
        n2.addView(b2, new LinearLayout.LayoutParams(0, d0.i(mainActivity, 40.0f), 1.4f));
        TextView p2 = d0.p(mainActivity, "下一期  〉", 13.0f, i5);
        p2.setGravity(17);
        p2.setOnClickListener(new n(mainActivity, i, 3));
        n2.addView(p2, new LinearLayout.LayoutParams(0, d0.i(mainActivity, 40.0f), 1.0f));
        linearLayout2.addView(n2);
        LinearLayout d = d0.d(mainActivity);
        d.setBackground(d0.m(i5, 20.0f, mainActivity));
        d.addView(d0.p(mainActivity, "本期总投入", 13.0f, Color.parseColor("#C7E1D8")));
        d0.a(d, d0.b(mainActivity, d0.j(m), 30.0f, -1), -1, -2, 0, 5, 0, 7);
        if (m2 == 0) {
            sb = m == 0 ? "与上一期一样，等待新的开始" : "较上一期新增 " + d0.j(m);
            j = 0;
        } else {
            j = 0;
            double d2 = ((m - m2) * 100.0d) / m2;
            if (Math.abs(d2) < 0.5d) {
                sb = "与上一期基本持平";
            } else {
                StringBuilder sb3 = new StringBuilder("较上一期");
                sb3.append(d2 > 0.0d ? "增加 " : "减少 ");
                sb3.append(String.format(Locale.CHINA, "%.0f%%", Double.valueOf(Math.abs(d2))));
                sb = sb3.toString();
            }
        }
        d.addView(d0.p(mainActivity, sb, 13.0f, Color.parseColor("#DDF3E9")));
        d0.a(linearLayout2, d, -1, -2, 0, 5, 0, 12);
        LinearLayout n3 = d0.n(mainActivity);
        n3.addView(d(mainActivity, c.size() + " 次", "时间记录"), new LinearLayout.LayoutParams(0, d0.i(mainActivity, 88.0f), 1.0f));
        LinearLayout d3 = d(mainActivity, size + " 天", "有记录的日子");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, d0.i(mainActivity, 88.0f), 1.0f);
        layoutParams2.leftMargin = d0.i(mainActivity, 10.0f);
        n3.addView(d3, layoutParams2);
        linearLayout2.addView(n3);
        LinearLayout d4 = d0.d(mainActivity);
        d4.addView(d0.b(mainActivity, "投入节奏", 18.0f, i6));
        d4.addView(d0.p(mainActivity, i == 0 ? "24 小时分布 · 柱顶数值为分钟" : i == 1 ? "周一至周日 · 柱顶数值为小时" : i == 2 ? "本月每日投入" : "逐月投入 · 柱顶数值为小时", 12.0f, d0.c));
        a aVar = new a(mainActivity);
        ArrayList arrayList2 = new ArrayList();
        if (i == 0) {
            for (int i7 = 0; i7 < 24; i7++) {
                long j4 = (i7 * 3600000) + f.c;
                arrayList2.add(new b0(String.valueOf(i7), j4, j4 + 3600000));
            }
        } else if (i == 1) {
            String[] strArr2 = {"一", "二", "三", "四", "五", "六", "日"};
            for (int i8 = 0; i8 < 7; i8++) {
                LocalDate plusDays = f.f5a.plusDays(i8);
                arrayList2.add(new b0(strArr2[i8], e(plusDays), e(plusDays.plusDays(1L))));
            }
        } else if (i == 2) {
            int lengthOfMonth = f.f5a.lengthOfMonth();
            for (int i9 = 1; i9 <= lengthOfMonth; i9++) {
                LocalDate withDayOfMonth = f.f5a.withDayOfMonth(i9);
                arrayList2.add(new b0(String.valueOf(i9), e(withDayOfMonth), e(withDayOfMonth.plusDays(1L))));
            }
        } else {
            for (int i10 = 1; i10 <= 12; i10++) {
                LocalDate of = LocalDate.of(f.f5a.getYear(), i10, 1);
                arrayList2.add(new b0(i10 + "月", e(of), e(of.plusMonths(1L))));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList2.size();
        for (int i11 = 0; i11 < size3; i11++) {
            b0 b0Var = (b0) arrayList2.get(i11);
            arrayList3.add(Long.valueOf(a0Var.m(b0Var.b, b0Var.c)));
            arrayList4.add(b0Var.f3a);
            arrayList2 = arrayList2;
        }
        aVar.f0a = 0;
        ArrayList arrayList5 = aVar.c;
        arrayList5.clear();
        arrayList5.addAll(arrayList3);
        ArrayList arrayList6 = aVar.d;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        aVar.invalidate();
        d0.a(d4, aVar, -1, 190, 0, 8, 0, 0);
        d0.a(linearLayout2, d4, -1, -2, 0, 12, 0, 0);
        LinearLayout d5 = d0.d(mainActivity);
        d5.addView(d0.b(mainActivity, "目标分布", 18.0f, d0.b));
        d5.addView(d0.p(mainActivity, "看看时间正在塑造哪一个你", 12.0f, d0.c));
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        int size4 = arrayList.size();
        String str2 = "暂无";
        long j5 = j;
        int i12 = 0;
        while (i12 < size4) {
            int i13 = i12 + 1;
            z zVar = (z) arrayList.get(i12);
            long j6 = j5;
            LinearLayout linearLayout3 = d5;
            int i14 = size4;
            j5 = a0Var.n(zVar.f28a, f.c, f.d);
            arrayList7.add(Long.valueOf(j5));
            arrayList8.add(Integer.valueOf(zVar.c));
            if (j5 > j6) {
                str2 = zVar.b;
            } else {
                j5 = j6;
            }
            i12 = i13;
            size4 = i14;
            d5 = linearLayout3;
        }
        long j7 = j5;
        LinearLayout linearLayout4 = d5;
        a aVar2 = new a(mainActivity);
        aVar2.f0a = 1;
        ArrayList arrayList9 = aVar2.c;
        arrayList9.clear();
        arrayList9.addAll(arrayList7);
        ArrayList arrayList10 = aVar2.e;
        arrayList10.clear();
        arrayList10.addAll(arrayList8);
        aVar2.f = m;
        aVar2.invalidate();
        d0.a(linearLayout4, aVar2, -1, 190, 0, 5, 0, 4);
        int i15 = 0;
        while (i15 < arrayList.size()) {
            z zVar2 = (z) arrayList.get(i15);
            c0 c0Var2 = f;
            long longValue = ((Long) arrayList7.get(i15)).longValue();
            LinearLayout n4 = d0.n(mainActivity);
            View view = new View(mainActivity);
            int i16 = i15;
            ArrayList arrayList11 = arrayList7;
            view.setBackground(d0.m(zVar2.c, 10.0f, mainActivity));
            n4.addView(view, new LinearLayout.LayoutParams(d0.i(mainActivity, 8.0f), d0.i(mainActivity, 8.0f)));
            TextView p3 = d0.p(mainActivity, zVar2.b, 13.0f, d0.b);
            d0.a(n4, p3, -2, -2, 9, 0, 0, 0);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) p3.getLayoutParams();
            layoutParams3.width = 0;
            layoutParams3.weight = 1.0f;
            int round = m == j ? 0 : Math.round((longValue * 100.0f) / m);
            n4.addView(d0.p(mainActivity, d0.j(longValue), 12.0f, d0.c));
            TextView b3 = d0.b(mainActivity, round + "%", 13.0f, zVar2.c);
            b3.setGravity(8388613);
            d0.a(n4, b3, 48, -2, 5, 0, 0, 0);
            d0.a(linearLayout4, n4, -1, 38, 0, 0, 0, 0);
            i15 = i16 + 1;
            f = c0Var2;
            arrayList7 = arrayList11;
        }
        c0 c0Var3 = f;
        d0.a(linearLayout2, linearLayout4, -1, -2, 0, 12, 0, 0);
        LinearLayout d6 = d0.d(mainActivity);
        d6.addView(d0.b(mainActivity, "本期复盘", 18.0f, d0.b));
        d6.addView(d0.p(mainActivity, "自动观察", 12.0f, d0.d));
        int size5 = c.size();
        if (m == j) {
            sb2 = "这一周期还没有时间记录。\n\n可以从一件小事开始，给重要目标一个具体的时间承诺。完成第一段记录后，这里会生成投入结构、节奏与目标建议。";
            c0Var = c0Var3;
            linearLayout = d6;
        } else {
            StringBuilder sb4 = new StringBuilder("本期共投入 ");
            sb4.append(d0.j(m));
            sb4.append("，完成 ");
            sb4.append(size5);
            sb4.append(" 次记录。");
            if (j7 > j) {
                sb4.append("「");
                sb4.append(str2);
                sb4.append("」投入最多，占 ");
                sb4.append(Math.round((j7 * 100.0f) / m));
                sb4.append("%。");
            }
            c0Var = c0Var3;
            long between = ChronoUnit.DAYS.between(c0Var.f5a, c0Var.b);
            sb4.append("\n\n有 ");
            sb4.append(size);
            sb4.append(" 天留下记录，按周期计算平均每天投入 ");
            sb4.append(d0.j(m / Math.max(1L, between)));
            sb4.append("。");
            double max = Math.max(1L, between);
            int size6 = arrayList.size();
            z zVar3 = null;
            int i17 = 0;
            double d7 = Double.MAX_VALUE;
            while (i17 < size6) {
                ArrayList arrayList12 = arrayList;
                int i18 = i17 + 1;
                z zVar4 = (z) arrayList12.get(i17);
                long j8 = zVar4.d;
                if (j8 > j) {
                    long round2 = Math.round((j8 * max) / 7.0d) * 60000;
                    if (round2 > j) {
                        arrayList = arrayList12;
                        LinearLayout linearLayout5 = d6;
                        int i19 = size6;
                        double n5 = (a0Var.n(zVar4.f28a, c0Var.c, c0Var.d) * 1.0d) / round2;
                        if (n5 < d7) {
                            d7 = n5;
                            zVar3 = zVar4;
                        }
                        i17 = i18;
                        d6 = linearLayout5;
                        size6 = i19;
                    }
                }
                arrayList = arrayList12;
                i17 = i18;
            }
            linearLayout = d6;
            if (zVar3 != null) {
                sb4.append("\n\n下一步可以关注「");
                sb4.append(zVar3.b);
                sb4.append("」，当前目标完成度约 ");
                sb4.append(Math.round(d7 * 100.0d));
                sb4.append("%。尝试为它预留一个固定、可执行的小时段。");
            }
            sb2 = sb4.toString();
        }
        int i20 = d0.b;
        TextView p4 = d0.p(mainActivity, sb2, 14.0f, i20);
        p4.setLineSpacing(d0.i(mainActivity, 5.0f), 1.1f);
        LinearLayout linearLayout6 = linearLayout;
        d0.a(linearLayout6, p4, -1, -2, 0, 9, 0, 17);
        View view2 = new View(mainActivity);
        view2.setBackgroundColor(d0.f);
        linearLayout6.addView(view2, new LinearLayout.LayoutParams(-1, d0.i(mainActivity, 1.0f)));
        d0.a(linearLayout6, d0.b(mainActivity, "写下你的思考", 15.0f, i20), -1, -2, 0, 17, 0, 3);
        int i21 = d0.c;
        linearLayout6.addView(d0.p(mainActivity, "哪些投入值得继续？下一周期要调整什么？", 12.0f, i21));
        EditText l = d0.l(mainActivity, "记录收获、偏差与下一步行动……");
        String str3 = c0Var.f;
        synchronized (a0Var) {
            try {
                optString = a0Var.b.optJSONObject("reviews") == null ? "" : a0Var.b.optJSONObject("reviews").optString(str3, "");
            } finally {
            }
        }
        l.setText(optString);
        d0.a(linearLayout6, l, -1, -2, 0, 12, 0, 12);
        int i22 = d0.d;
        TextView c3 = d0.c(mainActivity, "保存复盘", i22, -1);
        c3.setOnClickListener(new o(a0Var, c0Var, l, mainActivity));
        linearLayout6.addView(c3, new LinearLayout.LayoutParams(-1, d0.i(mainActivity, 48.0f)));
        d0.a(linearLayout2, linearLayout6, -1, -2, 0, 12, 0, 0);
        LinearLayout d8 = d0.d(mainActivity);
        d8.addView(d0.b(mainActivity, "迁移到时象", 16.0f, i20));
        TextView p5 = d0.p(mainActivity, "导出时序里的目标、时间记录与复盘笔记，再到「时象」里导入。", 12.0f, i21);
        p5.setLineSpacing(d0.i(mainActivity, 3.0f), 1.1f);
        d0.a(d8, p5, -1, -2, 0, 6, 0, 12);
        TextView c4 = d0.c(mainActivity, "导出数据文件", d0.e, i22);
        c4.setOnClickListener(new k(mainActivity, 6));
        d0.a(d8, c4, -1, 44, 0, 0, 0, 0);
        d0.a(linearLayout2, d8, -1, -2, 0, 12, 0, 8);
        return scrollView2;
    }

    public static void b(final MainActivity mainActivity, final y yVar) {
        final a0 a0Var = mainActivity.f29a;
        LinearLayout g = d0.g(mainActivity);
        int i = d0.i(mainActivity, 20.0f);
        int i2 = 0;
        g.setPadding(i, d0.i(mainActivity, 4.0f), i, 0);
        final EditText k = d0.k(mainActivity, "事情名称");
        if (yVar != null) {
            k.setText(yVar.b);
        }
        g.addView(k, new LinearLayout.LayoutParams(-1, d0.i(mainActivity, 50.0f)));
        d0.a(g, d0.p(mainActivity, "所属目标", 12.0f, d0.c), -1, -2, 0, 14, 0, 6);
        final ArrayList f = a0Var.f();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (int i4 = 0; i4 < f.size(); i4++) {
            arrayList.add(((z) f.get(i4)).b);
            if (yVar != null && ((z) f.get(i4)).f28a.equals(yVar.c)) {
                i3 = i4;
            }
        }
        final Spinner spinner = new Spinner(mainActivity);
        ArrayAdapter arrayAdapter = new ArrayAdapter(mainActivity, R.layout.simple_spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setSelection(i3);
        int i5 = d0.f;
        GradientDrawable m = d0.m(-1, 12.0f, mainActivity);
        m.setStroke(d0.i(mainActivity, 1.0f), i5);
        spinner.setBackground(m);
        g.addView(spinner, new LinearLayout.LayoutParams(-1, d0.i(mainActivity, 50.0f)));
        final long[] jArr = {yVar == null ? System.currentTimeMillis() - 1800000 : yVar.d};
        TextView c = d0.c(mainActivity, d0.h(jArr[0]), Color.parseColor("#F4F6F3"), d0.b);
        c.setOnClickListener(new e(jArr, mainActivity, c));
        d0.a(g, d0.p(mainActivity, "开始时间", 12.0f, d0.c), -1, -2, 0, 14, 0, 6);
        g.addView(c, new LinearLayout.LayoutParams(-1, d0.i(mainActivity, 48.0f)));
        final EditText k2 = d0.k(mainActivity, "投入时长（分钟）");
        k2.setInputType(2);
        k2.setText(String.valueOf(yVar == null ? 30L : Math.max(1L, Math.round(yVar.e / 60000.0d))));
        d0.a(g, k2, -1, 50, 0, 12, 0, 0);
        final EditText l = d0.l(mainActivity, "备注：这段时间完成了什么？");
        if (yVar != null) {
            l.setText(yVar.f);
        }
        d0.a(g, l, -1, -2, 0, 12, 0, 12);
        ScrollView scrollView = new ScrollView(mainActivity);
        scrollView.addView(g);
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(mainActivity).setTitle(yVar == null ? "补录一段时间" : "编辑时间记录").setView(scrollView).setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("保存", (DialogInterface.OnClickListener) null);
        if (yVar != null) {
            positiveButton.setNeutralButton("删除", new f(mainActivity, yVar, i2));
        }
        final AlertDialog create = positiveButton.create();
        create.show();
        create.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: a.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditText editText = k2;
                EditText editText2 = k;
                String trim = editText2.getText().toString().trim();
                if (trim.isEmpty()) {
                    editText2.setError("请填写事情名称");
                    return;
                }
                ArrayList arrayList2 = f;
                boolean isEmpty = arrayList2.isEmpty();
                MainActivity mainActivity2 = mainActivity;
                if (isEmpty) {
                    d0.q(mainActivity2, "请先创建目标");
                    return;
                }
                try {
                    long parseLong = Long.parseLong(editText.getText().toString().trim());
                    if (parseLong <= 0 || parseLong > 144000) {
                        editText.setError("请输入有效的投入时长");
                        return;
                    }
                    y yVar2 = new y();
                    y yVar3 = yVar;
                    if (yVar3 != null) {
                        yVar2.f27a = yVar3.f27a;
                    }
                    yVar2.b = trim;
                    yVar2.c = ((z) arrayList2.get(spinner.getSelectedItemPosition())).f28a;
                    yVar2.d = jArr[0];
                    yVar2.e = parseLong * 60000;
                    yVar2.f = l.getText().toString().trim();
                    a0Var.k(yVar2);
                    create.dismiss();
                    mainActivity2.b();
                    d0.q(mainActivity2, "时间记录已保存");
                } catch (NumberFormatException unused) {
                    editText.setError("请输入有效分钟数");
                }
            }
        });
    }

    public static void c(final MainActivity mainActivity, final z zVar) {
        final a0 a0Var = mainActivity.f29a;
        LinearLayout g = d0.g(mainActivity);
        int i = d0.i(mainActivity, 20.0f);
        int i2 = 0;
        g.setPadding(i, d0.i(mainActivity, 4.0f), i, 0);
        EditText k = d0.k(mainActivity, "目标名称，例如：健康活力");
        if (zVar != null) {
            k.setText(zVar.b);
        }
        g.addView(k, new LinearLayout.LayoutParams(-1, d0.i(mainActivity, 50.0f)));
        final EditText k2 = d0.k(mainActivity, "每周目标小时数，例如：7");
        k2.setInputType(8194);
        if (zVar != null) {
            k2.setText(String.valueOf(zVar.d / 60.0d));
        }
        d0.a(g, k2, -1, 50, 0, 12, 0, 0);
        d0.a(g, d0.p(mainActivity, "目标颜色", 12.0f, d0.c), -1, -2, 0, 16, 0, 8);
        final int[] iArr = {Color.parseColor("#176B5B"), Color.parseColor("#6C5CE7"), Color.parseColor("#2D9CDB"), Color.parseColor("#20B486"), Color.parseColor("#F2994A"), Color.parseColor("#E56B6F")};
        final int[] iArr2 = {zVar == null ? iArr[0] : zVar.c};
        LinearLayout n = d0.n(mainActivity);
        final ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < 6) {
            int i4 = i2;
            final int i5 = iArr[i3];
            View view = new View(mainActivity);
            EditText editText = k;
            view.setOnClickListener(new View.OnClickListener() { // from class: a.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int[] iArr3 = iArr2;
                    iArr3[0] = i5;
                    int i6 = 0;
                    while (true) {
                        ArrayList arrayList2 = arrayList;
                        if (i6 >= arrayList2.size()) {
                            return;
                        }
                        View view3 = (View) arrayList2.get(i6);
                        int i7 = iArr[i6];
                        boolean z = i7 == iArr3[0];
                        MainActivity mainActivity2 = mainActivity;
                        GradientDrawable m = d0.m(i7, 30.0f, mainActivity2);
                        if (z) {
                            m.setStroke(d0.i(mainActivity2, 3.0f), d0.b);
                        }
                        view3.setBackground(m);
                        i6++;
                    }
                }
            });
            int i6 = i5 == iArr2[i4] ? 1 : i4;
            GradientDrawable m = d0.m(i5, 30.0f, mainActivity);
            if (i6 != 0) {
                m.setStroke(d0.i(mainActivity, 3.0f), d0.b);
            }
            view.setBackground(m);
            arrayList.add(view);
            d0.a(n, view, 38, 38, 0, 0, 12, 0);
            i3++;
            i2 = i4;
            k = editText;
        }
        final EditText editText2 = k;
        int i7 = i2;
        g.addView(n);
        final EditText l = d0.l(mainActivity, "预设事情，用逗号分隔\n例如：阅读学习，课程精进，复盘思考");
        if (zVar != null) {
            ArrayList arrayList2 = zVar.e;
            StringBuilder sb = new StringBuilder();
            int size = arrayList2.size();
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                String str = (String) obj;
                if (sb.length() > 0) {
                    sb.append("，");
                }
                sb.append(str);
            }
            l.setText(sb.toString());
        }
        d0.a(g, l, -1, -2, 0, 16, 0, 12);
        ScrollView scrollView = new ScrollView(mainActivity);
        scrollView.addView(g);
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(mainActivity).setTitle(zVar == null ? "新建目标" : "编辑目标").setView(scrollView).setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("保存", (DialogInterface.OnClickListener) null);
        if (zVar != null) {
            positiveButton.setNeutralButton("删除", new DialogInterface.OnClickListener() { // from class: a.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    z zVar2 = zVar;
                    boolean g2 = a0.this.g(zVar2.f28a);
                    MainActivity mainActivity2 = mainActivity;
                    if (g2) {
                        d0.q(mainActivity2, "该目标已有时间记录，暂不能删除");
                        return;
                    }
                    new AlertDialog.Builder(mainActivity2).setTitle("删除目标？").setMessage("将删除“" + zVar2.b + "”及其预设事情。").setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("删除", new f(mainActivity2, zVar2, 2)).show();
                }
            });
        }
        final AlertDialog create = positiveButton.create();
        create.show();
        create.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: a.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EditText editText3 = editText2;
                EditText editText4 = k2;
                z zVar2 = zVar;
                int[] iArr3 = iArr2;
                EditText editText5 = l;
                a0 a0Var2 = a0Var;
                AlertDialog alertDialog = create;
                MainActivity mainActivity2 = mainActivity;
                String trim = editText3.getText().toString().trim();
                if (trim.isEmpty()) {
                    editText3.setError("请填写目标名称");
                    return;
                }
                try {
                    double parseDouble = Double.parseDouble(editText4.getText().toString().trim());
                    if (parseDouble < 0.0d || parseDouble > 168.0d) {
                        editText4.setError("每周目标应在 0 到 168 小时之间");
                        return;
                    }
                    z zVar3 = new z();
                    zVar3.f28a = zVar2 == null ? "goal-" + System.currentTimeMillis() : zVar2.f28a;
                    zVar3.b = trim;
                    zVar3.c = iArr3[0];
                    zVar3.d = Math.round(parseDouble * 60.0d);
                    for (String str2 : editText5.getText().toString().split("[，,、;；\\n]+")) {
                        String trim2 = str2.trim();
                        if (!trim2.isEmpty() && !zVar3.e.contains(trim2)) {
                            zVar3.e.add(trim2);
                        }
                    }
                    synchronized (a0Var2) {
                        a0Var2.l(zVar3);
                        a0Var2.i();
                    }
                    alertDialog.dismiss();
                    mainActivity2.b();
                    d0.q(mainActivity2, "目标已保存");
                } catch (NumberFormatException unused) {
                    editText4.setError("请输入每周目标小时数");
                }
            }
        });
    }

    public static LinearLayout d(MainActivity mainActivity, String str, String str2) {
        LinearLayout d = d0.d(mainActivity);
        d.setGravity(17);
        TextView b = d0.b(mainActivity, str, 20.0f, d0.b);
        b.setGravity(17);
        d.addView(b);
        TextView p = d0.p(mainActivity, str2, 11.0f, d0.c);
        p.setGravity(17);
        d.addView(p);
        return d;
    }

    public static long e(LocalDate localDate) {
        return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static c0 f(int i, LocalDate localDate) {
        LocalDate withDayOfYear;
        LocalDate plusYears;
        LocalDate localDate2;
        c0 c0Var = new c0();
        if (i == 0) {
            localDate2 = localDate.plusDays(1L);
            c0Var.e = localDate.format(DateTimeFormatter.ofPattern("M月d日 EEE", Locale.CHINA));
            c0Var.f = "D" + localDate;
        } else if (i == 1) {
            localDate = localDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            localDate2 = localDate.plusWeeks(1L);
            StringBuilder sb = new StringBuilder();
            Locale locale = Locale.CHINA;
            sb.append(localDate.format(DateTimeFormatter.ofPattern("M月d日", locale)));
            sb.append(" – ");
            sb.append(localDate2.minusDays(1L).format(DateTimeFormatter.ofPattern("M月d日", locale)));
            c0Var.e = sb.toString();
            c0Var.f = "W" + localDate;
        } else {
            if (i == 2) {
                withDayOfYear = localDate.withDayOfMonth(1);
                plusYears = withDayOfYear.plusMonths(1L);
                c0Var.e = localDate.format(DateTimeFormatter.ofPattern("yyyy年M月", Locale.CHINA));
                c0Var.f = "M" + withDayOfYear.withDayOfMonth(1);
            } else {
                withDayOfYear = localDate.withDayOfYear(1);
                plusYears = withDayOfYear.plusYears(1L);
                c0Var.e = localDate.format(DateTimeFormatter.ofPattern("yyyy年", Locale.CHINA));
                c0Var.f = "Y" + withDayOfYear.getYear();
            }
            localDate = withDayOfYear;
            localDate2 = plusYears;
        }
        c0Var.f5a = localDate;
        c0Var.b = localDate2;
        c0Var.c = e(localDate);
        c0Var.d = e(localDate2);
        return c0Var;
    }

    public static LocalDate g(int i, LocalDate localDate, int i2) {
        return i == 0 ? localDate.plusDays(i2) : i == 1 ? localDate.plusWeeks(i2) : i == 2 ? localDate.plusMonths(i2) : localDate.plusYears(i2);
    }
}
