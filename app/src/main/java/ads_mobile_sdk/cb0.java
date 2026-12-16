package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class cb0 extends z11 implements h02 {
    private static final cb0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1875c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1876d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1877e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1878f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f1879g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1880h = 6;
    private int bitField0_;
    private ev body_;
    private ev bodydigest_;
    private int bodylength_;
    private bb0 firstline_;
    private rk1.f<ua0> headers_;
    private byte memoizedIsInitialized;
    private ev remoteIp_;

    static {
        cb0 r3 = new cb0();
        DEFAULT_INSTANCE = r3;
        z11.a(cb0.class, r3);
    }

    public cb0() {
        this.memoizedIsInitialized = 2;
        this.headers_ = z11.k();
        ev r3 = ev.f4099b;
        this.body_ = r3;
        this.bodydigest_ = r3;
        this.remoteIp_ = r3;
    }

    static /* bridge */ /* synthetic */ cb0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r9, Object r10, Object r11) {
        switch(p90.f12204a[r9.ordinal()]) {
            case 1: goto L21;
            case 2: goto L19;
            case 3: goto L16;
            case 4: goto L15;
            case 5: goto L13;
            case 6: goto L11;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        return null;
    L5:
        if (r10 != null) goto L7;
        int r12 = 0;
    L8:
        this.memoizedIsInitialized = (byte) r12;
        return null;
    L7:
        r12 = 1;
        goto L8
    L16:
        cb0 r13 = DEFAULT_INSTANCE;
        return z11.a(r13, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"bitField0_", "firstline_", "headers_", ua0.class, "body_", "bodydigest_", "bodylength_", "remoteIp_"});
    L11:
        return Byte.valueOf(this.memoizedIsInitialized);
    L13:
        return z11.b(cb0.class);
    L15:
        return DEFAULT_INSTANCE;
    L19:
        return new za0();
    L21:
        return new cb0();
    }
}
