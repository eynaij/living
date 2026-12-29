package a;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import com.shixu.MainActivity;
import java.util.ArrayList;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final class a extends View {

    /* renamed from: a, reason: collision with root package name */
    public int f0a;
    public final Paint b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public long f;

    public a(MainActivity mainActivity) {
        super(mainActivity);
        this.f0a = 0;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        paint.setTypeface(Typeface.create("sans-serif", 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0300 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r29) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.a.onDraw(android.graphics.Canvas):void");
    }
}
