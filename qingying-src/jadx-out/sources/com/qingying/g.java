package com.qingying;

import android.content.DialogInterface;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ g(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                this.b.lambda$showNewFolderDialog$14(dialogInterface, i);
                return;
            case 1:
                this.b.lambda$showAccountPanel$6(dialogInterface, i);
                return;
            default:
                this.b.lambda$confirmLogout$7(dialogInterface, i);
                return;
        }
    }
}
