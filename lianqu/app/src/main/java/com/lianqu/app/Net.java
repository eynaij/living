package com.lianqu.app;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;
import java.util.zip.GZIPInputStream;

final class Net {
    static final String USER_AGENT = "Mozilla/5.0 (Linux; Android 14; Pixel 8 Pro) "
            + "AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36";

    private Net() {
    }

    static HttpURLConnection open(String rawUrl, boolean page) throws IOException {
        URL url = new URL(asHttps(rawUrl));
        if (!"https".equalsIgnoreCase(url.getProtocol())) {
            throw new IOException("仅允许 HTTPS 连接");
        }
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(30000);
        connection.setInstanceFollowRedirects(false);
        connection.setRequestProperty("User-Agent", USER_AGENT);
        connection.setRequestProperty("Accept-Language", "zh-CN,zh;q=0.9");
        connection.setRequestProperty("Referer", "https://www.xiaohongshu.com/");
        if (page) {
            connection.setRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
            connection.setRequestProperty("Accept-Encoding", "gzip");
        } else {
            connection.setRequestProperty("Accept", "video/mp4,video/*,image/*,*/*;q=0.8");
        }
        return connection;
    }

    static String asHttps(String rawUrl) {
        String value = rawUrl == null ? "" : rawUrl.trim();
        if (value.regionMatches(true, 0, "http://", 0, 7)) {
            return "https://" + value.substring(7);
        }
        if (value.startsWith("//")) {
            return "https:" + value;
        }
        return value;
    }

    static String readText(HttpURLConnection connection, int maxChars) throws IOException {
        InputStream stream = connection.getResponseCode() >= 400
                ? connection.getErrorStream() : connection.getInputStream();
        if (stream == null) {
            return "";
        }
        if ("gzip".equalsIgnoreCase(connection.getContentEncoding())) {
            stream = new GZIPInputStream(stream);
        }
        try (InputStream input = stream; ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int total = 0;
            int count;
            while ((count = input.read(buffer)) != -1) {
                total += count;
                if (total > maxChars * 4) {
                    throw new IOException("页面内容过大");
                }
                output.write(buffer, 0, count);
            }
            return new String(output.toByteArray(), "UTF-8");
        }
    }

    static boolean isPageHost(String host) {
        if (host == null) {
            return false;
        }
        String value = host.toLowerCase(Locale.ROOT);
        return value.equals("xhslink.com") || value.endsWith(".xhslink.com")
                || value.equals("xiaohongshu.com") || value.endsWith(".xiaohongshu.com");
    }

    static boolean isMediaHost(String host) {
        if (host == null) {
            return false;
        }
        String value = host.toLowerCase(Locale.ROOT);
        return value.equals("xhscdn.com") || value.endsWith(".xhscdn.com")
                || value.equals("xiaohongshu.com") || value.endsWith(".xiaohongshu.com");
    }
}
