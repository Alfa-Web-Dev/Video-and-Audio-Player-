package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ci3 extends z11 implements h02 {
    private static final ci3 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2130c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f2131d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2132e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f2133f = 4;
    private int evictionReason_;
    private String requestAgent_;
    private String requestId_;
    private int scarRequestType_;

    static {
        ci3 r3 = new ci3();
        DEFAULT_INSTANCE = r3;
        z11.a(ci3.class, r3);
    }

    public ci3() {
        this.requestId_ = "";
        this.requestAgent_ = "";
    }

    static /* bridge */ /* synthetic */ ci3 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(ci3 r3, int r4) {
        r3.evictionReason_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(ci3 r3, int r4) {
        r3.scarRequestType_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = zh3.f19949a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ci3 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f\u0004Ȉ", new Object[]{"evictionReason_", "requestId_", "scarRequestType_", "requestAgent_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ci3.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ai3();
    L23:
        return new ci3();
    }

    public final void b(String r3) {
        this.requestAgent_ = r3;
    }

    public final void c(String r3) {
        this.requestId_ = r3;
    }

    public static ai3 v() {
        return (ai3) DEFAULT_INSTANCE.h();
    }
}
