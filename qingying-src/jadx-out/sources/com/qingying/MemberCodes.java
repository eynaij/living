package com.qingying;

import java.nio.charset.Charset;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class MemberCodes {
    private static final String SECRET = "QY-MEMBER-2026-9f3a7c1e5b2d4f60";
    static final int VERSION = 1;
    private static final char[] ALPHABET = "23456789ABCDEFGHJKLMNPQRSTUVWXYZ".toCharArray();
    private static final Charset UTF8 = Charset.forName("UTF-8");

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public static final class Payload {
        int days;
        int plan;
        int serial;
    }

    private MemberCodes() {
    }

    private static byte[] decode(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i += VERSION) {
            int indexOf = indexOf(str.charAt(i));
            if (indexOf < 0) {
                return null;
            }
            sb.append(String.format("%5s", Integer.toBinaryString(indexOf)).replace(' ', '0'));
        }
        byte[] bArr = new byte[10];
        for (int i2 = 0; i2 < 10; i2 += VERSION) {
            int i3 = i2 * 8;
            bArr[i2] = (byte) Integer.parseInt(sb.substring(i3, i3 + 8), 2);
        }
        return bArr;
    }

    private static int indexOf(char c) {
        int i = 0;
        while (true) {
            char[] cArr = ALPHABET;
            if (i < cArr.length) {
                if (cArr[i] == c) {
                    return i;
                }
                i += VERSION;
            } else {
                return -1;
            }
        }
    }

    public static Payload parse(String str) {
        byte[] decode;
        if (str == null) {
            return null;
        }
        String replaceAll = str.toUpperCase().replaceAll("[^0-9A-Z]", "");
        if (replaceAll.startsWith("QY")) {
            replaceAll = replaceAll.substring(2);
        }
        if (replaceAll.length() != 16 || (decode = decode(replaceAll)) == null || decode.length != 10) {
            return null;
        }
        byte[] bArr = new byte[6];
        System.arraycopy(decode, 0, bArr, 0, 6);
        if ((bArr[0] & 255) != VERSION) {
            return null;
        }
        byte[] sign = sign(bArr);
        for (int i = 0; i < 4; i += VERSION) {
            if (sign[i] != decode[i + 6]) {
                return null;
            }
        }
        Payload payload = new Payload();
        payload.plan = bArr[VERSION] & 255;
        payload.days = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        payload.serial = ((bArr[4] & 255) << 8) | (bArr[5] & 255);
        return payload;
    }

    public static byte[] sign(byte[] bArr) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(SECRET.getBytes(UTF8), "HmacSHA256"));
            return mac.doFinal(bArr);
        } catch (Exception unused) {
            return new byte[32];
        }
    }
}
