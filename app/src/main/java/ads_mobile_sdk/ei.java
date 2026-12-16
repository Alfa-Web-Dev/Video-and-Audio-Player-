package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ei extends z11 implements h02 {
    private static final ei DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3795c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3796d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f3797e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f3798f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f3799g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f3800h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f3801i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f3802j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f3803k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f3804l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f3805m = 11;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f3806n = 12;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f3807o = 13;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f3808p = 14;
    private gi automationVerdict_;
    private int bitField0_;
    private rk1.f<ki> crowdValidationOutcomes_;
    private long deviceTrustworthinessDecisionLabel_;
    private long deviceTrustworthinessLevel_;
    private long humannessLevel_;
    private boolean isBattlestarEmulator_;
    private boolean isInvalidDeviceExperiment_;
    private boolean isInvalidDevice_;
    private rk1.e malwareClassifications_;
    private long pairId_;
    private rk1.c reasons_;
    private int responseType_;
    private boolean suspicious_;
    private long timestampMs_;

    static {
        ei r3 = new ei();
        DEFAULT_INSTANCE = r3;
        z11.a(ei.class, r3);
    }

    public ei() {
        this.reasons_ = z11.i();
        this.crowdValidationOutcomes_ = z11.k();
        this.malwareClassifications_ = z11.j();
    }

    static /* bridge */ /* synthetic */ ei X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r18, Object r19, Object r20) {
        int r3 = tg.f15321a[r18.ordinal()];
        if (r3 == 1) goto L23;
        if (r3 == 2) goto L21;
        if (r3 != 3) goto L9;
        ei r4 = DEFAULT_INSTANCE;
        return z11.a(r4, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0003\u0000\u0001ဂ\u0000\u0002င\u0001\u0003ဇ\u0002\u0004\u0016\u0005ဃ\u0003\u0006ဇ\u0004\u0007\u001b\bဂ\u0005\tဂ\u0006\nဂ\u0007\u000bဉ\b\f\u0014\rဇ\t\u000eဇ\n", new Object[]{"bitField0_", "timestampMs_", "responseType_", "suspicious_", "reasons_", "pairId_", "isBattlestarEmulator_", "crowdValidationOutcomes_", ki.class, "deviceTrustworthinessLevel_", "deviceTrustworthinessDecisionLabel_", "humannessLevel_", "automationVerdict_", "malwareClassifications_", "isInvalidDevice_", "isInvalidDeviceExperiment_"});
    L9:
        if (r3 == 4) goto L17;
        if (r3 == 5) goto L15;
        return null;
    L15:
        return z11.b(ei.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new di();
    L23:
        return new ei();
    }
}
