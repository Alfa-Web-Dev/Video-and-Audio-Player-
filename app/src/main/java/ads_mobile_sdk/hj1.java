package ads_mobile_sdk;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hj1 extends z11 implements h02 {
    private static final hj1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6285c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6286d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6287e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6288f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f6289g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f6290h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f6291i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f6292j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f6293k = 9;
    private String debugAdUnitId_;
    private String deviceIdForDebugging_;
    private int gesture_;
    private boolean isGloballyAllowlisted_;
    private boolean isLinkedDevice_;
    private boolean isTestMode_;
    private long networkExtrasExpirationSecs_;
    private String networkExtras_;
    private String uiStorage_;

    static {
        hj1 r3 = new hj1();
        DEFAULT_INSTANCE = r3;
        z11.a(hj1.class, r3);
    }

    public hj1() {
        this.networkExtras_ = "";
        this.deviceIdForDebugging_ = "";
        this.debugAdUnitId_ = "";
        this.uiStorage_ = "";
    }

    public static gj1 F() {
        return (gj1) DEFAULT_INSTANCE.h();
    }

    static /* bridge */ /* synthetic */ hj1 X() {
        return DEFAULT_INSTANCE;
    }

    public static hj1 a(InputStream r3) {
        return (hj1) z11.a(DEFAULT_INSTANCE, r3);
    }

    static /* bridge */ /* synthetic */ void v(hj1 r3, int r4) {
        r3.gesture_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(hj1 r3, boolean r4) {
        r3.isGloballyAllowlisted_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(hj1 r3, boolean r4) {
        r3.isLinkedDevice_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(hj1 r3, boolean r4) {
        r3.isTestMode_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(hj1 r3, long r4) {
        r3.networkExtrasExpirationSecs_ = r4;
    }

    public final boolean A() {
        return this.isLinkedDevice_;
    }

    public final boolean B() {
        return this.isTestMode_;
    }

    public final String C() {
        return this.networkExtras_;
    }

    public final long D() {
        return this.networkExtrasExpirationSecs_;
    }

    public final String E() {
        return this.uiStorage_;
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.debugAdUnitId_ = r3;
    }

    public final void c(String r3) {
        Objects.requireNonNull(r3);
        this.deviceIdForDebugging_ = r3;
    }

    public final void d(String r3) {
        Objects.requireNonNull(r3);
        this.networkExtras_ = r3;
    }

    public final void e(String r3) {
        Objects.requireNonNull(r3);
        this.uiStorage_ = r3;
    }

    public static hj1 w() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r10, Object r11, Object r12) {
        int r13 = fj1.f4794a[r10.ordinal()];
        if (r13 == 1) goto L23;
        if (r13 == 2) goto L21;
        if (r13 != 3) goto L9;
        hj1 r14 = DEFAULT_INSTANCE;
        return z11.a(r14, "\u0004\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\f\u0004Ȉ\u0005\u0002\u0006Ȉ\u0007Ȉ\bȈ\t\u0007", new Object[]{"isTestMode_", "isLinkedDevice_", "gesture_", "networkExtras_", "networkExtrasExpirationSecs_", "deviceIdForDebugging_", "debugAdUnitId_", "uiStorage_", "isGloballyAllowlisted_"});
    L9:
        if (r13 == 4) goto L17;
        if (r13 == 5) goto L15;
        return null;
    L15:
        return z11.b(hj1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new gj1();
    L23:
        return new hj1();
    }

    public final String v() {
        return this.debugAdUnitId_;
    }

    public final String x() {
        return this.deviceIdForDebugging_;
    }

    public final og1 y() {
        int r3 = this.gesture_;
        if (r3 != 0) goto L5;
        og1 r4 = og1.f11614b;
    L12:
        if (r4 == null) goto L14;
        return r4;
    L14:
        return og1.f11617e;
    L5:
        if (r3 != 1) goto L7;
        r4 = og1.f11615c;
        goto L12
    L7:
        if (r3 == 2) goto L9;
        r4 = null;
        goto L12
    L9:
        r4 = og1.f11616d;
        goto L12
    }

    public final boolean z() {
        return this.isGloballyAllowlisted_;
    }
}
