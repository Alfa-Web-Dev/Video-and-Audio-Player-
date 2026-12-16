package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class qw extends z11 implements h02 {
    private static final qw DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13360c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13361d = 3;
    private rk1.c triggerVariationId_;
    private rk1.c variationId_;

    static {
        qw r3 = new qw();
        DEFAULT_INSTANCE = r3;
        z11.a(qw.class, r3);
    }

    public qw() {
        this.variationId_ = z11.i();
        this.triggerVariationId_ = z11.i();
    }

    static /* bridge */ /* synthetic */ qw X() {
        return DEFAULT_INSTANCE;
    }

    public static qw a(byte[] r3) {
        return (qw) z11.a(DEFAULT_INSTANCE, r3);
    }

    public static pw v() {
        return (pw) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = ow.f11913a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        qw r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0002\u0000\u0001\u0016\u0003\u0016", new Object[]{"variationId_", "triggerVariationId_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(qw.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new pw();
    L23:
        return new qw();
    }
}
