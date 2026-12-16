package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class w72 extends z11 implements h02 {
    private static final w72 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f17448c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f17449d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f17450e = 3;
    private int bitField0_;
    private boolean clickToExpandRequested_;
    private boolean customControlsRequested_;
    private boolean startMuted_;

    static {
        w72 r3 = new w72();
        DEFAULT_INSTANCE = r3;
        z11.a(w72.class, r3);
    }

    public w72() {
    }

    static /* bridge */ /* synthetic */ w72 X() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ int v(w72 r3) {
        return r3.bitField0_;
    }

    static /* bridge */ /* synthetic */ void w(w72 r3, int r4) {
        r3.bitField0_ = r4;
    }

    static /* bridge */ /* synthetic */ void x(w72 r3, boolean r4) {
        r3.clickToExpandRequested_ = r4;
    }

    static /* bridge */ /* synthetic */ void y(w72 r3, boolean r4) {
        r3.customControlsRequested_ = r4;
    }

    static /* bridge */ /* synthetic */ void z(w72 r3, boolean r4) {
        r3.startMuted_ = r4;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = q72.f12893a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        w72 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002", new Object[]{"bitField0_", "startMuted_", "clickToExpandRequested_", "customControlsRequested_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(w72.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new v72();
    L23:
        return new w72();
    }

    public static v72 v() {
        return (v72) DEFAULT_INSTANCE.h();
    }
}
