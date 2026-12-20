package com.lianqu.app;

import java.util.ArrayList;

public final class ResolvedVideo {
    final String sourceUrl;
    final String videoUrl;
    final ArrayList<String> videoUrls;
    final String coverUrl;
    final String title;
    final String author;
    final String platform;
    final String referer;
    final int width;
    final int height;
    final long durationMs;

    ResolvedVideo(String sourceUrl, ArrayList<String> videoUrls, String coverUrl, String title,
                  String author, String platform, String referer, int width, int height,
                  long durationMs) {
        this.sourceUrl = sourceUrl;
        this.videoUrls = videoUrls;
        this.videoUrl = videoUrls.isEmpty() ? "" : videoUrls.get(0);
        this.coverUrl = coverUrl;
        this.title = title;
        this.author = author;
        this.platform = platform;
        this.referer = referer;
        this.width = width;
        this.height = height;
        this.durationMs = durationMs;
    }
}
