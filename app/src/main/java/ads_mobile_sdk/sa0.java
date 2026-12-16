package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class sa0 extends z11 implements h02 {
    private static final sa0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14307c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14308d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14309e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f14310f = 4;
    private int action_;
    private int bitField0_;
    private long intervalMsec_;
    private boolean isTerminalAction_;
    private int surface_;

    static {
        sa0 r3 = new sa0();
        DEFAULT_INSTANCE = r3;
        z11.a(sa0.class, r3);
    }

    public sa0() {
    }

    static /* bridge */ /* synthetic */ sa0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r8, Object r9, Object r10) {
        int r11 = p90.f12204a[r8.ordinal()];
        if (r11 == 1) goto L23;
        if (r11 == 2) goto L21;
        if (r11 != 3) goto L9;
        Object[] r12 = {"bitField0_", "surface_", qa0.f12935a, "action_", na0.f10717a, "isTerminalAction_", "intervalMsec_"};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004ဂ\u0003", r12);
    L9:
        if (r11 == 4) goto L17;
        if (r11 == 5) goto L15;
        return null;
    L15:
        return z11.b(sa0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new pa0();
    L23:
        return new sa0();
    }
}
