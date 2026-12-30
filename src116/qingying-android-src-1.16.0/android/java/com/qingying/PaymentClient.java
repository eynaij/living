package com.qingying;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 会员支付客户端：下单 + 轮询订单状态。
 *
 * 服务端返回的激活码与本地 MemberCodes 格式一致，拿到后直接走 MemberStore.activate()。
 * 模拟环境：模拟器用 http://10.0.2.2:8787，真机改成电脑局域网 IP。
 * 正式环境：换成已备案的 HTTPS 域名，并在 AndroidManifest 移除 usesCleartextTraffic。
 */
final class PaymentClient {

    static final String DEFAULT_BASE_URL = "http://10.0.2.2:8787";
    private static final String PREFS = "payment";
    private static final String KEY_BASE_URL = "base_url";

    interface ResultCallback<T> {
        void onSuccess(T value);

        void onFailure(String message);
    }

    private static final ExecutorService IO = Executors.newSingleThreadExecutor();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private PaymentClient() { }

    static String getBaseUrl(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return prefs.getString(KEY_BASE_URL, DEFAULT_BASE_URL);
    }

    static void setBaseUrl(Context context, String url) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().putString(KEY_BASE_URL, url).apply();
    }

    /** 创建订单，成功返回 {orderId, payUrl}。 */
    static void createOrder(final Context context, final int planId, final String channel,
                            final ResultCallback<String[]> callback) {
        IO.execute(() -> {
            try {
                JSONObject body = new JSONObject();
                body.put("plan", planId);
                body.put("channel", channel);
                JSONObject resp = request(getBaseUrl(context), "POST", "/api/order", body.toString());
                final String orderId = resp.optString("orderId", "");
                final String payUrl = resp.optString("payUrl", "");
                if (orderId.isEmpty() || payUrl.isEmpty()) {
                    throw new IOException("服务端返回异常");
                }
                MAIN.post(() -> callback.onSuccess(new String[]{orderId, payUrl}));
            } catch (final Exception e) {
                MAIN.post(() -> callback.onFailure(describe(e)));
            }
        });
    }

    /** 查询订单：已支付返回激活码，等待中返回 null。 */
    static void queryOrder(final Context context, final String orderId,
                           final ResultCallback<String> callback) {
        IO.execute(() -> {
            try {
                JSONObject resp = request(getBaseUrl(context), "GET", "/api/order/" + orderId, null);
                final String code = "paid".equals(resp.optString("status"))
                        ? resp.optString("code", "")
                        : null;
                MAIN.post(() -> callback.onSuccess(code));
            } catch (final Exception e) {
                MAIN.post(() -> callback.onFailure(describe(e)));
            }
        });
    }

    private static JSONObject request(String baseUrl, String method, String path, String body) throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(baseUrl + path).openConnection();
        try {
            conn.setConnectTimeout(8000);
            conn.setReadTimeout(8000);
            conn.setRequestMethod(method);
            conn.setRequestProperty("Accept", "application/json");
            if (body != null) {
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                try (OutputStream out = conn.getOutputStream()) {
                    out.write(body.getBytes(StandardCharsets.UTF_8));
                }
            }
            int status = conn.getResponseCode();
            InputStream in = status >= 200 && status < 300 ? conn.getInputStream() : conn.getErrorStream();
            String text = readAll(in);
            if (status < 200 || status >= 300) {
                throw new IOException("服务端错误 " + status);
            }
            return new JSONObject(text);
        } finally {
            conn.disconnect();
        }
    }

    private static String readAll(InputStream in) throws IOException {
        if (in == null) return "";
        try (InputStream input = in; ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[4096];
            int read;
            while ((read = input.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return out.toString("UTF-8");
        }
    }

    private static String describe(Exception e) {
        String message = e.getMessage();
        return message == null || message.isEmpty() ? "网络异常，请检查支付服务地址" : message;
    }
}
