package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class u72 extends z11 implements h02 {
    private static final u72 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15873c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15874d = 2;
    private int bitField0_;
    private int sccgDir_;
    private boolean sccgTap_;

    static {
        u72 r3 = new u72();
        DEFAULT_INSTANCE = r3;
        z11.a(u72.class, r3);
    }

    public u72() {
    }

    static /* bridge */ /* synthetic */ u72 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(u72 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(u72 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(u72 r3, int r4) {
        r3.sccgDir_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(u72 r3, boolean r4) {
        r3.sccgTap_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = q72.f12893a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        u72 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001", new Object[]{"bitField0_", "sccgDir_", "sccgTap_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(u72.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new t72();
    L23:
        return new u72();
    }

    public static t72 v() {
        return (t72) DEFAULT_INSTANCE.h();
    }
}
