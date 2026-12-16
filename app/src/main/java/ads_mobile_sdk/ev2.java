package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ev2 extends z11 implements h02 {
    private static final ev2 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4120c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4121d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f4122e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4123f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f4124g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f4125h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f4126i = 7;
    private boolean cacheHit_;
    private String evictedAdId_;
    private boolean isReordered_;
    private int maxBufferSize_;
    private int numPreloadedAds_;
    private String preloadId_;
    private boolean preloadInFlight_;

    static {
        ev2 r3 = new ev2();
        DEFAULT_INSTANCE = r3;
        z11.a(ev2.class, r3);
    }

    public ev2() {
        this.preloadId_ = "";
        this.evictedAdId_ = "";
    }

    static /* bridge */ /* synthetic */ ev2 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(ev2 r3, boolean r4) {
        r3.cacheHit_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(ev2 r3, boolean r4) {
        r3.isReordered_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(ev2 r3, int r4) {
        r3.maxBufferSize_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(ev2 r3, int r4) {
        r3.numPreloadedAds_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(ev2 r3, boolean r4) {
        r3.preloadInFlight_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r8, Object r9, Object r10) {
        int r11 = cv2.f2332a[r8.ordinal()];
        if (r11 == 1) goto L23;
        if (r11 == 2) goto L21;
        if (r11 != 3) goto L9;
        ev2 r12 = DEFAULT_INSTANCE;
        return z11.a(r12, "\u0004\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004\u0007\u0005Ȉ\u0006\u0007\u0007\u0007", new Object[]{"preloadId_", "maxBufferSize_", "numPreloadedAds_", "cacheHit_", "evictedAdId_", "preloadInFlight_", "isReordered_"});
    L9:
        if (r11 == 4) goto L17;
        if (r11 == 5) goto L15;
        return null;
    L15:
        return z11.b(ev2.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new dv2();
    L23:
        return new ev2();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.evictedAdId_ = r3;
    }

    public final void c(String r3) {
        Objects.requireNonNull(r3);
        this.preloadId_ = r3;
    }

    public static dv2 v() {
        return (dv2) DEFAULT_INSTANCE.h();
    }
}
