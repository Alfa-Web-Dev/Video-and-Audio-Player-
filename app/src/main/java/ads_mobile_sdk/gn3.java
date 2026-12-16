package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class gn3 extends z11 implements h02 {
    private static final gn3 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5708c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5709d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5710e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5711f = 4;
    private boolean cacheHit_;
    private int retryNumber_;
    private boolean thirdPartyCookiesEnabled_;
    private boolean wasLastSignalUsed_;

    static {
        gn3 r3 = new gn3();
        DEFAULT_INSTANCE = r3;
        z11.a(gn3.class, r3);
    }

    public gn3() {
    }

    static /* bridge */ /* synthetic */ gn3 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(gn3 r3, boolean r4) {
        r3.cacheHit_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(gn3 r3, int r4) {
        r3.retryNumber_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(gn3 r3, boolean r4) {
        r3.thirdPartyCookiesEnabled_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(gn3 r3, boolean r4) {
        r3.wasLastSignalUsed_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = en3.f3968a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        gn3 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0007\u0003\u0007\u0004\u0007", new Object[]{"retryNumber_", "wasLastSignalUsed_", "thirdPartyCookiesEnabled_", "cacheHit_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(gn3.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new fn3();
    L23:
        return new gn3();
    }

    public static fn3 v() {
        return (fn3) DEFAULT_INSTANCE.h();
    }
}
