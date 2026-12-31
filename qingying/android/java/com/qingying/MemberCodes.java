package com.qingying;

import java.nio.charset.Charset;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * 会员激活码的离线校验。
 * 码结构：6 字节内容（版本、套餐、天数、随机数）+ 4 字节 HMAC 截断，共 10 字节，
 * 用 32 进制编码为 16 个字符，按 4 位分组显示，例如 QY-AB12-CD34-EF56-GH78。
 */
final class MemberCodes {

    private static final String SECRET = "QY-MEMBER-2026-9f3a7c1e5b2d4f60";
    private static final char[] ALPHABET = "23456789ABCDEFGHJKLMNPQRSTUVWXYZ".toCharArray();
    private static final Charset UTF8 = Charset.forName("UTF-8");

    static final int VERSION = 1;

    private MemberCodes() { }

    static final class Payload {
        int plan;
        int days;
        int serial;
    }

    /** 校验并解析激活码；格式不对或签名不符返回 null。 */
    static Payload parse(String raw) {
        if (raw == null) return null;
        String compact = raw.toUpperCase().replaceAll("[^0-9A-Z]", "");
        if (compact.startsWith("QY")) compact = compact.substring(2);
        if (compact.length() != 16) return null;

        byte[] data = decode(compact);
        if (data == null || data.length != 10) return null;

        byte[] payload = new byte[6];
        System.arraycopy(data, 0, payload, 0, 6);
        if ((payload[0] & 0xFF) != VERSION) return null;

        byte[] expect = sign(payload);
        for (int i = 0; i < 4; i++) {
            if (expect[i] != data[6 + i]) return null;
        }

        Payload result = new Payload();
        result.plan = payload[1] & 0xFF;
        result.days = ((payload[2] & 0xFF) << 8) | (payload[3] & 0xFF);
        result.serial = ((payload[4] & 0xFF) << 8) | (payload[5] & 0xFF);
        return result;
    }

    static byte[] sign(byte[] payload) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(SECRET.getBytes(UTF8), "HmacSHA256"));
            return mac.doFinal(payload);
        } catch (Exception e) {
            return new byte[32];
        }
    }

    private static byte[] decode(String compact) {
        StringBuilder bits = new StringBuilder();
        for (int i = 0; i < compact.length(); i++) {
            int index = indexOf(compact.charAt(i));
            if (index < 0) return null;
            bits.append(String.format("%5s", Integer.toBinaryString(index)).replace(' ', '0'));
        }
        byte[] out = new byte[10];
        for (int i = 0; i < 10; i++) {
            out[i] = (byte) Integer.parseInt(bits.substring(i * 8, i * 8 + 8), 2);
        }
        return out;
    }

    private static int indexOf(char c) {
        for (int i = 0; i < ALPHABET.length; i++) {
            if (ALPHABET[i] == c) return i;
        }
        return -1;
    }
}
