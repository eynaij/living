package com.lianqu.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.Html;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class BiliResolver {
    private static final String TAG = "BiliResolver";
    private static final String REFERER = "https://www.bilibili.com/";
    private static final Pattern LINK_PATTERN = Pattern.compile(
            "(?i)(?:https?://)?(?:www\\.|m\\.)?(?:b23\\.tv|bilibili\\.com)/[A-Za-z0-9\\-._~:/?#\\[\\]@!$&'()*+,;=%]+");
    private static final Pattern BV_PATTERN = Pattern.compile("(BV[0-9A-Za-z]{10})");
    private static final Pattern AV_PATTERN = Pattern.compile("(?i)av(\\d+)");
    private static final int[] QUALITY_ORDER = {80, 64, 32, 16};

    private static final class PlayResult {
        final ArrayList<String> urls = new ArrayList<>();
        int quality;
    }

    private final Context context;

    BiliResolver(Context context) {
        Context application = context.getApplicationContext();
        this.context = application == null ? context : application;
    }

    static String extractLink(String text) {
        if (text == null) {
            return null;
        }
        Matcher matcher = LINK_PATTERN.matcher(text);
        if (matcher.find()) {
            String value = matcher.group();
            while (value.endsWith(".") || value.endsWith(",") || value.endsWith(";")
                    || value.endsWith("!") || value.endsWith("?") || value.endsWith(")")) {
                value = value.substring(0, value.length() - 1);
            }
            if (!value.regionMatches(true, 0, "http", 0, 4)) {
                value = "https://" + value;
            }
            return Net.asHttps(value);
        }
        Matcher bv = BV_PATTERN.matcher(text);
        if (bv.find()) {
            return "https://www.bilibili.com/video/" + bv.group(1);
        }
        return null;
    }

    ResolvedVideo resolve(String sharedText) throws XhsResolver.ResolveException {
        String link = extractLink(sharedText);
        if (link == null) {
            throw new XhsResolver.ResolveException("没有找到有效的 B站链接");
        }
        String pageUrl = followShortLink(link);
        String bvid = findBv(pageUrl);
        String aid = findAv(pageUrl);
        if (bvid == null && aid == null) {
            throw new XhsResolver.ResolveException("链接里没有识别到 B站视频编号，请重新复制视频链接");
        }
        int page = readPageIndex(pageUrl);

        try {
            JSONObject view = requestJson("https://api.bilibili.com/x/web-interface/view?"
                    + (bvid != null ? "bvid=" + bvid : "aid=" + aid));
            JSONObject data = view.getJSONObject("data");
            String title = Html.fromHtml(data.optString("title", ""), Html.FROM_HTML_MODE_LEGACY).toString().trim();
            JSONObject owner = data.optJSONObject("owner");
            String author = owner == null ? "" : owner.optString("name", "").trim();
            if (author.isEmpty()) {
                JSONArray staff = data.optJSONArray("staff");
                if (staff != null && staff.length() > 0) {
                    JSONObject firstStaff = staff.optJSONObject(0);
                    if (firstStaff != null) {
                        author = firstStaff.optString("name", "").trim();
                    }
                }
            }
            if (author.isEmpty()) {
                author = data.optString("author", "").trim();
            }
            author = Html.fromHtml(author, Html.FROM_HTML_MODE_LEGACY).toString()
                    .replaceAll("\\s+", " ").trim();
            while (author.startsWith("@")) {
                author = author.substring(1).trim();
            }
            String cover = Net.asHttps(data.optString("pic", ""));
            long durationMs = data.optLong("duration", 0) * 1000L;
            String realBvid = data.optString("bvid", bvid);

            JSONArray pages = data.optJSONArray("pages");
            if (pages == null || pages.length() == 0) {
                throw new XhsResolver.ResolveException("这条视频没有可下载的分P信息");
            }
            int index = Math.min(Math.max(page, 1), pages.length()) - 1;
            JSONObject part = pages.optJSONObject(index);
            if (part == null) {
                throw new XhsResolver.ResolveException("没有找到对应的分P内容");
            }
            String cid = part.optString("cid", "");
            if (cid.isEmpty()) {
                throw new XhsResolver.ResolveException("没有拿到视频的 cid，请稍后重试");
            }
            if (pages.length() > 1) {
                String partName = part.optString("part", "").trim();
                if (!partName.isEmpty()) {
                    title = title + " P" + (index + 1) + " " + partName;
                }
                if (part.optLong("duration", 0) > 0) {
                    durationMs = part.optLong("duration", 0) * 1000L;
                }
            }
            JSONObject dimension = part.optJSONObject("dimension");
            int dimensionWidth = dimension == null ? 0 : dimension.optInt("width", 0);
            int dimensionHeight = dimension == null ? 0 : dimension.optInt("height", 0);

            // 网页版接口给出的地址常带 IP 签名，在移动网络换出口后会 403；
            // 优先用 html5 通道取音视频合一的 mp4，再退回标准通道。
            PlayResult play = null;
            for (int quality : QUALITY_ORDER) {
                play = playUrls(realBvid, aid, cid, quality, true);
                if (!play.urls.isEmpty()) {
                    break;
                }
            }
            if (play == null || play.urls.isEmpty()) {
                play = playUrls(realBvid, aid, cid, 64, false);
            }
            if (play.urls.isEmpty()) {
                throw new XhsResolver.ResolveException(
                        "这个视频没有公开的完整音视频地址，可能仅提供会员清晰度或已限制访问");
            }
            int resolvedHeight = heightOf(play.quality);
            int width = resolvedHeight > 0 ? resolvedHeight * 16 / 9 : dimensionWidth;
            int height = resolvedHeight > 0 ? resolvedHeight : dimensionHeight;
            return new ResolvedVideo(pageUrl, play.urls, cover, title, author,
                    "B站", REFERER, width, height, durationMs);
        } catch (XhsResolver.ResolveException error) {
            throw error;
        } catch (java.net.SocketTimeoutException error) {
            throw new XhsResolver.ResolveException("连接 B站超时，请检查网络后重试");
        } catch (Exception error) {
            Log.w(TAG, "Bilibili resolve failed", error);
            throw new XhsResolver.ResolveException("B站解析失败：" + describe(error));
        }
    }

    private PlayResult playUrls(String bvid, String aid, String cid, int quality, boolean html5) {
        PlayResult result = new PlayResult();
        StringBuilder api = new StringBuilder("https://api.bilibili.com/x/player/playurl?")
                .append(bvid == null || bvid.isEmpty() ? "aid=" + aid : "bvid=" + bvid)
                .append("&cid=").append(cid)
                .append("&qn=").append(quality)
                .append("&fnval=0&fnver=0&fourk=0");
        if (html5) {
            api.append("&platform=html5&high_quality=1");
        }
        try {
            JSONObject response = requestJson(api.toString());
            JSONObject data = response.optJSONObject("data");
            if (data == null) {
                return result;
            }
            result.quality = data.optInt("quality", 0);
            JSONArray durl = data.optJSONArray("durl");
            if (durl == null) {
                return result;
            }
            for (int i = 0; i < durl.length(); i++) {
                JSONObject item = durl.optJSONObject(i);
                if (item == null) {
                    continue;
                }
                addUrl(result, item.optString("url", ""));
                JSONArray backups = item.optJSONArray("backup_url");
                if (backups != null) {
                    for (int b = 0; b < backups.length(); b++) {
                        addUrl(result, backups.optString(b, ""));
                    }
                }
            }
        } catch (Exception error) {
            Log.d(TAG, "playurl qn=" + quality + " html5=" + html5 + " 不可用: " + error.getMessage());
        }
        return result;
    }

    private static void addUrl(PlayResult result, String rawUrl) {
        String url = Net.asHttps(rawUrl);
        if (!url.isEmpty() && !result.urls.contains(url)) {
            result.urls.add(url);
        }
    }

    private static int heightOf(int quality) {
        switch (quality) {
            case 127:
            case 126:
            case 125:
            case 120:
                return 4320;
            case 116:
                return 2160;
            case 112:
                return 1080;
            case 80:
                return 1080;
            case 74:
            case 64:
                return 720;
            case 32:
                return 480;
            case 16:
                return 360;
            default:
                return 0;
        }
    }

    private JSONObject requestJson(String apiUrl) throws Exception {
        HttpURLConnection connection = Net.openApi(apiUrl, REFERER, cookie());
        try {
            int status = connection.getResponseCode();
            if (status == 412) {
                throw new XhsResolver.ResolveException("B站触发访问风控（HTTP 412），请稍后重试或更换网络");
            }
            if (status != 200) {
                throw new XhsResolver.ResolveException("B站接口返回异常（HTTP " + status + "）");
            }
            String body = Net.readText(connection, 200000);
            JSONObject json = new JSONObject(body);
            int code = json.optInt("code", 0);
            if (code != 0) {
                throw new XhsResolver.ResolveException(biliError(code, json.optString("message", "")));
            }
            if (!(json.opt("data") instanceof JSONObject)) {
                throw new XhsResolver.ResolveException("B站没有返回视频信息，可能已被删除或不可见");
            }
            return json;
        } finally {
            connection.disconnect();
        }
    }

    private static String biliError(int code, String message) {
        if (code == -404 || code == 62002) {
            return "视频不存在、已删除，或当前不可公开访问";
        }
        if (code == -403) {
            return "这条视频没有公开观看权限，链取不会绕过限制";
        }
        if (code == 62004) {
            return "视频还在审核中，暂时无法下载";
        }
        return "B站返回错误：" + (message == null || message.isEmpty() ? "错误码 " + code : message);
    }

    private String followShortLink(String link) {
        String current = link;
        try {
            for (int hop = 0; hop < 6; hop++) {
                URL url = new URL(Net.asHttps(current));
                String host = url.getHost() == null ? "" : url.getHost().toLowerCase(Locale.ROOT);
                if (host.endsWith("bilibili.com")) {
                    return url.toString();
                }
                HttpURLConnection connection = Net.open(url.toString(), true, REFERER);
                try {
                    int status = connection.getResponseCode();
                    if (status >= 300 && status < 400) {
                        String location = connection.getHeaderField("Location");
                        if (location == null || location.isEmpty()) {
                            return current;
                        }
                        current = new URL(url, location).toString();
                        continue;
                    }
                    return url.toString();
                } finally {
                    connection.disconnect();
                }
            }
        } catch (IOException error) {
            Log.d(TAG, "Short link follow failed: " + error.getMessage());
        }
        return current;
    }

    private static String findBv(String url) {
        Matcher matcher = BV_PATTERN.matcher(url);
        return matcher.find() ? matcher.group(1) : null;
    }

    private static String findAv(String url) {
        Matcher matcher = AV_PATTERN.matcher(url);
        return matcher.find() ? matcher.group(1) : null;
    }

    private static int readPageIndex(String url) {
        try {
            String query = new URL(url).getQuery();
            if (query != null) {
                for (String pair : query.split("&")) {
                    if (pair.startsWith("p=")) {
                        return Integer.parseInt(pair.substring(2));
                    }
                }
            }
        } catch (Exception ignored) {
            // 使用默认第一P。
        }
        return 1;
    }

    private String cookie() {
        SharedPreferences preferences = context.getSharedPreferences("bili", Context.MODE_PRIVATE);
        String buvid = preferences.getString("buvid3", "");
        if (buvid == null || buvid.isEmpty()) {
            buvid = UUID.randomUUID().toString().replace("-", "").toUpperCase(Locale.ROOT);
            preferences.edit().putString("buvid3", buvid).apply();
        }
        return "buvid3=" + buvid + "infoc; b_nut=1700000000";
    }

    private static String describe(Exception error) {
        String message = error.getMessage();
        if (message == null || message.trim().isEmpty()) {
            return error.getClass().getSimpleName();
        }
        return message.length() > 80 ? message.substring(0, 80) : message;
    }
}
