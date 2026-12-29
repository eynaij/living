package com.qingying;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ EditText b;
    public final /* synthetic */ AlertDialog c;
    public final /* synthetic */ Activity d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i(Activity activity, EditText editText, Folder folder, AlertDialog alertDialog, int i) {
        this.a = i;
        this.d = activity;
        this.b = editText;
        this.e = folder;
        this.c = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((MainActivity) this.d).lambda$showRenameDialog$18(this.b, (Folder) this.e, this.c, view);
                return;
            case 1:
                ((VideoListActivity) this.d).lambda$showNewFolderThenMove$21(this.b, this.c, (Video) this.e, view);
                return;
            default:
                ((VideoListActivity) this.d).lambda$showChildRenameDialog$10(this.b, (Folder) this.e, this.c, view);
                return;
        }
    }

    public /* synthetic */ i(VideoListActivity videoListActivity, EditText editText, AlertDialog alertDialog, Video video) {
        this.a = 1;
        this.d = videoListActivity;
        this.b = editText;
        this.c = alertDialog;
        this.e = video;
    }
}
