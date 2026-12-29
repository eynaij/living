package a;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.shixu.MainActivity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final class u extends View {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f23a;
    public final Paint b;
    public final Paint c;
    public final ArrayList d;
    public final ScaleGestureDetector e;
    public int f;
    public String g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public float p;
    public float q;
    public boolean r;

    public u(MainActivity mainActivity, a0 a0Var) {
        super(mainActivity);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new ArrayList();
        this.h = 1.0f;
        this.f23a = a0Var;
        setBackground(d0.m(-1, 20.0f, mainActivity));
        setClipToOutline(true);
        setContentDescription("目标与事情的思维导图");
        this.e = new ScaleGestureDetector(mainActivity, new s(this));
        d();
    }

    public final void a() {
        float b = b(8.0f);
        float f = this.p * this.h;
        this.i = Math.max(f <= ((float) getWidth()) ? b : (getWidth() - f) - b, Math.min(f <= ((float) getWidth()) ? (getWidth() - f) - b : b, this.i));
        float f2 = this.q * this.h;
        float height = f2 <= ((float) getHeight()) ? b : (getHeight() - f2) - b;
        if (f2 <= getHeight()) {
            b = (getHeight() - f2) - b;
        }
        this.j = Math.max(height, Math.min(b, this.j));
    }

    public final float b(float f) {
        return d0.i(getContext(), f);
    }

    public final String c(String str, float f, float f2) {
        float b = b(f);
        Paint paint = this.c;
        paint.setTextSize(b);
        if (paint.measureText(str) <= f2) {
            return str;
        }
        int length = str.length();
        while (length > 1) {
            if (paint.measureText(str.substring(0, length) + "…") <= f2) {
                break;
            }
            length--;
        }
        return str.substring(0, length) + "…";
    }

    public final void d() {
        int i;
        long[] jArr;
        long[] jArr2;
        ArrayList arrayList;
        int i2;
        float f;
        float f2;
        float f3;
        t tVar;
        ArrayList arrayList2;
        int i3;
        float b;
        u uVar;
        float f4;
        float b2;
        u uVar2 = this;
        uVar2.d.clear();
        int i4 = uVar2.f;
        char c = 0;
        int i5 = 1;
        if (i4 == 0) {
            jArr = new long[]{0, Long.MAX_VALUE};
        } else {
            if (i4 == 1) {
                i = 0;
            } else if (i4 == 2) {
                i = 1;
            } else {
                i = 3;
                if (i4 == 3) {
                    i = 2;
                }
            }
            c0 f5 = j.f(i, LocalDate.now());
            jArr = new long[]{f5.c, f5.d};
        }
        long m = uVar2.f23a.m(jArr[0], jArr[1]);
        ArrayList f6 = uVar2.f23a.f();
        float b3 = uVar2.b(126.0f);
        float b4 = uVar2.b(64.0f);
        float b5 = uVar2.b(136.0f);
        float b6 = uVar2.b(58.0f);
        float b7 = uVar2.b(146.0f);
        float b8 = uVar2.b(48.0f);
        float b9 = uVar2.b(22.0f);
        float b10 = uVar2.b(228.0f);
        float b11 = uVar2.b(458.0f);
        float b12 = uVar2.b(30.0f);
        float f7 = b11;
        float f8 = b10;
        t tVar2 = new t(0, "root", "我的时间", m, d0.d, null);
        uVar2.d.add(tVar2);
        int size = f6.size();
        int i6 = 0;
        float f9 = b12;
        while (i6 < size) {
            Object obj = f6.get(i6);
            i6++;
            z zVar = (z) obj;
            boolean equals = zVar.f28a.equals(uVar2.g);
            if (equals) {
                a0 a0Var = uVar2.f23a;
                String str = zVar.f28a;
                i2 = i5;
                f = b3;
                long j = jArr[c];
                arrayList = f6;
                long j2 = jArr[i2];
                synchronized (a0Var) {
                    jArr2 = jArr;
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        f2 = b4;
                        z e = a0Var.e(str);
                        if (e != null) {
                            ArrayList arrayList3 = e.e;
                            f3 = b5;
                            int size2 = arrayList3.size();
                            tVar = tVar2;
                            int i7 = 0;
                            while (i7 < size2) {
                                Object obj2 = arrayList3.get(i7);
                                i7++;
                                linkedHashMap.put((String) obj2, 0L);
                                size2 = size2;
                                arrayList3 = arrayList3;
                            }
                        } else {
                            f3 = b5;
                            tVar = tVar2;
                        }
                        ArrayList b13 = a0Var.b();
                        int size3 = b13.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            Object obj3 = b13.get(i8);
                            i8++;
                            ArrayList arrayList4 = b13;
                            y yVar = (y) obj3;
                            int i9 = size3;
                            if (str.equals(yVar.c)) {
                                long h = a0.h(yVar, j, j2);
                                Long l = (Long) linkedHashMap.get(yVar.b);
                                linkedHashMap.put(yVar.b, Long.valueOf((l == null ? 0L : l.longValue()) + h));
                            }
                            size3 = i9;
                            b13 = arrayList4;
                        }
                        arrayList2 = new ArrayList();
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            String str2 = (String) entry.getKey();
                            long longValue = ((Long) entry.getValue()).longValue();
                            x xVar = new x();
                            xVar.f26a = str2;
                            xVar.b = longValue;
                            arrayList2.add(xVar);
                        }
                        Collections.sort(arrayList2, new v(0));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                jArr2 = jArr;
                arrayList = f6;
                i2 = i5;
                f = b3;
                f2 = b4;
                f3 = b5;
                tVar = tVar2;
                arrayList2 = new ArrayList();
            }
            if (equals) {
                i3 = i2;
                b = uVar2.b(65.0f) * Math.max(i3, arrayList2.size());
            } else {
                i3 = i2;
                b = uVar2.b(58.0f);
            }
            t tVar3 = new t(1, zVar.f28a, zVar.b, uVar2.f23a.n(zVar.f28a, jArr2[0], jArr2[i3]), zVar.c, tVar);
            tVar2 = tVar;
            float f10 = equals ? ((b - b6) / 2.0f) + f9 : f9;
            float f11 = f8;
            tVar3.f = new RectF(f11, f10, f11 + f3, f10 + b6);
            uVar2.d.add(tVar3);
            if (equals) {
                if (arrayList2.isEmpty()) {
                    t tVar4 = new t(2, zVar.f28a + "-empty", "暂无预设事情", 0L, zVar.c, tVar3);
                    f4 = f7;
                    tVar4.f = new RectF(f4, f9, f4 + b7, f9 + b8);
                    uVar2.d.add(tVar4);
                } else {
                    f4 = f7;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        x xVar2 = (x) arrayList2.get(i10);
                        t tVar5 = new t(2, zVar.f28a + "-" + xVar2.f26a, xVar2.f26a, xVar2.b, zVar.c, tVar3);
                        float b14 = (b(65.0f) * ((float) i10)) + f9;
                        tVar5.f = new RectF(f4, b14, f4 + b7, b14 + b8);
                        this.d.add(tVar5);
                        i10++;
                        uVar2 = this;
                    }
                }
                uVar = uVar2;
                b2 = uVar.b(27.0f) + b;
            } else {
                uVar = uVar2;
                f4 = f7;
                b2 = uVar.b(83.0f);
            }
            f9 = b2 + f9;
            f7 = f4;
            uVar2 = uVar;
            f8 = f11;
            b3 = f;
            c = 0;
            f6 = arrayList;
            jArr = jArr2;
            b4 = f2;
            b5 = f3;
            i5 = 1;
        }
        float f12 = b3;
        float f13 = b4;
        u uVar3 = uVar2;
        uVar3.q = Math.max(uVar3.b(390.0f), uVar3.b(10.0f) + f9);
        uVar3.p = uVar3.b(uVar3.g != null ? 630.0f : 390.0f);
        float f14 = uVar3.q / 2.0f;
        float f15 = f13 / 2.0f;
        tVar2.f = new RectF(b9, f14 - f15, b9 + f12, f14 + f15);
        uVar3.invalidate();
    }

    public final void e() {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        this.h = Math.max(0.45f, Math.min(1.0f, (getWidth() - b(8.0f)) / this.p));
        this.i = b(4.0f);
        float f = this.q * this.h;
        this.j = f < ((float) getHeight()) ? (getHeight() - f) / 2.0f : b(8.0f);
        invalidate();
    }

    public final void f(Canvas canvas, String str, float f, float f2, float f3, int i, boolean z) {
        float b = b(f3);
        Paint paint = this.c;
        paint.setTextSize(b);
        paint.setColor(i);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.create("sans-serif", z ? 1 : 0));
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        canvas.drawText(str, f, f2 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        boolean z;
        u uVar = this;
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        canvas2.save();
        canvas2.translate(uVar.i, uVar.j);
        float f = uVar.h;
        canvas2.scale(f, f);
        ArrayList arrayList = uVar.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            paint = uVar.b;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            t tVar = (t) obj;
            if (tVar.g != null) {
                paint.setColor(d0.r(tVar.e, 0.38f));
                paint.setStrokeWidth(uVar.b(tVar.f22a == 1 ? 2.4f : 1.6f));
                paint.setStyle(Paint.Style.STROKE);
                RectF rectF = tVar.g.f;
                float f2 = rectF.right;
                float centerY = rectF.centerY();
                RectF rectF2 = tVar.f;
                float f3 = rectF2.left;
                float centerY2 = rectF2.centerY();
                float f4 = (f2 + f3) / 2.0f;
                Path path = new Path();
                path.moveTo(f2, centerY);
                path.cubicTo(f4, centerY, f4, centerY2, f3, centerY2);
                canvas2.drawPath(path, paint);
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            int i3 = i + 1;
            t tVar2 = (t) arrayList.get(i);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            int i4 = tVar2.f22a;
            String str = tVar2.c;
            int i5 = tVar2.e;
            long j = tVar2.d;
            if (i4 == 0) {
                paint.setColor(d0.d);
                canvas2.drawRoundRect(tVar2.f, uVar.b(18.0f), uVar.b(18.0f), paint);
                uVar.f(canvas2, tVar2.c, tVar2.f.centerX(), tVar2.f.centerY() - uVar.b(8.0f), 17.0f, -1, true);
                uVar.f(canvas, d0.o(j), tVar2.f.centerX(), uVar.b(16.0f) + tVar2.f.centerY(), 11.0f, Color.parseColor("#DDF3E9"), false);
                z = true;
            } else if (i4 == 1) {
                paint.setColor(-1);
                canvas2.drawRoundRect(tVar2.f, uVar.b(16.0f), uVar.b(16.0f), paint);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(uVar.b(1.8f));
                paint.setColor(d0.r(i5, 0.65f));
                canvas2.drawRoundRect(tVar2.f, uVar.b(16.0f), uVar.b(16.0f), paint);
                paint.setStyle(style);
                paint.setColor(i5);
                canvas2.drawCircle(uVar.b(13.0f) + tVar2.f.left, tVar2.f.centerY(), uVar.b(4.0f), paint);
                z = true;
                uVar.f(canvas2, uVar.c(str, 15.0f, tVar2.f.width() - uVar.b(32.0f)), uVar.b(4.0f) + tVar2.f.centerX(), tVar2.f.centerY() - uVar.b(7.0f), 15.0f, d0.b, true);
                StringBuilder sb = new StringBuilder();
                sb.append(d0.o(j));
                sb.append(tVar2.b.equals(uVar.g) ? "  ·  收起" : "  ·  展开");
                uVar.f(canvas, sb.toString(), uVar.b(4.0f) + tVar2.f.centerX(), uVar.b(15.0f) + tVar2.f.centerY(), 10.0f, tVar2.e, false);
            } else {
                z = true;
                paint.setColor(d0.r(i5, 0.09f));
                canvas2.drawRoundRect(tVar2.f, uVar.b(13.0f), uVar.b(13.0f), paint);
                uVar.f(canvas2, uVar.c(str, 13.0f, tVar2.f.width() - uVar.b(20.0f)), tVar2.f.centerX(), tVar2.f.centerY() - uVar.b(5.0f), 13.0f, d0.b, false);
                uVar.f(canvas, j == 0 ? "尚未记录" : d0.o(j), tVar2.f.centerX(), uVar.b(14.0f) + tVar2.f.centerY(), 10.0f, d0.c, false);
            }
            uVar = this;
            canvas2 = canvas;
            i = i3;
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.r || i <= 0 || i2 <= 0) {
            return;
        }
        this.r = true;
        e();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ScaleGestureDetector scaleGestureDetector = this.e;
        scaleGestureDetector.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            this.m = x;
            this.k = x;
            float y = motionEvent.getY();
            this.n = y;
            this.l = y;
            this.o = false;
            getParent().requestDisallowInterceptTouchEvent(true);
            return true;
        }
        if (motionEvent.getActionMasked() == 5) {
            this.o = true;
            return true;
        }
        if (motionEvent.getActionMasked() == 2 && !scaleGestureDetector.isInProgress()) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.k) > b(7.0f) || Math.abs(y2 - this.l) > b(7.0f)) {
                this.o = true;
            }
            if (this.o && motionEvent.getPointerCount() == 1) {
                this.i = (x2 - this.m) + this.i;
                this.j = (y2 - this.n) + this.j;
                a();
                invalidate();
            }
            this.m = x2;
            this.n = y2;
            return true;
        }
        if (motionEvent.getActionMasked() != 1) {
            if (motionEvent.getActionMasked() == 3) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            return true;
        }
        if (!this.o && !scaleGestureDetector.isInProgress()) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            float f = x3 - this.i;
            float f2 = this.h;
            float f3 = f / f2;
            float f4 = (y3 - this.j) / f2;
            ArrayList arrayList = this.d;
            int size = arrayList.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                t tVar = (t) arrayList.get(size);
                RectF rectF = tVar.f;
                long j = tVar.d;
                String str = tVar.b;
                if (rectF.contains(f3, f4)) {
                    int i = tVar.f22a;
                    if (i == 1) {
                        if (str.equals(this.g)) {
                            this.g = null;
                            d();
                            e();
                        } else {
                            this.g = str;
                            d();
                            this.h = Math.max(0.78f, Math.min(0.9f, getWidth() / b(410.0f)));
                            float f5 = -b(184.0f);
                            float f6 = this.h;
                            this.i = f5 * f6;
                            float f7 = this.q * f6;
                            this.j = f7 < ((float) getHeight()) ? (getHeight() - f7) / 2.0f : b(8.0f);
                            a();
                            invalidate();
                        }
                    } else if (i == 2 && j > 0) {
                        d0.q(getContext(), tVar.c + " · " + d0.j(j));
                    } else if (i == 0) {
                        this.g = null;
                        d();
                        e();
                    }
                } else {
                    size--;
                }
            }
            super.performClick();
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }
}
