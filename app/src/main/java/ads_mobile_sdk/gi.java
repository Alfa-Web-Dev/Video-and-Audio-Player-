package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class gi extends z11 implements h02 {
    private static final gi DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5583c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5584d = 2;
    private int labelsMemoizedSerializedSize;
    private rk1.e labels_;
    private int reasonsMemoizedSerializedSize;
    private rk1.e reasons_;

    static {
        gi r3 = new gi();
        DEFAULT_INSTANCE = r3;
        z11.a(gi.class, r3);
    }

    public gi() {
        this.labelsMemoizedSerializedSize = -1;
        this.reasonsMemoizedSerializedSize = -1;
        this.labels_ = z11.j();
        this.reasons_ = z11.j();
    }

    static /* bridge */ /* synthetic */ gi X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = tg.f15321a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        gi r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001%\u0002%", new Object[]{"labels_", "reasons_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(gi.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new fi();
    L23:
        return new gi();
    }
}
