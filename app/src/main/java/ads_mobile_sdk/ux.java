package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ux extends z11 implements h02 {
    private static final ux DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f16360c = 1;
    private int bitField0_;
    private sx increment_;

    static {
        ux r3 = new ux();
        DEFAULT_INSTANCE = r3;
        z11.a(ux.class, r3);
    }

    public ux() {
    }

    static /* bridge */ /* synthetic */ ux X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = kx.f8967a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ux r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "increment_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ux.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new tx();
    L23:
        return new ux();
    }
}
