package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ef2 extends z11 implements h02 {
    private static final ef2 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3680c = 1;
    private boolean deviceOnline_;

    static {
        ef2 r3 = new ef2();
        DEFAULT_INSTANCE = r3;
        z11.a(ef2.class, r3);
    }

    public ef2() {
    }

    static /* bridge */ /* synthetic */ ef2 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(ef2 r3, boolean r4) {
        r3.deviceOnline_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = cf2.f1968a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ef2 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"deviceOnline_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ef2.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new df2();
    L23:
        return new ef2();
    }

    public static df2 v() {
        return (df2) DEFAULT_INSTANCE.h();
    }
}
