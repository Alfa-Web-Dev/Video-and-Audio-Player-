package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class v74 extends z11 implements h02 {
    private static final v74 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f16526c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f16527d = 2;
    private String apiName_;
    private int bitField0_;
    private rk1.c compatibleSdks_;

    static {
        v74 r3 = new v74();
        DEFAULT_INSTANCE = r3;
        z11.a(v74.class, r3);
    }

    public v74() {
        this.apiName_ = "";
        this.compatibleSdks_ = z11.i();
    }

    static /* bridge */ /* synthetic */ v74 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = t74.f15184a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        v74 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u0016", new Object[]{"bitField0_", "apiName_", "compatibleSdks_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(v74.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new u74();
    L23:
        return new v74();
    }
}
