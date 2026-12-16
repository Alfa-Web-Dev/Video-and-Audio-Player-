package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class h31 extends z11 implements h02 {
    private static final h31 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5948c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5949d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5950e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5951f = 3;
    private String conduitTraceKey_;
    private String stacktrace_;
    private int status_;
    private String topException_;

    static {
        h31 r3 = new h31();
        DEFAULT_INSTANCE = r3;
        z11.a(h31.class, r3);
    }

    public h31() {
        this.stacktrace_ = "";
        this.topException_ = "";
        this.conduitTraceKey_ = "";
    }

    static /* bridge */ /* synthetic */ h31 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = c31.f1708a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        h31 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"status_", "stacktrace_", "conduitTraceKey_", "topException_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(h31.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new g31();
    L23:
        return new h31();
    }
}
