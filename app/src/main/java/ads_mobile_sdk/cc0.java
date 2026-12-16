package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class cc0 extends z11 implements h02 {
    private static final cc0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1894c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1895d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1896e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1897f = 4;
    private int bitField0_;
    private rk1.f<String> importScriptUrls_;
    private rk1.f<String> requestedUrls_;
    private String scopeUrl_;
    private String scriptUrl_;

    static {
        cc0 r3 = new cc0();
        DEFAULT_INSTANCE = r3;
        z11.a(cc0.class, r3);
    }

    public cc0() {
        this.scopeUrl_ = "";
        this.requestedUrls_ = z11.k();
        this.importScriptUrls_ = z11.k();
        this.scriptUrl_ = "";
    }

    static /* bridge */ /* synthetic */ cc0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = p90.f12204a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        cc0 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001a\u0003\u001a\u0004ဈ\u0001", new Object[]{"bitField0_", "scopeUrl_", "requestedUrls_", "importScriptUrls_", "scriptUrl_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(cc0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new bc0();
    L23:
        return new cc0();
    }
}
