package com.qingying;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class VideoStore {
    static final String CUSTOM_PREFIX = "__custom__";
    static final String FAVORITES_BUCKET = "__favorites__";
    static final String HISTORY_BUCKET = "__history__";

    private VideoStore() {
    }

    private static int compareNatural(String str, String str2, Collator collator) {
        int length;
        int length2;
        int i = 0;
        int i2 = 0;
        while (i < str.length() && i2 < str2.length()) {
            char charAt = str.charAt(i);
            char charAt2 = str2.charAt(i2);
            if (Character.isDigit(charAt) && Character.isDigit(charAt2)) {
                int i3 = i;
                while (i3 < str.length() && Character.isDigit(str.charAt(i3))) {
                    i3++;
                }
                int i4 = i2;
                while (i4 < str2.length() && Character.isDigit(str2.charAt(i4))) {
                    i4++;
                }
                String stripZeros = stripZeros(str.substring(i, i3));
                String stripZeros2 = stripZeros(str2.substring(i2, i4));
                if (stripZeros.length() != stripZeros2.length()) {
                    length = stripZeros.length();
                    length2 = stripZeros2.length();
                    break;
                }
                int compareTo = stripZeros.compareTo(stripZeros2);
                if (compareTo != 0) {
                    return compareTo;
                }
                i = i3;
                i2 = i4;
            } else {
                int compare = collator.compare(String.valueOf(charAt), String.valueOf(charAt2));
                if (compare != 0) {
                    return compare;
                }
                i++;
                i2++;
            }
        }
        length = str.length() - i;
        length2 = str2.length() - i2;
        return length - length2;
    }

    public static List<Folder> effectiveFolders(Context context) {
        String str;
        List<Video> queryAllVideos = queryAllVideos(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Video video : queryAllVideos) {
            String targetOf = VideoFolders.targetOf(context, video.id);
            if (targetOf != null) {
                if (!targetOf.startsWith(CUSTOM_PREFIX)) {
                    str = VideoFolders.targetNameOf(context, video.id);
                }
            } else {
                String str2 = video.bucketId;
                if (str2 != null && !str2.isEmpty()) {
                    targetOf = video.bucketId;
                } else {
                    targetOf = "0";
                }
                str = video.folderName;
            }
            if (str == null || str.trim().isEmpty()) {
                str = "其他视频";
            }
            Folder folder = (Folder) linkedHashMap.get(targetOf);
            if (folder == null) {
                folder = new Folder();
                folder.bucketId = targetOf;
                folder.defaultName = str;
                folder.name = str;
                folder.coverId = video.id;
                linkedHashMap.put(targetOf, folder);
            }
            folder.count++;
            folder.totalMs = Math.max(0L, video.durationMs) + folder.totalMs;
        }
        return new ArrayList(linkedHashMap.values());
    }

    public static /* synthetic */ int lambda$sortByName$0(Collator collator, Video video, Video video2) {
        return compareNatural(video.name, video2.name, collator);
    }

    public static List<Video> queryAllVideos(Context context) {
        String string;
        long j;
        String string2;
        String string3;
        ArrayList arrayList = new ArrayList();
        try {
            Cursor query = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_display_name", "duration", "_size", "bucket_id", "bucket_display_name"}, null, null, "date_added DESC");
            if (query != null) {
                try {
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("_display_name");
                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("duration");
                    int columnIndexOrThrow4 = query.getColumnIndexOrThrow("_size");
                    int columnIndexOrThrow5 = query.getColumnIndexOrThrow("bucket_id");
                    int columnIndexOrThrow6 = query.getColumnIndexOrThrow("bucket_display_name");
                    while (query.moveToNext()) {
                        Video video = new Video();
                        video.id = query.getLong(columnIndexOrThrow);
                        if (query.isNull(columnIndexOrThrow2)) {
                            string = "未命名视频";
                        } else {
                            string = query.getString(columnIndexOrThrow2);
                        }
                        video.name = string;
                        long j2 = 0;
                        if (query.isNull(columnIndexOrThrow3)) {
                            j = 0;
                        } else {
                            j = query.getLong(columnIndexOrThrow3);
                        }
                        video.durationMs = j;
                        if (!query.isNull(columnIndexOrThrow4)) {
                            j2 = query.getLong(columnIndexOrThrow4);
                        }
                        video.size = j2;
                        if (query.isNull(columnIndexOrThrow5)) {
                            string2 = "0";
                        } else {
                            string2 = query.getString(columnIndexOrThrow5);
                        }
                        video.bucketId = string2;
                        if (query.isNull(columnIndexOrThrow6)) {
                            string3 = "";
                        } else {
                            string3 = query.getString(columnIndexOrThrow6);
                        }
                        video.folderName = string3;
                        arrayList.add(video);
                    }
                } finally {
                }
            }
            if (query != null) {
                query.close();
            }
        } catch (Exception unused) {
        }
        sortByName(arrayList);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0225 A[Catch: Exception -> 0x023b, TRY_LEAVE, TryCatch #9 {Exception -> 0x023b, blocks: (B:173:0x021f, B:172:0x021c, B:27:0x0225, B:168:0x0217), top: B:22:0x018a, inners: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x038a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<com.qingying.Video> queryVideos(android.content.Context r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qingying.VideoStore.queryVideos(android.content.Context, java.lang.String):java.util.List");
    }

    public static void sortByName(List<Video> list) {
        Collections.sort(list, new t(Collator.getInstance(Locale.CHINA), 1));
    }

    private static String stripZeros(String str) {
        int i = 0;
        while (i < str.length() - 1 && str.charAt(i) == '0') {
            i++;
        }
        return str.substring(i);
    }
}
