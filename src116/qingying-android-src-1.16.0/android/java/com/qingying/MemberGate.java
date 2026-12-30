package com.qingying;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;

/** 会员功能被拦截时统一提示，并给出进入会员中心的入口。 */
final class MemberGate {

    private MemberGate() { }

    static void show(final Activity activity, String feature) {
        new AlertDialog.Builder(activity)
                .setTitle("会员功能")
                .setMessage(feature + "需要开通会员。\n\n会员包含：倍速播放、屏幕截图、文件夹嵌套、视频跨文件夹移动、自建文件夹数量不限。")
                .setPositiveButton("了解会员", (dialog, which) ->
                        activity.startActivity(new Intent(activity, MemberActivity.class)))
                .setNegativeButton("以后再说", null)
                .show();
    }
}
