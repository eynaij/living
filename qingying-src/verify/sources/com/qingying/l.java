package com.qingying;

import android.app.Activity;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ l(Activity activity, int i) {
        this.a = i;
        this.b = activity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        switch (this.a) {
            case 0:
                ((MainActivity) this.b).lambda$onCreate$0(adapterView, view, i, j);
                return;
            default:
                ((PlayerActivity) this.b).lambda$onCreate$21(adapterView, view, i, j);
                return;
        }
    }
}
