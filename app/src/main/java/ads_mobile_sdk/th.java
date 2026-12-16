package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class th extends z11 implements h02 {
    private static final th DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15345c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15346d = 2;
    private int bitField0_;
    private long counter_;
    private int deviceIdType_;

    static {
        th r3 = new th();
        DEFAULT_INSTANCE = r3;
        z11.a(th.class, r3);
    }

    public th() {
        this.counter_ = -1;
    }

    static /* bridge */ /* synthetic */ th X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = tg.f15321a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        Object[] r7 = {"bitField0_", "deviceIdType_", zg.f19892a, "counter_"};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", r7);
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(th.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new sh();
    L23:
        return new th();
    }
}
