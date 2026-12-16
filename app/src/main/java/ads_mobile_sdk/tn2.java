package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class tn2 extends z11 implements h02 {
    private static final tn2 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15539c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15540d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15541e = 3;
    private int bitField0_;
    private int clearReason_;
    private int fillDisabledReason_;
    private int numAdsCleared_;

    static {
        tn2 r3 = new tn2();
        DEFAULT_INSTANCE = r3;
        z11.a(tn2.class, r3);
    }

    public tn2() {
    }

    static /* bridge */ /* synthetic */ tn2 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(tn2 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(tn2 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(tn2 r3, int r4) {
        r3.clearReason_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(tn2 r3, int r4) {
        r3.fillDisabledReason_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(tn2 r3, int r4) {
        r3.numAdsCleared_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = pn2.f12493a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        tn2 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002င\u0001\u0003ဌ\u0002", new Object[]{"bitField0_", "clearReason_", "numAdsCleared_", "fillDisabledReason_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(tn2.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new qn2();
    L23:
        return new tn2();
    }

    public static qn2 v() {
        return (qn2) DEFAULT_INSTANCE.h();
    }
}
