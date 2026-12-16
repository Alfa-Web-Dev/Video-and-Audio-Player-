package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ma0 extends z11 implements h02 {
    private static final ma0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10147c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10148d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10149e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10150f = 4;
    private int bitField0_;
    private la0 digests_;
    private String fileBasename_;
    private long length_;
    private String url_;

    static {
        ma0 r3 = new ma0();
        DEFAULT_INSTANCE = r3;
        z11.a(ma0.class, r3);
    }

    public ma0() {
        this.url_ = "";
        this.fileBasename_ = "";
    }

    static /* bridge */ /* synthetic */ ma0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = p90.f12204a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        ma0 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဂ\u0002\u0004ဈ\u0003", new Object[]{"bitField0_", "url_", "digests_", "length_", "fileBasename_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(ma0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new ja0();
    L23:
        return new ma0();
    }
}
