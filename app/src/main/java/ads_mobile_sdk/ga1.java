package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ga1 extends z11 implements h02 {
    private static final ga1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5435c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5436d = 2;
    private int action_;
    private String message_;

    static {
        ga1 r3 = new ga1();
        DEFAULT_INSTANCE = r3;
        z11.a(ga1.class, r3);
    }

    public ga1() {
        this.message_ = "";
    }

    static /* bridge */ /* synthetic */ ga1 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(ga1 r3, int r4) {
        r3.action_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = da1.f2663a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ga1 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"action_", "message_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ga1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ea1();
    L23:
        return new ga1();
    }

    public final void b(String r3) {
        this.message_ = r3;
    }

    public static ea1 v() {
        return (ea1) DEFAULT_INSTANCE.h();
    }
}
