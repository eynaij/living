package com.lianqu.app;

import org.json.JSONException;
import org.json.JSONObject;

final class DownloadRecord {
    final String title;
    final String author;
    final String fileName;
    final String uri;
    final long size;
    final long downloadedAt;

    DownloadRecord(String title, String author, String fileName, String uri, long size, long downloadedAt) {
        this.title = title;
        this.author = author;
        this.fileName = fileName;
        this.uri = uri;
        this.size = size;
        this.downloadedAt = downloadedAt;
    }

    JSONObject toJson() throws JSONException {
        JSONObject object = new JSONObject();
        object.put("title", title);
        object.put("author", author);
        object.put("fileName", fileName);
        object.put("uri", uri);
        object.put("size", size);
        object.put("downloadedAt", downloadedAt);
        return object;
    }

    static DownloadRecord fromJson(JSONObject object) {
        return new DownloadRecord(
                object.optString("title", "小红书视频"),
                object.optString("author", ""),
                object.optString("fileName", "视频.mp4"),
                object.optString("uri", ""),
                object.optLong("size", 0),
                object.optLong("downloadedAt", 0));
    }
}
