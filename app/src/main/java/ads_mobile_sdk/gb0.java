package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class gb0 extends z11 implements h02 {
    private static final gb0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5443c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5444d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5445e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5446f = 4;
    private int bitField0_;
    private long firstInteractionTimestampMsec_;
    private long lastInteractionTimestampMsec_;
    private int occurrenceCount_;
    private int securityInterstitialInteraction_;

    static {
        gb0 r3 = new gb0();
        DEFAULT_INSTANCE = r3;
        z11.a(gb0.class, r3);
    }

    public gb0() {
    }

    static /* bridge */ /* synthetic */ gb0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r7, Object r8, Object r9) {
        int r10 = p90.f12204a[r7.ordinal()];
        if (r10 == 1) goto L23;
        if (r10 == 2) goto L21;
        if (r10 != 3) goto L9;
        Object[] r11 = {"bitField0_", "securityInterstitialInteraction_", eb0.f3581a, "occurrenceCount_", "firstInteractionTimestampMsec_", "lastInteractionTimestampMsec_"};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဂ\u0002\u0004ဂ\u0003", r11);
    L9:
        if (r10 == 4) goto L17;
        if (r10 == 5) goto L15;
        return null;
    L15:
        return z11.b(gb0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new db0();
    L23:
        return new gb0();
    }
}
