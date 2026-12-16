package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class xh extends z11 implements h02 {
    private static final xh DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18335c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f18336d = 2;
    private int bitField0_;
    private int isDndMode_;
    private long mediaVolume_;

    static {
        xh r3 = new xh();
        DEFAULT_INSTANCE = r3;
        z11.a(xh.class, r3);
    }

    public xh() {
        this.mediaVolume_ = -1;
        this.isDndMode_ = 1000;
    }

    static /* bridge */ /* synthetic */ xh X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = tg.f15321a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        Object[] r7 = {"bitField0_", "mediaVolume_", "isDndMode_", ni.f10816a};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", r7);
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(xh.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new wh();
    L23:
        return new xh();
    }
}
