package a;

import java.util.Comparator;

/* compiled from: r8-map-id-790666a31611a70fe615b3a441ad78ab7f23fec2fb671a8723b9882d6283de30 */
/* loaded from: /workspace/shixu/apk/classes.dex */
public final /* synthetic */ class v implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f24a) {
            case 0:
                return Long.compare(((x) obj2).b, ((x) obj).b);
            default:
                return Long.compare(((y) obj2).d, ((y) obj).d);
        }
    }
}
