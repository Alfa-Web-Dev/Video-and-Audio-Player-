package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ij extends z11 implements h02 {
    private static final ij DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7072c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7073d = 2;
    private int eventType_;
    private long timestampMs_;

    static {
        ij r3 = new ij();
        DEFAULT_INSTANCE = r3;
        z11.a(ij.class, r3);
    }

    public ij() {
    }

    static /* bridge */ /* synthetic */ ij X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(ij r3, int r4) {
        r3.eventType_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(ij r3, long r4) {
        r3.timestampMs_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = fj.f4720a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ij r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0002", new Object[]{"eventType_", "timestampMs_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ij.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new gj();
    L23:
        return new ij();
    }

    public static gj v() {
        return (gj) DEFAULT_INSTANCE.h();
    }
}
