package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ui extends z11 implements h02 {
    private static final ui DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f16092c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f16093d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f16094e = 4;
    private int bitField0_;
    private ev encryptedAdAttestationStatemement_;
    private String keyIdentifier_;
    private long timestampMs_;

    static {
        ui r3 = new ui();
        DEFAULT_INSTANCE = r3;
        z11.a(ui.class, r3);
    }

    public ui() {
        this.keyIdentifier_ = "";
        this.encryptedAdAttestationStatemement_ = ev.f4099b;
    }

    static /* bridge */ /* synthetic */ ui X() {
        return DEFAULT_INSTANCE;
    }

    public final boolean A() {
        if ((this.bitField0_ & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = tg.f15321a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ui r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"bitField0_", "timestampMs_", "keyIdentifier_", "encryptedAdAttestationStatemement_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ui.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ti();
    L23:
        return new ui();
    }

    public final ev v() {
        return this.encryptedAdAttestationStatemement_;
    }

    public final String w() {
        return this.keyIdentifier_;
    }

    public final long x() {
        return this.timestampMs_;
    }

    public final boolean y() {
        if ((this.bitField0_ & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean z() {
        if ((this.bitField0_ & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
