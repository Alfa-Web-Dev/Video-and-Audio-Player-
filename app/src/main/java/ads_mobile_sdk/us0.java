package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class us0 extends z11 implements h02 {
    private static final us0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f16275c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f16276d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f16277e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f16278f = 3;
    private int bitField0_;
    private String clearBlobJs_;
    private ev clearBlob_;
    private rk1.f<ev> encryptedBlob_;
    private boolean usersMatch_;

    static {
        us0 r3 = new us0();
        DEFAULT_INSTANCE = r3;
        z11.a(us0.class, r3);
    }

    public us0() {
        this.clearBlob_ = ev.f4099b;
        this.clearBlobJs_ = "";
        this.encryptedBlob_ = z11.k();
    }

    static /* bridge */ /* synthetic */ us0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = ss0.f14760a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        us0 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ည\u0000\u0002\u001c\u0003ဇ\u0002\u0004ဈ\u0001", new Object[]{"bitField0_", "clearBlob_", "encryptedBlob_", "usersMatch_", "clearBlobJs_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(us0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ts0();
    L23:
        return new us0();
    }
}
