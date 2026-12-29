package a;

import android.view.View;
import com.shixu.MainActivity;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ int c;

    public /* synthetic */ n(MainActivity mainActivity, int i, int i2) {
        this.f16a = i2;
        this.b = mainActivity;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f16a;
        int i2 = this.c;
        MainActivity mainActivity = this.b;
        switch (i) {
            case 0:
                int i3 = MainActivity.k;
                mainActivity.c(i2);
                break;
            case 1:
                mainActivity.b = i2;
                mainActivity.b();
                break;
            case 2:
                mainActivity.c = j.g(i2, mainActivity.c, -1);
                mainActivity.b();
                break;
            default:
                mainActivity.c = j.g(i2, mainActivity.c, 1);
                mainActivity.b();
                break;
        }
    }
}
