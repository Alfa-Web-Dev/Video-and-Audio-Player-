package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class fq2 extends z11 implements h02 {
    private static final fq2 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4958c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4959d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f4960e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4961f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f4962g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f4963h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f4964i = 7;
    private int autoRefreshCount_;
    private int bitField0_;
    private boolean cacheHit_;
    private int cacheMissReason_;
    private boolean isFromPreviousSession_;
    private int numAdsInCachedResponse_;
    private int numRequestedAds_;
    private long timeInCacheMs_;

    static {
        fq2 r3 = new fq2();
        DEFAULT_INSTANCE = r3;
        z11.a(fq2.class, r3);
    }

    public fq2() {
    }

    static /* bridge */ /* synthetic */ void A(fq2 r3, boolean r4) {
        r3.isFromPreviousSession_ = r4;
    }

    static /* bridge */ /* synthetic */ void B(fq2 r3, int r4) {
        r3.numAdsInCachedResponse_ = r4;
    }

    static /* bridge */ /* synthetic */ void C(fq2 r3, int r4) {
        r3.numRequestedAds_ = r4;
    }

    static /* bridge */ /* synthetic */ void D(fq2 r3, long r4) {
        r3.timeInCacheMs_ = r4;
    }

    static /* bridge */ /* synthetic */ fq2 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(fq2 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(fq2 r3, int r4) {
        r3.autoRefreshCount_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(fq2 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(fq2 r3, boolean r4) {
        r3.cacheHit_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(fq2 r3, int r4) {
        r3.cacheMissReason_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r9, Object r10, Object r11) {
        int r12 = cq2.f2275a[r9.ordinal()];
        if (r12 == 1) goto L23;
        if (r12 == 2) goto L21;
        if (r12 != 3) goto L9;
        fq2 r13 = DEFAULT_INSTANCE;
        return z11.a(r13, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004င\u0003\u0005င\u0004\u0006ဂ\u0005\u0007င\u0006", new Object[]{"bitField0_", "cacheHit_", "isFromPreviousSession_", "cacheMissReason_", "numRequestedAds_", "numAdsInCachedResponse_", "timeInCacheMs_", "autoRefreshCount_"});
    L9:
        if (r12 == 4) goto L17;
        if (r12 == 5) goto L15;
        return null;
    L15:
        return z11.b(fq2.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new dq2();
    L23:
        return new fq2();
    }

    public static dq2 v() {
        return (dq2) DEFAULT_INSTANCE.h();
    }
}
