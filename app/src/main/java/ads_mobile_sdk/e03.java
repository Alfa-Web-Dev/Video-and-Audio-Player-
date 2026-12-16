package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e03 extends z11 implements h02 {
    private static final e03 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3341c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3342d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f3343e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f3344f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f3345g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f3346h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f3347i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f3348j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f3349k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f3350l = 10;
    private long appStartProgramUpdateDelayMs_;
    private int bitField0_;
    private boolean enableRetryDownload_;
    private long maxRetryCount_;
    private long minUpdateIntervalMs_;
    private long programAlmostExpiredMs_;
    private String programRequestUrl_;
    private boolean reinitializeAfterUpdate_;
    private long retryBaseIntervalMs_;
    private boolean updateBeforeInitialization_;
    private boolean updateOnInitializationOnly_;

    static {
        e03 r3 = new e03();
        DEFAULT_INSTANCE = r3;
        z11.a(e03.class, r3);
    }

    public e03() {
        this.updateOnInitializationOnly_ = true;
        this.minUpdateIntervalMs_ = 600000;
        this.programAlmostExpiredMs_ = 3600000;
        this.programRequestUrl_ = "https://pagead2.googlesyndication.com/mads/asp";
        this.maxRetryCount_ = 5;
        this.retryBaseIntervalMs_ = 60000;
    }

    static /* bridge */ /* synthetic */ void A(e03 r3, long r4) {
        r3.programAlmostExpiredMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void B(e03 r3, long r4) {
        r3.retryBaseIntervalMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void C(e03 r3, boolean r4) {
        r3.updateBeforeInitialization_ = r4;
    }

    public static d03 D() {
        return (d03) DEFAULT_INSTANCE.h();
    }

    static /* bridge */ /* synthetic */ e03 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(e03 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(e03 r3, long r4) {
        r3.appStartProgramUpdateDelayMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(e03 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(e03 r3, boolean r4) {
        r3.enableRetryDownload_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(e03 r3, long r4) {
        r3.maxRetryCount_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r12, Object r13, Object r14) {
        int r15 = c03.f1628a[r12.ordinal()];
        if (r15 == 1) goto L23;
        if (r15 == 2) goto L21;
        if (r15 != 3) goto L9;
        e03 r16 = DEFAULT_INSTANCE;
        return z11.a(r16, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဈ\u0005\u0007ဂ\u0006\bဇ\u0007\tဂ\b\nဂ\t", new Object[]{"bitField0_", "updateOnInitializationOnly_", "reinitializeAfterUpdate_", "updateBeforeInitialization_", "minUpdateIntervalMs_", "programAlmostExpiredMs_", "programRequestUrl_", "appStartProgramUpdateDelayMs_", "enableRetryDownload_", "maxRetryCount_", "retryBaseIntervalMs_"});
    L9:
        if (r15 == 4) goto L17;
        if (r15 == 5) goto L15;
        return null;
    L15:
        return z11.b(e03.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new d03();
    L23:
        return new e03();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 32;
        this.programRequestUrl_ = r3;
    }

    public static e03 w() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.programRequestUrl_;
    }

    public final long B() {
        return this.retryBaseIntervalMs_;
    }

    public final boolean C() {
        return this.updateBeforeInitialization_;
    }

    public final long v() {
        return this.appStartProgramUpdateDelayMs_;
    }

    public final boolean x() {
        return this.enableRetryDownload_;
    }

    public final long y() {
        return this.maxRetryCount_;
    }

    public final long z() {
        return this.programAlmostExpiredMs_;
    }
}
