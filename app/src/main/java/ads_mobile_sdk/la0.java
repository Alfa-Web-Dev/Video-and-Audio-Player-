package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class la0 extends z11 implements h02 {
    private static final la0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9244c = 1;
    private int bitField0_;
    private ev sha256_;

    static {
        la0 r3 = new la0();
        DEFAULT_INSTANCE = r3;
        z11.a(la0.class, r3);
    }

    public la0() {
        this.sha256_ = ev.f4099b;
    }

    static /* bridge */ /* synthetic */ la0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = p90.f12204a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        la0 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"bitField0_", "sha256_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(la0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ka0();
    L23:
        return new la0();
    }
}
