package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class w90 extends z11 implements h02 {
    private static final w90 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f17478c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f17479d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f17480e = 3;
    private int bitField0_;
    private int tokenSource_;
    private long tokenTimeMsec_;
    private ev tokenValue_;

    static {
        w90 r3 = new w90();
        DEFAULT_INSTANCE = r3;
        z11.a(w90.class, r3);
    }

    public w90() {
        this.tokenValue_ = ev.f4099b;
    }

    static /* bridge */ /* synthetic */ w90 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = p90.f12204a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        Object[] r7 = {"bitField0_", "tokenSource_", u90.f15894a, "tokenTimeMsec_", "tokenValue_"};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ည\u0002", r7);
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(w90.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new t90();
    L23:
        return new w90();
    }
}
