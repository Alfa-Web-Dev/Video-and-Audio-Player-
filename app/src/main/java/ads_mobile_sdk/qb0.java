package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class qb0 extends z11 implements h02 {
    private static final qb0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12951c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12952d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f12953e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f12954f = 4;
    private int bitField0_;
    private ev imageDigest_;
    private ev image_;
    private String mimeType_;
    private int type_;

    static {
        qb0 r3 = new qb0();
        DEFAULT_INSTANCE = r3;
        z11.a(qb0.class, r3);
    }

    public qb0() {
        this.mimeType_ = "";
        ev r3 = ev.f4099b;
        this.image_ = r3;
        this.imageDigest_ = r3;
    }

    static /* bridge */ /* synthetic */ qb0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r7, Object r8, Object r9) {
        int r10 = p90.f12204a[r7.ordinal()];
        if (r10 == 1) goto L23;
        if (r10 == 2) goto L21;
        if (r10 != 3) goto L9;
        Object[] r11 = {"bitField0_", "type_", ob0.f11530a, "mimeType_", "image_", "imageDigest_"};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", r11);
    L9:
        if (r10 == 4) goto L17;
        if (r10 == 5) goto L15;
        return null;
    L15:
        return z11.b(qb0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new nb0();
    L23:
        return new qb0();
    }
}
