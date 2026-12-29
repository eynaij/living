package com.qingying;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.util.List;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class j0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j0(PlayerActivity playerActivity, List list, String str) {
        this.a = 1;
        this.c = playerActivity;
        this.d = list;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ThumbLoader.a((String) this.b, (ImageView) this.c, (Bitmap) this.d);
                return;
            case 1:
                PlayerActivity.m((PlayerActivity) this.c, (List) this.d, (String) this.b);
                return;
            default:
                VideoListActivity.a((VideoListActivity) this.b, (List) this.c, (List) this.d);
                return;
        }
    }

    public /* synthetic */ j0(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
