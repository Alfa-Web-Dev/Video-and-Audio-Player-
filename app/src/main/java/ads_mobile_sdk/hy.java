package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class hy extends z11 implements h02 {
    private static final hy DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6639c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6640d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6641e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6642f = 4;
    private int bitField0_;
    private int densityDpi_;
    private int heightPixels_;
    private rk1.f<String> supportedAbi_;
    private int widthPixels_;

    static {
        hy r3 = new hy();
        DEFAULT_INSTANCE = r3;
        z11.a(hy.class, r3);
    }

    public hy() {
        this.supportedAbi_ = z11.k();
    }

    static /* bridge */ /* synthetic */ hy X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = kx.f8967a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        hy r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001a", new Object[]{"bitField0_", "densityDpi_", "widthPixels_", "heightPixels_", "supportedAbi_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(hy.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new gy();
    L23:
        return new hy();
    }
}
