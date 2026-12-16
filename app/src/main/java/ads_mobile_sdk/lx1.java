package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class lx1 extends z11 implements h02 {
    private static final lx1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9816c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9817d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9818e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f9819f = 4;
    private rk1.f<lx1> andNodes_;
    private int bitField0_;
    private cy1 matchNode_;
    private lx1 notNode_;
    private rk1.f<lx1> orNodes_;

    static {
        lx1 r3 = new lx1();
        DEFAULT_INSTANCE = r3;
        z11.a(lx1.class, r3);
    }

    public lx1() {
        this.andNodes_ = z11.k();
        this.orNodes_ = z11.k();
    }

    static /* bridge */ /* synthetic */ lx1 X() {
        return DEFAULT_INSTANCE;
    }

    public static lx1 w() {
        return DEFAULT_INSTANCE;
    }

    public final boolean A() {
        if ((this.bitField0_ & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean B() {
        if ((this.bitField0_ & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r8, Object r9, Object r10) {
        int r11 = jx1.f8191a[r8.ordinal()];
        if (r11 == 1) goto L23;
        if (r11 == 2) goto L21;
        if (r11 != 3) goto L9;
        lx1 r12 = DEFAULT_INSTANCE;
        return z11.a(r12, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "andNodes_", lx1.class, "orNodes_", lx1.class, "notNode_", "matchNode_"});
    L9:
        if (r11 == 4) goto L17;
        if (r11 == 5) goto L15;
        return null;
    L15:
        return z11.b(lx1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new kx1();
    L23:
        return new lx1();
    }

    public final rk1.f v() {
        return this.andNodes_;
    }

    public final cy1 x() {
        cy1 r3 = this.matchNode_;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return cy1.x();
    }

    public final lx1 y() {
        lx1 r3 = this.notNode_;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return DEFAULT_INSTANCE;
    }

    public final rk1.f z() {
        return this.orNodes_;
    }
}
