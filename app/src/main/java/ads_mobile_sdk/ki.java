package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ki extends z11 implements h02 {
    private static final ki DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8621c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8622d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8623e = 3;
    private int bitField0_;
    private long lifecycle_;
    private long outcome_;
    private long signal_;

    static {
        ki r3 = new ki();
        DEFAULT_INSTANCE = r3;
        z11.a(ki.class, r3);
    }

    public ki() {
    }

    static /* bridge */ /* synthetic */ ki X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = tg.f15321a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ki r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"bitField0_", "signal_", "outcome_", "lifecycle_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ki.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ji();
    L23:
        return new ki();
    }
}
