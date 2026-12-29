package com.qingying;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class MemberGate {
    private MemberGate() {
    }

    public static /* synthetic */ void lambda$show$0(Activity activity, DialogInterface dialogInterface, int i) {
        activity.startActivity(new Intent(activity, (Class<?>) MemberActivity.class));
    }

    public static void show(Activity activity, String str) {
        new AlertDialog.Builder(activity).setTitle("会员功能").setMessage(str + "需要开通会员。\n\n会员包含：倍速播放、屏幕截图、文件夹嵌套、视频跨文件夹移动、自建文件夹数量不限。").setPositiveButton("了解会员", new s(activity, 0)).setNegativeButton("以后再说", (DialogInterface.OnClickListener) null).show();
    }
}
