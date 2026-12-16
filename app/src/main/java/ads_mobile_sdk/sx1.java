package ads_mobile_sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class sx1<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f14931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f14932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f14933c;

    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final sd4.a f14934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f14935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final sd4.a f14936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f14937d;

        public a(sd4.a r3, K r4, sd4.a r5, V r6) {
            this.f14934a = r3;
            this.f14935b = r4;
            this.f14936c = r5;
            this.f14937d = r6;
        }
    }

    private sx1(sd4.a r3, K r4, sd4.a r5, V r6) {
        this.f14931a = new a(r3, r4, r5, r6);
        this.f14932b = r4;
        this.f14933c = r6;
    }

    public int a(int r3, K r4, V r5) {
        int r6 = e00.h(r3);
        return e00.d(a(this.f14931a, r4, r5)) + r6;
    }

    public static <K, V> int a(a<K, V> r3, K r4, V r5) {
        return pt0.a(r3.f14934a, 1, r4) + pt0.a(r3.f14936c, 2, r5);
    }

    public a<K, V> a() {
        return this.f14931a;
    }

    public static <K, V> void a(e00 r3, a<K, V> r4, K r5, V r6) throws IOException {
        pt0.a(r3, r4.f14934a, 1, r5);
        pt0.a(r3, r4.f14936c, 2, r6);
    }

    public static <K, V> sx1<K, V> a(sd4.a r3, K r4, sd4.a r5, V r6) {
        return new sx1(r3, r4, r5, r6);
    }
}
