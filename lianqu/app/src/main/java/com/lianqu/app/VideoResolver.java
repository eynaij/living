package com.lianqu.app;

import android.content.Context;

final class VideoResolver {
    private final Context context;
    private final XhsResolver xhs = new XhsResolver();

    VideoResolver(Context context) {
        Context application = context.getApplicationContext();
        this.context = application == null ? context : application;
    }

    static String extractLink(String text) {
        String xhsLink = XhsResolver.extractLink(text);
        return xhsLink != null ? xhsLink : BiliResolver.extractLink(text);
    }

    ResolvedVideo resolve(String text) throws XhsResolver.ResolveException {
        if (XhsResolver.extractLink(text) != null) {
            return xhs.resolve(text);
        }
        if (BiliResolver.extractLink(text) != null) {
            return new BiliResolver(context).resolve(text);
        }
        throw new XhsResolver.ResolveException("没有找到小红书或 B站链接，请重新复制完整分享文字");
    }
}
