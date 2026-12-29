package com.qingying;

import android.app.AlertDialog;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.qingying.VideoListActivity;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ k(Object obj, Object obj2, KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((MainActivity) this.b).lambda$showRenameDialog$19((Folder) this.c, (AlertDialog) this.d, view);
                return;
            case 1:
                ((VideoListActivity.VideoAdapter) this.b).lambda$getView$0((Video) this.c, (TextView) this.d, view);
                return;
            case 2:
                ((MainActivity) this.b).lambda$showNewFolderDialog$15((EditText) this.c, (AlertDialog) this.d, view);
                return;
            default:
                MemberActivity.a((MemberActivity) this.b, (EditText) this.c, (AlertDialog) this.d, view);
                return;
        }
    }
}
