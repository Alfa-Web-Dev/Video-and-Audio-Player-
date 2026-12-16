package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class kc0 extends z11 implements h02 {
    private static final kc0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8509c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8510d = 2;
    private int bitField0_;
    private String regionCode_;
    private ev userId_;

    static {
        kc0 r3 = new kc0();
        DEFAULT_INSTANCE = r3;
        z11.a(kc0.class, r3);
    }

    public kc0() {
        this.regionCode_ = "";
        this.userId_ = ev.f4099b;
    }

    static /* bridge */ /* synthetic */ kc0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = p90.f12204a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        kc0 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001", new Object[]{"bitField0_", "regionCode_", "userId_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(kc0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new jc0();
    L23:
        return new kc0();
    }
}
