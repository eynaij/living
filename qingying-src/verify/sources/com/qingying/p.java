package com.qingying;

import android.view.View;
import com.qingying.MainActivity;
import com.qingying.MemberStore;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((MainActivity.FolderAdapter) this.b).lambda$getView$0((Folder) this.c, view);
                return;
            case 1:
                ((MemberActivity) this.b).lambda$buildPlans$3((MemberStore.Plan) this.c, view);
                return;
            case 2:
                ((VideoListActivity) this.b).lambda$renderChildren$7((Folder) this.c, view);
                return;
            default:
                LoginActivity.c((LoginActivity) this.b, (String) this.c, view);
                return;
        }
    }
}
