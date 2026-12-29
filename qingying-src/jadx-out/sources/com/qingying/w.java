package com.qingying;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerActivity b;

    public /* synthetic */ w(PlayerActivity playerActivity, int i) {
        this.a = i;
        this.b = playerActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.lambda$initPlayer$29();
                return;
            case 1:
                this.b.lambda$new$0();
                return;
            case 2:
                this.b.lambda$new$1();
                return;
            case 3:
                this.b.lambda$new$2();
                return;
            case 4:
                this.b.lambda$new$3();
                return;
            case 5:
                this.b.lambda$new$4();
                return;
            case 6:
                this.b.lambda$new$5();
                return;
            default:
                this.b.lambda$onCreate$22();
                return;
        }
    }
}
