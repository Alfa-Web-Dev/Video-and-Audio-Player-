package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class e31 extends z11 implements h02 {
    private static final e31 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3383c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3384d = 2;
    private int count_;
    private int format_;

    static {
        e31 r3 = new e31();
        DEFAULT_INSTANCE = r3;
        z11.a(e31.class, r3);
    }

    public e31() {
    }

    static /* bridge */ /* synthetic */ e31 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(e31 r3, int r4) {
        r3.count_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(e31 r3, int r4) {
        r3.format_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = c31.f1708a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        e31 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0004", new Object[]{"format_", "count_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(e31.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new d31();
    L23:
        return new e31();
    }

    public static d31 v() {
        return (d31) DEFAULT_INSTANCE.h();
    }
}
