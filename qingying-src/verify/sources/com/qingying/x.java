package com.qingying;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class x implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerActivity b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ x(PlayerActivity playerActivity, boolean z, int i) {
        this.a = i;
        this.b = playerActivity;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.lambda$captureFrame$25(this.c);
                return;
            default:
                this.b.lambda$handleTap$32(this.c);
                return;
        }
    }
}
