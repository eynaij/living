package com.lianqu.app;

import android.text.Html;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class XhsResolver {
    private static final String TAG = "XhsResolver";
    private static final int MAX_REDIRECTS = 8;
    private static final Pattern LINK_PATTERN = Pattern.compile(
            "(?i)(?:https?://)?(?:www\\.)?(?:xhslink\\.com|xiaohongshu\\.com)/[A-Za-z0-9\\-._~:/?#\\[\\]@!$&'()*+,;=%]+");
    private static final Pattern NOTE_ID_PATTERN = Pattern.compile("([0-9a-fA-F]{24})");
    private static final Pattern META_PATTERN = Pattern.compile("(?i)<meta\\b[^>]*>");
    private static final Pattern ESCAPED_VIDEO_PATTERN = Pattern.compile(
            "(?i)\"(?:masterUrl|videoUrl|playUrl|playAddr)\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"");
    private static final Pattern RAW_URL_PATTERN = Pattern.compile("(?i)https?://[^\\s\"'<>\\\\]+");
    private static final Pattern AUTHOR_PATTERN = Pattern.compile(
            "\"nick(?:name|Name)\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"");
    private static final String[] VIDEO_KEYS = {"masterUrl", "videoUrl", "playUrl", "playAddr", "url"};

    static final class ResolveException extends Exception {
        ResolveException(String message) {
            super(message);
        }
    }

    private static final class Candidate {
        final String url;
        final int width;
        final int height;
        final int bitrate;
        final long durationMs;

        Candidate(String url, int width, int height, int bitrate, long durationMs) {
            this.url = url;
            this.width = width;
            this.height = height;
            this.bitrate = bitrate;
            this.durationMs = durationMs;
        }
    }

    private static final class PageData {
        String title = "";
        String author = "";
        String cover = "";
        long durationMs;
        final ArrayList<Candidate> candidates = new ArrayList<>();
        final Set<String> seenUrls = new HashSet<>();
    }

    static String extractLink(String text) {
        if (text == null) {
            return null;
        }
        Matcher matcher = LINK_PATTERN.matcher(text);
        if (!matcher.find()) {
            return null;
        }
        String value = matcher.group();
        while (value.endsWith(".") || value.endsWith(",") || value.endsWith(";")
                || value.endsWith("!") || value.endsWith("?") || value.endsWith(")")
                || value.endsWith("]") || value.endsWith("}")) {
            value = value.substring(0, value.length() - 1);
        }
        if (!value.regionMatches(true, 0, "http", 0, 4)) {
            value = "https://" + value;
        }
        try {
            URL url = new URL(Net.asHttps(value));
            if (!Net.isPageHost(url.getHost())) {
                return null;
            }
            return url.toString();
        } catch (Exception error) {
            return null;
        }
    }

    ResolvedVideo resolve(String sharedText) throws ResolveException {
        String link = extractLink(sharedText);
        if (link == null) {
            throw new ResolveException("没有找到有效的小红书链接，请重新复制完整分享文字或链接");
        }

        ArrayList<Candidate> candidates = new ArrayList<>();
        PageData data = new PageData();
        String currentUrl = link;
        boolean triedVariant = false;
        try {
            for (int redirect = 0; redirect <= MAX_REDIRECTS; redirect++) {
                URL url = new URL(Net.asHttps(currentUrl));
                if (!Net.isPageHost(url.getHost())) {
                    String recovered = recoverNoteUrl(currentUrl);
                    if (recovered != null) {
                        currentUrl = recovered;
                        continue;
                    }
                    throw new ResolveException("分享链接已失效，请在小红书中重新复制链接后重试");
                }
                HttpURLConnection connection = Net.open(url.toString(), true);
                try {
                    int status = connection.getResponseCode();
                    if (status >= 300 && status < 400) {
                        String location = connection.getHeaderField("Location");
                        if (location == null || location.trim().isEmpty()) {
                            throw new ResolveException("链接跳转不完整，请重新复制分享链接");
                        }
                        try {
                            currentUrl = new URL(url, location).toString();
                        } catch (Exception malformed) {
                            String recovered = recoverNoteUrl(location);
                            if (recovered == null) {
                                throw new ResolveException("分享链接已失效，请在小红书中重新复制链接后重试");
                            }
                            currentUrl = recovered;
                        }
                        continue;
                    }
                    if (status == 404 || status == 410) {
                        throw new ResolveException("笔记不存在、已删除，或当前未公开访问");
                    }
                    if (status == 401 || status == 403 || status == 412 || status == 461) {
                        String variant = exploreVariant(url.toString());
                        if (!triedVariant && variant != null) {
                            triedVariant = true;
                            currentUrl = variant;
                            continue;
                        }
                        throw new ResolveException("小红书要求验证或暂时限制访问（HTTP " + status + "），请稍后再试");
                    }
                    if (status != 200) {
                        throw new ResolveException("小红书页面暂时无法访问（HTTP " + status + "）");
                    }

                    String html = Net.readText(connection, 1500000);
                    if (html.trim().isEmpty()) {
                        throw new ResolveException("页面没有返回笔记内容，请稍后重试");
                    }
                    parsePage(html, data);
                    if (!data.candidates.isEmpty()) {
                        ArrayList<Candidate> ordered = orderCandidates(data.candidates);
                        ArrayList<String> urls = new ArrayList<>();
                        for (Candidate candidate : ordered) {
                            if (!urls.contains(candidate.url)) {
                                urls.add(candidate.url);
                            }
                        }
                        Candidate best = ordered.get(0);
                        return new ResolvedVideo(url.toString(), urls,
                                normalizeMediaUrl(data.cover), cleanTitle(data.title), cleanAuthor(data.author),
                                "小红书", "https://www.xiaohongshu.com/",
                                best.width, best.height,
                                best.durationMs > 0 ? best.durationMs : data.durationMs);
                    }
                    if (requiresVerification(html)) {
                        String variant = exploreVariant(url.toString());
                        if (!triedVariant && variant != null) {
                            triedVariant = true;
                            currentUrl = variant;
                            continue;
                        }
                        throw new ResolveException("页面要求登录或安全验证。链取不会绕过验证，请换一条公开链接或稍后重试");
                    }
                    if (containsUnavailable(html)) {
                        throw new ResolveException("这条笔记当前不可公开访问，可能已删除或仅部分用户可见");
                    }
                    String variant = exploreVariant(url.toString());
                    if (!triedVariant && variant != null) {
                        triedVariant = true;
                        currentUrl = variant;
                        continue;
                    }
                    throw new ResolveException("页面中没有公开视频。它可能是图文笔记，或页面结构已更新");
                } finally {
                    connection.disconnect();
                }
            }
            throw new ResolveException("链接跳转次数过多，请复制最新分享链接后重试");
        } catch (ResolveException error) {
            throw error;
        } catch (java.net.SocketTimeoutException error) {
            throw new ResolveException("连接超时，请检查网络后重试");
        } catch (IOException error) {
            Log.w(TAG, "Network resolve failed", error);
            throw new ResolveException("网络连接失败，请检查网络或稍后重试");
        } catch (Exception error) {
            Log.w(TAG, "Page resolve failed", error);
            throw new ResolveException("暂时无法识别这条笔记，请确认链接公开可访问后重试");
        }
    }

    private static String recoverNoteUrl(String rawUrl) {
        Matcher matcher = NOTE_ID_PATTERN.matcher(rawUrl == null ? "" : rawUrl);
        return matcher.find() ? "https://www.xiaohongshu.com/explore/" + matcher.group(1) : null;
    }

    private static String exploreVariant(String rawUrl) {
        try {
            URL url = new URL(rawUrl);
            String path = url.getPath();
            String noteId = null;
            for (String marker : new String[]{"/discovery/item/", "/explore/"}) {
                int index = path.indexOf(marker);
                if (index >= 0) {
                    noteId = path.substring(index + marker.length());
                    int slash = noteId.indexOf('/');
                    if (slash >= 0) {
                        noteId = noteId.substring(0, slash);
                    }
                    break;
                }
            }
            if (noteId == null || noteId.isEmpty() || path.startsWith("/explore/")) {
                return null;
            }
            String query = url.getQuery();
            return "https://www.xiaohongshu.com/explore/" + noteId + (query == null ? "" : "?" + query);
        } catch (Exception error) {
            return null;
        }
    }

    private static void parsePage(String html, PageData data) {
        data.title = firstMeta(html, "og:title", "twitter:title", "title");
        data.cover = firstMeta(html, "og:image", "twitter:image");

        // 先读结构化数据，保留清晰度、时长等信息；正则兜底只补充遗漏的地址。
        String initialState = extractInitialState(html);
        if (initialState != null) {
            try {
                String validJson = initialState.replaceAll(":undefined\\s*([,}])", ":null$1");
                walkJson(new JSONObject(validJson), data, 0);
            } catch (JSONException error) {
                Log.d(TAG, "Initial state is not plain JSON; HTML candidates retained");
            }
        }
        if (data.author.isEmpty()) {
            data.author = firstMeta(html, "author", "article:author", "og:article:author");
        }
        if (data.author.isEmpty() && initialState != null) {
            Matcher authorMatcher = AUTHOR_PATTERN.matcher(initialState);
            if (authorMatcher.find()) {
                data.author = decodeJsonString(authorMatcher.group(1));
            }
        }
        data.author = cleanAuthor(data.author);

        String directVideo = firstMeta(html, "og:video:secure_url", "og:video:url", "og:video", "twitter:player:stream");
        addCandidate(data, "og:video", directVideo, 0, 0, 0, 0);

        Matcher escaped = ESCAPED_VIDEO_PATTERN.matcher(html);
        while (escaped.find()) {
            addCandidate(data, "masterUrl", decodeJsonString(escaped.group(1)), 0, 0, 0, 0);
        }
        Matcher raw = RAW_URL_PATTERN.matcher(html);
        while (raw.find()) {
            addCandidate(data, "url", decodeHtml(raw.group()), 0, 0, 0, 0);
        }
    }

    private static String extractInitialState(String html) {
        Pattern pattern = Pattern.compile("(?i)window\\.__INITIAL_STATE__\\s*=\\s*");
        Matcher matcher = pattern.matcher(html);
        if (!matcher.find()) {
            return null;
        }
        int start = html.indexOf('{', matcher.end());
        if (start < 0 || start > matcher.end() + 80) {
            return null;
        }
        int end = html.indexOf("</script>", start);
        if (end < 0) {
            end = html.length();
        }
        String value = html.substring(start, end).trim();
        while (value.endsWith(";")) {
            value = value.substring(0, value.length() - 1).trim();
        }
        return value;
    }

    private static void walkJson(Object value, PageData data, int depth) {
        if (value == null || depth > 28 || data.candidates.size() > 80) {
            return;
        }
        if (value instanceof JSONObject) {
            JSONObject object = (JSONObject) value;
            if (object.has("noteId")) {
                String title = object.optString("title", "").trim();
                String desc = object.optString("desc", "").trim();
                data.title = !title.isEmpty() ? title : desc;
                if (data.author.isEmpty()) {
                    String nickname = readNickname(object.optJSONObject("user"));
                    if (!nickname.isEmpty()) {
                        data.author = nickname;
                    }
                }
                if (data.cover.isEmpty()) {
                    JSONArray images = object.optJSONArray("imageList");
                    JSONObject first = images == null ? null : images.optJSONObject(0);
                    if (first != null) {
                        data.cover = first.optString("url", "");
                    }
                }
            }
            if (object.has("video")) {
                if (data.title.isEmpty() || "小红书".equals(data.title)) {
                    data.title = object.optString("title", object.optString("desc", data.title));
                }
                if (data.author.isEmpty()) {
                    String nickname = readNickname(object.optJSONObject("user"));
                    if (!nickname.isEmpty()) {
                        data.author = nickname;
                    }
                }
            }
            int width = object.optInt("width", 0);
            int height = object.optInt("height", 0);
            int bitrate = object.optInt("videoBitrate", object.optInt("bitrate", 0));
            long duration = normalizeDuration(object.optLong("duration", 0));
            if (duration > 0) {
                data.durationMs = duration;
            }
            for (String key : VIDEO_KEYS) {
                addCandidate(data, key, object.optString(key, ""), width, height, bitrate, duration);
            }
            JSONArray backups = object.optJSONArray("backupUrls");
            if (backups != null && (object.has("masterUrl") || object.has("videoUrl"))) {
                for (int i = 0; i < backups.length(); i++) {
                    addCandidate(data, "masterUrl", backups.optString(i, ""), width, height, bitrate, duration);
                }
            }
            Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                Object child = object.opt(keys.next());
                if (child instanceof JSONObject || child instanceof JSONArray) {
                    walkJson(child, data, depth + 1);
                }
            }
        } else if (value instanceof JSONArray) {
            JSONArray array = (JSONArray) value;
            for (int i = 0; i < array.length(); i++) {
                Object child = array.opt(i);
                if (child instanceof JSONObject || child instanceof JSONArray) {
                    walkJson(child, data, depth + 1);
                }
            }
        }
    }

    private static void addCandidate(PageData data, String key, String rawUrl,
                                     int width, int height, int bitrate, long durationMs) {
        String url = normalizeMediaUrl(rawUrl);
        if (url.isEmpty() || !looksLikeVideo(key, url) || data.seenUrls.contains(url)) {
            return;
        }
        data.seenUrls.add(url);
        data.candidates.add(new Candidate(url, width, height, bitrate, durationMs));
    }

    private static boolean looksLikeVideo(String key, String url) {
        try {
            URI uri = new URI(url);
            if (!Net.isMediaHost(uri.getHost())) {
                return false;
            }
            String lower = url.toLowerCase(Locale.ROOT);
            String host = uri.getHost().toLowerCase(Locale.ROOT);
            return host.contains("sns-video") || lower.contains(".mp4")
                    || (!"url".equals(key) && (host.contains("video") || lower.contains("/stream/")));
        } catch (Exception error) {
            return false;
        }
    }

    private static ArrayList<Candidate> orderCandidates(ArrayList<Candidate> values) {
        ArrayList<Candidate> candidates = new ArrayList<>(values);
        Collections.sort(candidates, new Comparator<Candidate>() {
            @Override
            public int compare(Candidate left, Candidate right) {
                int host = Boolean.compare(isBackupHost(left.url), isBackupHost(right.url));
                if (host != 0) {
                    return host;
                }
                int quality = Integer.compare(right.width * right.height, left.width * left.height);
                if (quality != 0) {
                    return quality;
                }
                return Integer.compare(right.bitrate, left.bitrate);
            }
        });
        int limit = Math.min(candidates.size(), 6);
        return new ArrayList<>(candidates.subList(0, limit));
    }

    private static boolean isBackupHost(String url) {
        String lower = url.toLowerCase(Locale.ROOT);
        return lower.contains("sns-bak") || lower.contains("sns-bak-v");
    }

    private static long normalizeDuration(long value) {
        if (value <= 0) {
            return 0;
        }
        return value < 1000 ? value * 1000 : value;
    }

    private static String normalizeMediaUrl(String rawUrl) {
        if (rawUrl == null) {
            return "";
        }
        String value = rawUrl.trim()
                .replace("&amp;", "&")
                .replace("&#38;", "&")
                .replace("\\/", "/")
                .replace("\\u002F", "/");
        if (value.regionMatches(true, 0, "http%3A", 0, 7)
                || value.regionMatches(true, 0, "https%3A", 0, 8)) {
            try {
                value = URLDecoder.decode(value, "UTF-8");
            } catch (Exception ignored) {
                return "";
            }
        }
        value = Net.asHttps(value);
        try {
            URI uri = new URI(value);
            return Net.isMediaHost(uri.getHost()) ? value : "";
        } catch (Exception error) {
            return "";
        }
    }

    private static String firstMeta(String html, String... names) {
        Matcher matcher = META_PATTERN.matcher(html);
        while (matcher.find()) {
            String tag = matcher.group();
            String property = firstAttribute(tag, "property");
            if (property.isEmpty()) {
                property = firstAttribute(tag, "name");
            }
            for (String name : names) {
                if (name.equalsIgnoreCase(property)) {
                    return decodeHtml(firstAttribute(tag, "content"));
                }
            }
        }
        return "";
    }

    private static String firstAttribute(String tag, String name) {
        Pattern pattern = Pattern.compile("(?i)(?:^|\\s)" + Pattern.quote(name) + "\\s*=\\s*([\"'])(.*?)\\1");
        Matcher matcher = pattern.matcher(tag);
        return matcher.find() ? matcher.group(2) : "";
    }

    private static String decodeJsonString(String value) {
        try {
            return new JSONObject("{\"value\":\"" + value + "\"}").optString("value", "");
        } catch (JSONException error) {
            return value.replace("\\/", "/");
        }
    }

    private static String decodeHtml(String value) {
        if (value == null) {
            return "";
        }
        return Html.fromHtml(value, Html.FROM_HTML_MODE_LEGACY).toString().trim();
    }

    private static String cleanTitle(String value) {
        String title = decodeHtml(value).replaceAll("\\s+", " ").trim();
        title = title.replaceAll("\\s*[-_丨|]\\s*小红书\\s*$", "").trim();
        return title.isEmpty() ? "小红书视频" : title;
    }

    private static String readNickname(JSONObject user) {
        if (user == null) {
            return "";
        }
        for (String key : new String[]{"nickname", "nickName", "name", "userName"}) {
            String value = cleanAuthor(user.optString(key, ""));
            if (!value.isEmpty()) {
                return value;
            }
        }
        return "";
    }

    private static String cleanAuthor(String value) {
        String author = decodeHtml(value == null ? "" : value).replaceAll("\\s+", " ").trim();
        while (author.startsWith("@")) {
            author = author.substring(1).trim();
        }
        if (author.length() > 30) {
            author = author.substring(0, 30).trim();
        }
        return author;
    }

    private static boolean requiresVerification(String html) {
        String lower = html.toLowerCase(Locale.ROOT);
        return lower.contains("安全验证") || lower.contains("请完成验证")
                || lower.contains("captcha") || lower.contains("verify-center")
                || lower.contains("登录后查看") || lower.contains("login-panel");
    }

    private static boolean containsUnavailable(String html) {
        return html.contains("当前笔记暂时无法浏览") || html.contains("笔记不存在")
                || html.contains("内容不存在") || html.contains("已被删除");
    }
}
