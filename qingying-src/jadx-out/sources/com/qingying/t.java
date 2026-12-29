package com.qingying;

import java.text.Collator;
import java.util.Comparator;
import org.json.JSONObject;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public final /* synthetic */ class t implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return PlayHistoryStore.a((JSONObject) this.b, (String) obj, (String) obj2);
            default:
                return VideoStore.a((Collator) this.b, (Video) obj, (Video) obj2);
        }
    }
}
