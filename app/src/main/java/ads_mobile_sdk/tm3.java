package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class tm3 extends z11 implements h02 {
    private static final tm3 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15522c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15523d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15524e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f15525f = 4;
    private int valueCase_;
    private Object value_;

    static {
        tm3 r3 = new tm3();
        DEFAULT_INSTANCE = r3;
        z11.a(tm3.class, r3);
    }

    public tm3() {
        this.valueCase_ = 0;
    }

    static /* bridge */ /* synthetic */ tm3 X() {
        return DEFAULT_INSTANCE;
    }

    public static tm3 w() {
        return DEFAULT_INSTANCE;
    }

    public final boolean A() {
        if (this.valueCase_ != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean B() {
        if (this.valueCase_ != 4) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean C() {
        if (this.valueCase_ != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean D() {
        if (this.valueCase_ != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = rm3.f13887a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        tm3 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȼ\u0000\u0002:\u0000\u00035\u0000\u00043\u0000", new Object[]{"value_", "valueCase_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(tm3.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new sm3();
    L23:
        return new tm3();
    }

    public final boolean v() {
        if (this.valueCase_ == 2) goto L5;
        return false;
    L5:
        return ((Boolean) this.value_).booleanValue();
    }

    public final double x() {
        if (this.valueCase_ == 4) goto L5;
        return 0.0d;
    L5:
        return ((Double) this.value_).doubleValue();
    }

    public final long y() {
        if (this.valueCase_ == 3) goto L5;
        return 0;
    L5:
        return ((Long) this.value_).longValue();
    }

    public final String z() {
        if (this.valueCase_ == 1) goto L5;
        return "";
    L5:
        return (String) this.value_;
    }
}
