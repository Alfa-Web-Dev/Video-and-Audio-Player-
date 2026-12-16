package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class mn3 extends z11 implements h02 {
    private static final mn3 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10405c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10406d = 2;
    private boolean automaticRefresh_;
    private boolean staleResultAllowed_;

    static {
        mn3 r3 = new mn3();
        DEFAULT_INSTANCE = r3;
        z11.a(mn3.class, r3);
    }

    public mn3() {
    }

    static /* bridge */ /* synthetic */ mn3 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(mn3 r3, boolean r4) {
        r3.automaticRefresh_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(mn3 r3, boolean r4) {
        r3.staleResultAllowed_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = kn3.f8776a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        mn3 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0007", new Object[]{"automaticRefresh_", "staleResultAllowed_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(mn3.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ln3();
    L23:
        return new mn3();
    }

    public static ln3 v() {
        return (ln3) DEFAULT_INSTANCE.h();
    }
}
