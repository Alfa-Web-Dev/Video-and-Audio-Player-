package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class qb extends z11 implements h02 {
    private static final qb DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12949c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12950d = 2;
    private int activeExperimentIdsMemoizedSerializedSize;
    private rk1.c activeExperimentIds_;
    private int bitField0_;
    private nk2 program_;

    static {
        qb r3 = new qb();
        DEFAULT_INSTANCE = r3;
        z11.a(qb.class, r3);
    }

    public qb() {
        this.activeExperimentIdsMemoizedSerializedSize = -1;
        this.activeExperimentIds_ = z11.i();
    }

    static /* bridge */ /* synthetic */ qb X() {
        return DEFAULT_INSTANCE;
    }

    public static qb a(byte[] r3, bt0 r4) {
        return (qb) z11.a(DEFAULT_INSTANCE, r3, r4);
    }

    public final rk1.c v() {
        return this.activeExperimentIds_;
    }

    public final nk2 w() {
        nk2 r3 = this.program_;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return nk2.v();
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = ob.f11529a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        qb r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002'", new Object[]{"bitField0_", "program_", "activeExperimentIds_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(qb.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new pb();
    L23:
        return new qb();
    }
}
