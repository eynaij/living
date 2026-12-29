package com.qingying;

import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class PinnedFolders {
    private static final String KEY_IDS = "ids";
    private static final String PREFS = "pinned_folders";

    private PinnedFolders() {
    }

    public static Set<String> get(Context context) {
        return new HashSet(context.getSharedPreferences(Space.of(context, PREFS), 0).getStringSet(KEY_IDS, Collections.EMPTY_SET));
    }

    public static boolean isPinned(Context context, String str) {
        return get(context).contains(str);
    }

    public static boolean toggle(Context context, String str) {
        boolean z;
        Set<String> set = get(context);
        if (set.contains(str)) {
            set.remove(str);
            z = false;
        } else {
            set.add(str);
            z = true;
        }
        context.getSharedPreferences(Space.of(context, PREFS), 0).edit().putStringSet(KEY_IDS, set).apply();
        return z;
    }
}
