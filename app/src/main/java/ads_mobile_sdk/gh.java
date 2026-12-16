package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class gh extends z11 implements h02 {
    private static final gh DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5564c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5565d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5566e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5567f = 4;
    private int bitField0_;
    private int frontCamera_;
    private int frontFlash_;
    private int rearCamera_;
    private int rearFlash_;

    static {
        gh r3 = new gh();
        DEFAULT_INSTANCE = r3;
        z11.a(gh.class, r3);
    }

    public gh() {
        this.frontCamera_ = 1000;
        this.rearCamera_ = 1000;
        this.frontFlash_ = 1000;
        this.rearFlash_ = 1000;
    }

    static /* bridge */ /* synthetic */ gh X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r10, Object r11, Object r12) {
        int r13 = tg.f15321a[r10.ordinal()];
        if (r13 == 1) goto L23;
        if (r13 == 2) goto L21;
        if (r13 != 3) goto L9;
        ni r3 = ni.f10816a;
        gh r14 = DEFAULT_INSTANCE;
        return z11.a(r14, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003", new Object[]{"bitField0_", "frontCamera_", r3, "rearCamera_", r3, "frontFlash_", r3, "rearFlash_", r3});
    L9:
        if (r13 == 4) goto L17;
        if (r13 == 5) goto L15;
        return null;
    L15:
        return z11.b(gh.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new fh();
    L23:
        return new gh();
    }
}
