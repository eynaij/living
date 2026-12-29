package com.qingying;

import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class Fmt {
    private Fmt() {
    }

    public static String duration(long j) {
        if (j <= 0) {
            return "00:00";
        }
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        long j4 = (j2 % 3600) / 60;
        long j5 = j2 % 60;
        if (j3 > 0) {
            return String.format(Locale.US, "%d:%02d:%02d", Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5));
        }
        return String.format(Locale.US, "%02d:%02d", Long.valueOf(j4), Long.valueOf(j5));
    }

    public static String size(long j) {
        if (j <= 0) {
            return "";
        }
        double d = j / 1024.0d;
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return String.format(Locale.US, "%.0f KB", Double.valueOf(d));
        }
        if (d2 < 1024.0d) {
            return String.format(Locale.US, "%.1f MB", Double.valueOf(d2));
        }
        return String.format(Locale.US, "%.2f GB", Double.valueOf(d2 / 1024.0d));
    }
}
