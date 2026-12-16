package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class lw extends z11 implements h02 {
    private static final lw DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9770c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9771d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9772e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f9773f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f9774g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f9775h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f9776i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f9777j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f9778k = 9;
    private int numPreloadedAds_;
    private int numPreloaders_;
    private int preloaderFormat_;
    private boolean preloaderInFlight_;
    private int preloaderMaxBufferSize_;
    private int preloaderNumAdsAvailable_;
    private String preloaderPreloadId_;
    private int totalInflightAdLimit_;
    private int totalMaxBufferSize_;

    static {
        lw r3 = new lw();
        DEFAULT_INSTANCE = r3;
        z11.a(lw.class, r3);
    }

    public lw() {
        this.preloaderPreloadId_ = "";
    }

    static /* bridge */ /* synthetic */ void A(lw r3, int r4) {
        r3.preloaderNumAdsAvailable_ = r4;
    }

    static /* bridge */ /* synthetic */ void B(lw r3, int r4) {
        r3.totalInflightAdLimit_ = r4;
    }

    static /* bridge */ /* synthetic */ void C(lw r3, int r4) {
        r3.totalMaxBufferSize_ = r4;
    }

    static /* bridge */ /* synthetic */ lw X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(lw r3, int r4) {
        r3.numPreloadedAds_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(lw r3, int r4) {
        r3.numPreloaders_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(lw r3, int r4) {
        r3.preloaderFormat_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(lw r3, boolean r4) {
        r3.preloaderInFlight_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(lw r3, int r4) {
        r3.preloaderMaxBufferSize_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r10, Object r11, Object r12) {
        int r13 = jw.f8158a[r10.ordinal()];
        if (r13 == 1) goto L23;
        if (r13 == 2) goto L21;
        if (r13 != 3) goto L9;
        lw r14 = DEFAULT_INSTANCE;
        return z11.a(r14, "\u0004\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\f\u0005Ȉ\u0006\u0004\u0007\u0004\b\u0007\t\u0004", new Object[]{"totalInflightAdLimit_", "numPreloadedAds_", "numPreloaders_", "preloaderFormat_", "preloaderPreloadId_", "preloaderMaxBufferSize_", "preloaderNumAdsAvailable_", "preloaderInFlight_", "totalMaxBufferSize_"});
    L9:
        if (r13 == 4) goto L17;
        if (r13 == 5) goto L15;
        return null;
    L15:
        return z11.b(lw.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new kw();
    L23:
        return new lw();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.preloaderPreloadId_ = r3;
    }

    public static kw v() {
        return (kw) DEFAULT_INSTANCE.h();
    }
}
