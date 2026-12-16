package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class dk1 extends z11 implements h02 {
    private static final dk1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2907c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f2908d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2909e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f2910f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f2911g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f2912h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f2913i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f2914j = 8;
    private boolean googlePlayInstant_;
    private long installBeginTimestampSeconds_;
    private long installBeginTimestampServerSeconds_;
    private int installReferrerErrorCode_;
    private String installReferrer_;
    private String installVersion_;
    private long referrerClickTimestampSeconds_;
    private long referrerClickTimestampServerSeconds_;

    static {
        dk1 r3 = new dk1();
        DEFAULT_INSTANCE = r3;
        z11.a(dk1.class, r3);
    }

    public dk1() {
        this.installReferrer_ = "";
        this.installVersion_ = "";
    }

    static /* bridge */ /* synthetic */ void A(dk1 r3, long r4) {
        r3.referrerClickTimestampServerSeconds_ = r4;
    }

    static /* bridge */ /* synthetic */ dk1 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(dk1 r3, boolean r4) {
        r3.googlePlayInstant_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(dk1 r3, long r4) {
        r3.installBeginTimestampSeconds_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(dk1 r3, long r4) {
        r3.installBeginTimestampServerSeconds_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(dk1 r3, int r4) {
        r3.installReferrerErrorCode_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(dk1 r3, long r4) {
        r3.referrerClickTimestampSeconds_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r9, Object r10, Object r11) {
        int r12 = ak1.f566a[r9.ordinal()];
        if (r12 == 1) goto L23;
        if (r12 == 2) goto L21;
        if (r12 != 3) goto L9;
        dk1 r13 = DEFAULT_INSTANCE;
        return z11.a(r13, "\u0004\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\u0007\u0005\u0002\u0006\u0002\u0007Ȉ\b\f", new Object[]{"installReferrer_", "referrerClickTimestampSeconds_", "installBeginTimestampSeconds_", "googlePlayInstant_", "referrerClickTimestampServerSeconds_", "installBeginTimestampServerSeconds_", "installVersion_", "installReferrerErrorCode_"});
    L9:
        if (r12 == 4) goto L17;
        if (r12 == 5) goto L15;
        return null;
    L15:
        return z11.b(dk1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new bk1();
    L23:
        return new dk1();
    }

    public final void b(String r3) {
        this.installReferrer_ = r3;
    }

    public final void c(String r3) {
        this.installVersion_ = r3;
    }

    public static bk1 v() {
        return (bk1) DEFAULT_INSTANCE.h();
    }
}
