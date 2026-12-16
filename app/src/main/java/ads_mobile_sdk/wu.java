package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class wu extends z11 implements h02 {
    private static final wu DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f17886c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f17887d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f17888e = 3;
    private int bitField0_;
    private long major_;
    private long micro_;
    private long minor_;

    static {
        wu r3 = new wu();
        DEFAULT_INSTANCE = r3;
        z11.a(wu.class, r3);
    }

    public wu() {
    }

    static /* bridge */ /* synthetic */ wu X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(wu r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(wu r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(wu r3, long r4) {
        r3.major_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(wu r3, long r4) {
        r3.micro_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(wu r3, long r4) {
        r3.minor_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = hu.f6582a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        wu r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဃ\u0000\u0002ဃ\u0001\u0003ဃ\u0002", new Object[]{"bitField0_", "major_", "minor_", "micro_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(wu.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new vu();
    L23:
        return new wu();
    }

    public static vu v() {
        return (vu) DEFAULT_INSTANCE.h();
    }
}
