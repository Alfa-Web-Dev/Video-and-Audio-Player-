package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class wx extends z11 implements h02 {
    private static final wx DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f17924c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f17925d = 2;
    private rk1.c activeBlobIndex_;
    private int bitField0_;
    private String encodingVersion_;

    static {
        wx r3 = new wx();
        DEFAULT_INSTANCE = r3;
        z11.a(wx.class, r3);
    }

    public wx() {
        this.encodingVersion_ = "";
        this.activeBlobIndex_ = z11.i();
    }

    static /* bridge */ /* synthetic */ wx X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = kx.f8967a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        wx r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u0016", new Object[]{"bitField0_", "encodingVersion_", "activeBlobIndex_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(wx.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new vx();
    L23:
        return new wx();
    }
}
