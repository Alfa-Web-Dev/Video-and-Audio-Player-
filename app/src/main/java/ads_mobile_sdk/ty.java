package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ty extends z11 implements h02 {
    private static final ty DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15689c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15690d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15691e = 3;
    private int binaryName_;
    private int selectedExperimentIdsMemoizedSerializedSize;
    private rk1.c selectedExperimentIds_;
    private String versionNumber_;

    static {
        ty r3 = new ty();
        DEFAULT_INSTANCE = r3;
        z11.a(ty.class, r3);
    }

    public ty() {
        this.selectedExperimentIdsMemoizedSerializedSize = -1;
        this.versionNumber_ = "";
        this.selectedExperimentIds_ = z11.i();
    }

    static /* bridge */ /* synthetic */ ty X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ void v(ty r3, int r4) {
        r3.binaryName_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = qy.f13406a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ty r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003'", new Object[]{"binaryName_", "versionNumber_", "selectedExperimentIds_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ty.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new sy();
    L23:
        return new ty();
    }

    public static sy v() {
        return (sy) DEFAULT_INSTANCE.h();
    }
}
