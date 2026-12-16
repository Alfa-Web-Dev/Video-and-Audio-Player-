package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class rc0 extends z11 implements h02 {
    private static final rc0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13623c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13624d = 2;
    private int bitField0_;
    private String name_;
    private String value_;

    static {
        rc0 r3 = new rc0();
        DEFAULT_INSTANCE = r3;
        z11.a(rc0.class, r3);
    }

    public rc0() {
        this.name_ = "";
        this.value_ = "";
    }

    static /* bridge */ /* synthetic */ rc0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = p90.f12204a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        rc0 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"bitField0_", "name_", "value_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(rc0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new qc0();
    L23:
        return new rc0();
    }
}
