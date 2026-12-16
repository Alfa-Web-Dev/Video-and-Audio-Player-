package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class bi extends z11 implements h02 {
    private static final bi DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1196c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1197d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1198e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1199f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f1200g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1201h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1202i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1203j = 8;
    private int bitField0_;
    private long displayDensity_;
    private long estimatedOccludedSurface_;
    private long minAlphaSignal_;
    private long percentAdOnScreen_;
    private long percentScreenCoveredByAd_;
    private long scaleFactor_;
    private long viewHeight_;
    private long viewWidth_;

    static {
        bi r3 = new bi();
        DEFAULT_INSTANCE = r3;
        z11.a(bi.class, r3);
    }

    public bi() {
        this.percentAdOnScreen_ = -1;
        this.percentScreenCoveredByAd_ = -1;
        this.minAlphaSignal_ = -1;
        this.viewHeight_ = -1;
        this.viewWidth_ = -1;
        this.displayDensity_ = -1;
        this.estimatedOccludedSurface_ = -1;
        this.scaleFactor_ = -1;
    }

    static /* bridge */ /* synthetic */ void A(bi r3, long r4) {
        r3.viewHeight_ = r4;
    }

    static /* bridge */ /* synthetic */ void B(bi r3, long r4) {
        r3.viewWidth_ = r4;
    }

    static /* bridge */ /* synthetic */ bi X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(bi r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(bi r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(bi r3, long r4) {
        r3.displayDensity_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(bi r3, long r4) {
        r3.minAlphaSignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(bi r3, long r4) {
        r3.percentAdOnScreen_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r10, Object r11, Object r12) {
        int r13 = tg.f15321a[r10.ordinal()];
        if (r13 == 1) goto L23;
        if (r13 == 2) goto L21;
        if (r13 != 3) goto L9;
        bi r14 = DEFAULT_INSTANCE;
        return z11.a(r14, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"bitField0_", "percentAdOnScreen_", "percentScreenCoveredByAd_", "minAlphaSignal_", "viewHeight_", "viewWidth_", "displayDensity_", "estimatedOccludedSurface_", "scaleFactor_"});
    L9:
        if (r13 == 4) goto L17;
        if (r13 == 5) goto L15;
        return null;
    L15:
        return z11.b(bi.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ai();
    L23:
        return new bi();
    }

    public static ai v() {
        return (ai) DEFAULT_INSTANCE.h();
    }
}
