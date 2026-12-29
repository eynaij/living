package com.qingying;

import android.app.Activity;
import android.content.DialogInterface;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class s implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ s(Activity activity, int i) {
        this.a = i;
        this.b = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                MemberGate.a(this.b, dialogInterface, i);
                return;
            default:
                ((VideoListActivity) this.b).lambda$showNewFolderThenMove$20(dialogInterface, i);
                return;
        }
    }
}
