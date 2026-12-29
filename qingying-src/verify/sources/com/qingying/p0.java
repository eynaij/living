package com.qingying;

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p0(Activity activity, Object obj, int i) {
        this.a = i;
        this.b = activity;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((VideoListActivity) this.b).lambda$showMoveDialog$19((Video) this.c);
                return;
            case 1:
                ((PlayerActivity) this.b).lambda$loadPlaylist$24((String) this.c);
                return;
            default:
                ((VideoListActivity) this.b).lambda$showAddVideosDialog$14((ArrayList) this.c);
                return;
        }
    }
}
