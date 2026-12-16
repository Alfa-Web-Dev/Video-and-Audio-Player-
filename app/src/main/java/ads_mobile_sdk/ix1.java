package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ix1 extends z11 implements h02 {
    private static final ix1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7419c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7420d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7421e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f7422f = 4;
    private int bitField0_;
    private long logBufferSize_;
    private long logIntervalMs_;
    private float logSampleRate_;
    private String remoteCaptureServiceUrl_;

    static {
        ix1 r3 = new ix1();
        DEFAULT_INSTANCE = r3;
        z11.a(ix1.class, r3);
    }

    public ix1() {
        this.remoteCaptureServiceUrl_ = "https://pagead2.googlesyndication.com/pagead/ping?e=2&f=1";
        this.logBufferSize_ = 1000;
        this.logIntervalMs_ = 60000;
    }

    public static hx1 A() {
        return (hx1) DEFAULT_INSTANCE.h();
    }

    static /* bridge */ /* synthetic */ ix1 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(ix1 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(ix1 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(ix1 r3, long r4) {
        r3.logBufferSize_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(ix1 r3, long r4) {
        r3.logIntervalMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(ix1 r3, float r4) {
        r3.logSampleRate_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = gx1.f5843a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ix1 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ခ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"bitField0_", "remoteCaptureServiceUrl_", "logSampleRate_", "logBufferSize_", "logIntervalMs_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ix1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new hx1();
    L23:
        return new ix1();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.bitField0_ |= 1;
        this.remoteCaptureServiceUrl_ = r3;
    }

    public static ix1 v() {
        return DEFAULT_INSTANCE;
    }

    public final long w() {
        return this.logBufferSize_;
    }

    public final long x() {
        return this.logIntervalMs_;
    }

    public final float y() {
        return this.logSampleRate_;
    }

    public final String z() {
        return this.remoteCaptureServiceUrl_;
    }
}
