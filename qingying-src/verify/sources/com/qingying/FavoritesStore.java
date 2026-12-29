package com.qingying;

import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final class FavoritesStore {
    private static final String KEY_IDS = "ids";
    private static final String PREFS = "favorites";

    private FavoritesStore() {
    }

    public static Set<String> get(Context context) {
        return new HashSet(context.getSharedPreferences(Space.of(context, PREFS), 0).getStringSet(KEY_IDS, Collections.EMPTY_SET));
    }

    public static boolean isFavorite(Context context, long j) {
        return get(context).contains(String.valueOf(j));
    }

    public static boolean toggle(Context context, long j) {
        boolean z;
        Set<String> set = get(context);
        String valueOf = String.valueOf(j);
        if (set.contains(valueOf)) {
            set.remove(valueOf);
            z = false;
        } else {
            set.add(valueOf);
            z = true;
        }
        context.getSharedPreferences(Space.of(context, PREFS), 0).edit().putStringSet(KEY_IDS, set).apply();
        return z;
    }
}
