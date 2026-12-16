package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class zh extends z11 implements h02 {
    private static final zh DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f19902c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f19903d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f19904e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f19905f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f19906g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f19907h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f19908i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f19909j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f19910k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f19911l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f19912m = 11;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f19913n = 12;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f19914o = 13;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f19915p = 14;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f19916q = 15;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f19917r = 16;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f19918s = 17;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f19919t = 18;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f19920u = 19;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f19921v = 20;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f19922w = 21;
    private long avgMoveTcd_;
    private long avgMoveTcp_;
    private int bitField0_;
    private int isPhysicalTouch_;
    private int obscured_;
    private long pathDistanceSignal_;
    private long source_;
    private long stkDepth_;
    private long tcd_;
    private long tcp_;
    private long tctMs_;
    private long tcxDownSignal_;
    private long tcxSignal_;
    private long tcxUpSignal_;
    private long tcyDownSignal_;
    private long tcySignal_;
    private long tcyUpSignal_;
    private long toolType_;
    private long viewDxSignal_;
    private long viewDySignal_;
    private long viewXSignal_;
    private long viewYSignal_;

    static {
        zh r3 = new zh();
        DEFAULT_INSTANCE = r3;
        z11.a(zh.class, r3);
    }

    public zh() {
        this.tcxSignal_ = -1;
        this.tcySignal_ = -1;
        this.tcd_ = -1;
        this.avgMoveTcd_ = -1;
        this.tcp_ = -1;
        this.avgMoveTcp_ = -1;
        this.obscured_ = 1000;
        this.tctMs_ = -1;
        this.toolType_ = -1;
        this.source_ = -1;
        this.isPhysicalTouch_ = 1000;
        this.stkDepth_ = -1;
        this.pathDistanceSignal_ = -1;
        this.viewXSignal_ = -1;
        this.viewYSignal_ = -1;
        this.tcxDownSignal_ = -1;
        this.tcyDownSignal_ = -1;
        this.tcxUpSignal_ = -1;
        this.tcyUpSignal_ = -1;
    }

    static /* bridge */ /* synthetic */ void A(zh r3, long r4) {
        r3.source_ = r4;
    }

    static /* bridge */ /* synthetic */ void B(zh r3, long r4) {
        r3.tcd_ = r4;
    }

    static /* bridge */ /* synthetic */ void C(zh r3, long r4) {
        r3.tcp_ = r4;
    }

    static /* bridge */ /* synthetic */ void D(zh r3, long r4) {
        r3.tctMs_ = r4;
    }

    static /* bridge */ /* synthetic */ void E(zh r3, long r4) {
        r3.tcxDownSignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void F(zh r3, long r4) {
        r3.tcxSignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void G(zh r3, long r4) {
        r3.tcyDownSignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void H(zh r3, long r4) {
        r3.tcySignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void I(zh r3, long r4) {
        r3.toolType_ = r4;
    }

    static /* bridge */ /* synthetic */ void J(zh r3, long r4) {
        r3.viewDxSignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void K(zh r3, long r4) {
        r3.viewDySignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void L(zh r3, long r4) {
        r3.viewXSignal_ = r4;
    }

    static /* bridge */ /* synthetic */ void M(zh r3, long r4) {
        r3.viewYSignal_ = r4;
    }

    static /* bridge */ /* synthetic */ zh X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(zh r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(zh r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(zh r3, int r4) {
        r3.isPhysicalTouch_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(zh r3, int r4) {
        r3.obscured_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(zh r3, long r4) {
        r3.pathDistanceSignal_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r26, Object r27, Object r28) {
        int r3 = tg.f15321a[r26.ordinal()];
        if (r3 == 1) goto L23;
        if (r3 == 2) goto L21;
        if (r3 != 3) goto L9;
        ni r9 = ni.f10816a;
        zh r4 = DEFAULT_INSTANCE;
        return z11.a(r4, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"bitField0_", "tcxSignal_", "tcySignal_", "tcd_", "avgMoveTcd_", "tcp_", "avgMoveTcp_", "obscured_", r9, "tctMs_", "toolType_", "source_", "isPhysicalTouch_", r9, "stkDepth_", "pathDistanceSignal_", "viewXSignal_", "viewYSignal_", "viewDxSignal_", "viewDySignal_", "tcxDownSignal_", "tcyDownSignal_", "tcxUpSignal_", "tcyUpSignal_"});
    L9:
        if (r3 == 4) goto L17;
        if (r3 == 5) goto L15;
        return null;
    L15:
        return z11.b(zh.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new yh();
    L23:
        return new zh();
    }

    public static yh v() {
        return (yh) DEFAULT_INSTANCE.h();
    }
}
