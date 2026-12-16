package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class nk2 extends z11 implements h02 {
    private static final nk2 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11003c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11004d = 2;
    private int bitField0_;
    private ev encryptedProgram_;
    private qk2 metadata_;

    static {
        nk2 r3 = new nk2();
        DEFAULT_INSTANCE = r3;
        z11.a(nk2.class, r3);
    }

    public nk2() {
        this.encryptedProgram_ = ev.f4099b;
    }

    static /* bridge */ /* synthetic */ nk2 X() {
        return DEFAULT_INSTANCE;
    }

    public static nk2 v() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = lk2.f9547a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        nk2 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001", new Object[]{"bitField0_", "metadata_", "encryptedProgram_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(nk2.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new mk2();
    L23:
        return new nk2();
    }

    public final ev w() {
        return this.encryptedProgram_;
    }

    public final qk2 x() {
        qk2 r3 = this.metadata_;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return qk2.v();
    }

    public final boolean y() {
        if ((this.bitField0_ & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean z() {
        if ((this.bitField0_ & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
