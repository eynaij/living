package a;

import android.view.ScaleGestureDetector;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final class s extends ScaleGestureDetector.SimpleOnScaleGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f21a;

    public s(u uVar) {
        this.f21a = uVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        u uVar = this.f21a;
        float f = uVar.h;
        uVar.h = Math.max(0.45f, Math.min(2.2f, scaleGestureDetector.getScaleFactor() * f));
        float f2 = uVar.h / f;
        uVar.i = scaleGestureDetector.getFocusX() - ((scaleGestureDetector.getFocusX() - uVar.i) * f2);
        uVar.j = scaleGestureDetector.getFocusY() - ((scaleGestureDetector.getFocusY() - uVar.j) * f2);
        uVar.a();
        uVar.invalidate();
        return true;
    }
}
