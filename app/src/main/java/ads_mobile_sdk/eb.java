package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class eb extends z11 implements h02 {
    private static final eb DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3578c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3579d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f3580e = 3;
    private int binaryName_;
    private int bitField0_;
    private int selectedExperimentIdsMemoizedSerializedSize;
    private rk1.c selectedExperimentIds_;
    private String versionNumber_;

    static {
        eb r3 = new eb();
        DEFAULT_INSTANCE = r3;
        z11.a(eb.class, r3);
    }

    public eb() {
        this.selectedExperimentIdsMemoizedSerializedSize = -1;
        this.versionNumber_ = "";
        this.selectedExperimentIds_ = z11.i();
    }

    static /* bridge */ /* synthetic */ eb X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(eb r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(eb r3, int r4) {
        r3.binaryName_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(eb r3, int r4) {
        r3.bitField0_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = bb.f1045a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        eb r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003'", new Object[]{"bitField0_", "binaryName_", "versionNumber_", "selectedExperimentIds_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(eb.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new db();
    L23:
        return new eb();
    }

    public static db v() {
        return (db) DEFAULT_INSTANCE.h();
    }
}
