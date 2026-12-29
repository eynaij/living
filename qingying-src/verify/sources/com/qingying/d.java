package com.qingying;

import android.app.Activity;
import android.content.DialogInterface;
import com.qingying.MemberStore;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;

    public /* synthetic */ d(Activity activity, Serializable serializable, Object obj, int i) {
        this.a = i;
        this.b = activity;
        this.d = serializable;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                ((MainActivity) this.b).lambda$confirmDeleteCustomFolder$17((String) this.d, (Folder) this.c, dialogInterface, i);
                return;
            case 1:
                ((MainActivity) this.b).lambda$showFolderMenu$16((ArrayList) this.d, (Folder) this.c, dialogInterface, i);
                return;
            case 2:
                ((MemberActivity) this.b).lambda$showPayInfo$4((MemberStore.Plan) this.c, (String) this.d, dialogInterface, i);
                return;
            case 3:
                ((VideoListActivity) this.b).lambda$showChildFolderMenu$9((ArrayList) this.d, (Folder) this.c, dialogInterface, i);
                return;
            case 4:
                ((VideoListActivity) this.b).lambda$showVideoActions$16((ArrayList) this.d, (Video) this.c, dialogInterface, i);
                return;
            default:
                ((VideoListActivity) this.b).lambda$showAddVideosDialog$13((boolean[]) this.d, (List) this.c, dialogInterface, i);
                return;
        }
    }

    public /* synthetic */ d(MemberActivity memberActivity, MemberStore.Plan plan, String str) {
        this.a = 2;
        this.b = memberActivity;
        this.c = plan;
        this.d = str;
    }
}
