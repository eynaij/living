package com.qingying;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class l0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ VideoListActivity b;

    public /* synthetic */ l0(VideoListActivity videoListActivity, int i) {
        this.a = i;
        this.b = videoListActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.lambda$showAddVideosDialog$15();
                return;
            default:
                this.b.lambda$loadVideos$5();
                return;
        }
    }
}
