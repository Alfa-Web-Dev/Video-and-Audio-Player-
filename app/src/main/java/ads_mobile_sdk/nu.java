package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class nu extends z11 implements h02 {
    private static final nu DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11193c = 1;
    private int bitField0_;
    private int errorType_;

    static {
        nu r3 = new nu();
        DEFAULT_INSTANCE = r3;
        z11.a(nu.class, r3);
    }

    public nu() {
    }

    static /* bridge */ /* synthetic */ nu X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = hu.f6582a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        Object[] r7 = {"bitField0_", "errorType_", ju.f8120a};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", r7);
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(nu.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new mu();
    L23:
        return new nu();
    }
}
