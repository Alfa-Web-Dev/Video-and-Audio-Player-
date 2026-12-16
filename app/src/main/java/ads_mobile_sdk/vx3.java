package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class vx3 extends z11 implements h02 {
    private static final vx3 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f17165c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f17166d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f17167e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f17168f = 4;
    private int requiredScreenHoldSec_;
    private int settleCount_;
    private boolean settleEndDueToAppBackground_;
    private int videoAutoplayStartTime_;

    static {
        vx3 r3 = new vx3();
        DEFAULT_INSTANCE = r3;
        z11.a(vx3.class, r3);
    }

    public vx3() {
    }

    static /* bridge */ /* synthetic */ vx3 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(vx3 r3, int r4) {
        r3.requiredScreenHoldSec_ = r4;
    }

    static /* bridge */ /* synthetic */ void w(vx3 r3, int r4) {
        r3.settleCount_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(vx3 r3, boolean r4) {
        r3.settleEndDueToAppBackground_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(vx3 r3, int r4) {
        r3.videoAutoplayStartTime_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = sx3.f14946a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        vx3 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\f\u0004\u0007", new Object[]{"settleCount_", "requiredScreenHoldSec_", "videoAutoplayStartTime_", "settleEndDueToAppBackground_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(vx3.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new tx3();
    L23:
        return new vx3();
    }

    public static tx3 v() {
        return (tx3) DEFAULT_INSTANCE.h();
    }
}
