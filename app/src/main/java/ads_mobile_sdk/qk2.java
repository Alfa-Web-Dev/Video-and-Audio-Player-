package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class qk2 extends z11 implements h02 {
    private static final qk2 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13127c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13128d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f13129e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f13130f = 4;
    private int bitField0_;
    private long expirationTimestampMs_;
    private long generationTimestampMs_;
    private ev signature_;
    private s74 vmId_;

    static {
        qk2 r3 = new qk2();
        DEFAULT_INSTANCE = r3;
        z11.a(qk2.class, r3);
    }

    public qk2() {
        this.signature_ = ev.f4099b;
    }

    static /* bridge */ /* synthetic */ qk2 X() {
        return DEFAULT_INSTANCE;
    }

    public static qk2 v() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = ok2.f11738a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        qk2 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"bitField0_", "vmId_", "signature_", "generationTimestampMs_", "expirationTimestampMs_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(qk2.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new pk2();
    L23:
        return new qk2();
    }

    public final long w() {
        return this.expirationTimestampMs_;
    }

    public final ev x() {
        return this.signature_;
    }

    public final s74 y() {
        s74 r3 = this.vmId_;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return s74.v();
    }
}
