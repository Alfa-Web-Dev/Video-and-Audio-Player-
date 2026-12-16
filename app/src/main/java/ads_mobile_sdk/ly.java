package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ly extends z11 implements h02 {
    private static final ly DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9838c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9839d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9840e = 3;
    private int bitField0_;
    private int pluginIndex_;
    private String pluginName_;
    private int pluginState_;

    static {
        ly r3 = new ly();
        DEFAULT_INSTANCE = r3;
        z11.a(ly.class, r3);
    }

    public ly() {
        this.pluginName_ = "";
    }

    static /* bridge */ /* synthetic */ ly X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = kx.f8967a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        Object[] r7 = {"bitField0_", "pluginName_", "pluginState_", oy.f11954a, "pluginIndex_"};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003င\u0002", r7);
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ly.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ky();
    L23:
        return new ly();
    }
}
