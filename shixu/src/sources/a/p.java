package a;

import com.shixu.MainActivity;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f18a;

    public p(MainActivity mainActivity) {
        this.f18a = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w a2;
        MainActivity mainActivity = this.f18a;
        if (mainActivity.h != null && (a2 = mainActivity.f29a.a()) != null) {
            mainActivity.h.setText(d0.f(a2.a(System.currentTimeMillis())));
        }
        mainActivity.i.postDelayed(this, 500L);
    }
}
