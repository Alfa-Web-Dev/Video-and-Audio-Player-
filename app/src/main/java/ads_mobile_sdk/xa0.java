package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class xa0 extends z11 implements h02 {
    private static final xa0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18207c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f18208d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f18209e = 3;
    private int bitField0_;
    private ev uri_;
    private ev verb_;
    private ev version_;

    static {
        xa0 r3 = new xa0();
        DEFAULT_INSTANCE = r3;
        z11.a(xa0.class, r3);
    }

    public xa0() {
        ev r3 = ev.f4099b;
        this.verb_ = r3;
        this.uri_ = r3;
        this.version_ = r3;
    }

    static /* bridge */ /* synthetic */ xa0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = p90.f12204a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        xa0 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"bitField0_", "verb_", "uri_", "version_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(xa0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new wa0();
    L23:
        return new xa0();
    }
}
