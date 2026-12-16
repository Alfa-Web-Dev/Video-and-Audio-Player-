package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class cy1 extends z11 implements h02 {
    private static final cy1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2382c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f2383d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2384e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f2385f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f2386g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f2387h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f2388i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f2389j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f2390k = 9;
    private int bitField0_;
    private int comparisonOperatorCase_;
    private Object comparisonOperator_;
    private boolean equalsTo_;
    private int matchValueCase_;
    private Object matchValue_;
    private rk1.f<String> path_;

    static {
        cy1 r3 = new cy1();
        DEFAULT_INSTANCE = r3;
        z11.a(cy1.class, r3);
    }

    public cy1() {
        this.matchValueCase_ = 0;
        this.comparisonOperatorCase_ = 0;
        this.path_ = z11.k();
    }

    static /* bridge */ /* synthetic */ cy1 X() {
        return DEFAULT_INSTANCE;
    }

    public static cy1 x() {
        return DEFAULT_INSTANCE;
    }

    public final rk1.f A() {
        return this.path_;
    }

    public final String B() {
        if (this.matchValueCase_ == 2) goto L5;
        return "";
    L5:
        return (String) this.matchValue_;
    }

    public final boolean C() {
        if (this.matchValueCase_ != 4) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean D() {
        if (this.comparisonOperatorCase_ != 8) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean E() {
        if (this.matchValueCase_ != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean F() {
        if (this.comparisonOperatorCase_ != 6) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean G() {
        if (this.comparisonOperatorCase_ != 7) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean H() {
        if (this.matchValueCase_ != 5) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean I() {
        if (this.matchValueCase_ != 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r9, Object r10, Object r11) {
        int r12 = ay1.f802a[r9.ordinal()];
        if (r12 == 1) goto L23;
        if (r12 == 2) goto L21;
        if (r12 != 3) goto L9;
        cy1 r13 = DEFAULT_INSTANCE;
        return z11.a(r13, "\u0004\t\u0002\u0001\u0001\t\t\u0000\u0001\u0000\u0001Ț\u0002Ȼ\u0000\u0003:\u0000\u0004<\u0000\u00053\u0000\u0006:\u0001\u0007:\u0001\b:\u0001\tဇ\u0000", new Object[]{"matchValue_", "matchValueCase_", "comparisonOperator_", "comparisonOperatorCase_", "bitField0_", "path_", cy1.class, "equalsTo_"});
    L9:
        if (r12 == 4) goto L17;
        if (r12 == 5) goto L15;
        return null;
    L15:
        return z11.b(cy1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new by1();
    L23:
        return new cy1();
    }

    public final cy1 v() {
        if (this.matchValueCase_ != 4) goto L7;
        return (cy1) this.matchValue_;
    L7:
        return DEFAULT_INSTANCE;
    }

    public final boolean w() {
        if (this.matchValueCase_ == 3) goto L5;
        return false;
    L5:
        return ((Boolean) this.matchValue_).booleanValue();
    }

    public final boolean y() {
        return this.equalsTo_;
    }

    public final double z() {
        if (this.matchValueCase_ == 5) goto L5;
        return 0.0d;
    L5:
        return ((Double) this.matchValue_).doubleValue();
    }
}
