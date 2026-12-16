package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class sx extends z11 implements h02 {
    private static final sx DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14903c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14904d = 2;
    private String baseId_;
    private int bitField0_;
    private int type_;

    static {
        sx r3 = new sx();
        DEFAULT_INSTANCE = r3;
        z11.a(sx.class, r3);
    }

    public sx() {
        this.baseId_ = "";
    }

    static /* bridge */ /* synthetic */ sx X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = kx.f8967a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        Object[] r7 = {"bitField0_", "baseId_", "type_", iy.f7431a};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001", r7);
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(sx.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new rx();
    L23:
        return new sx();
    }
}
