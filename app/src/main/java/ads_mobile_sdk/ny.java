package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ny extends z11 implements h02 {
    private static final ny DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11279c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11280d = 2;
    private int bitField0_;
    private rk1.f<ly> plugins_;
    private String releaseVersion_;

    static {
        ny r3 = new ny();
        DEFAULT_INSTANCE = r3;
        z11.a(ny.class, r3);
    }

    public ny() {
        this.releaseVersion_ = "";
        this.plugins_ = z11.k();
    }

    static /* bridge */ /* synthetic */ ny X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = kx.f8967a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ny r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"bitField0_", "releaseVersion_", "plugins_", ly.class});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ny.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new my();
    L23:
        return new ny();
    }
}
