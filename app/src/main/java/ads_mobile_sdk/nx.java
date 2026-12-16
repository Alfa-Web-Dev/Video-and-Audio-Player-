package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class nx extends z11 implements h02 {
    private static final nx DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11243c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11244d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f11245e = 3;
    private int bitField0_;
    private String downloadPath_;
    private boolean meteredAllowed_;
    private boolean roamingAllowed_;

    static {
        nx r3 = new nx();
        DEFAULT_INSTANCE = r3;
        z11.a(nx.class, r3);
    }

    public nx() {
        this.downloadPath_ = "";
    }

    static /* bridge */ /* synthetic */ nx X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = kx.f8967a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        nx r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002", new Object[]{"bitField0_", "downloadPath_", "meteredAllowed_", "roamingAllowed_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(nx.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new mx();
    L23:
        return new nx();
    }
}
