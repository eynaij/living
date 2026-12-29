package com.qingying;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ View c;

    public /* synthetic */ j(MainActivity mainActivity, View view, int i) {
        this.a = i;
        this.b = mainActivity;
        this.c = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                this.b.lambda$resetHoverScale$9(this.c, valueAnimator);
                return;
            default:
                this.b.lambda$highlightHoverRow$8(this.c, valueAnimator);
                return;
        }
    }
}
