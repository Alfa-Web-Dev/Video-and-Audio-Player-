package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class bd0 extends z11 implements h02 {
    private static final bd0 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1083c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1084d = 9;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1085e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1086f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f1087g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1088h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1089i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1090j = 7;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1091k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1092l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1093m = 11;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1094n = 12;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1095o = 13;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1096p = 14;
    private int bitField0_;
    private rk1.f<String> ipAddresses_;
    private boolean isRetargeting_;
    private boolean isSubframeReferrerUrlRemoved_;
    private boolean isSubframeUrlRemoved_;
    private boolean isUrlRemovedByPolicy_;
    private String mainFrameUrl_;
    private boolean maybeLaunchedByExternalApplication_;
    private int navigationInitiation_;
    private double navigationTimeMsec_;
    private String referrerMainFrameUrl_;
    private String referrerUrl_;
    private rk1.f<yc0> serverRedirectChain_;
    private int type_;
    private String url_;

    static {
        bd0 r3 = new bd0();
        DEFAULT_INSTANCE = r3;
        z11.a(bd0.class, r3);
    }

    public bd0() {
        this.url_ = "";
        this.mainFrameUrl_ = "";
        this.type_ = 4;
        this.ipAddresses_ = z11.k();
        this.referrerUrl_ = "";
        this.referrerMainFrameUrl_ = "";
        this.serverRedirectChain_ = z11.k();
    }

    static /* bridge */ /* synthetic */ bd0 X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r20, Object r21, Object r22) {
        int r3 = p90.f12204a[r20.ordinal()];
        if (r3 == 1) goto L23;
        if (r3 == 2) goto L21;
        if (r3 != 3) goto L9;
        Object[] r4 = {"bitField0_", "url_", "type_", zc0.f19820a, "ipAddresses_", "referrerUrl_", "referrerMainFrameUrl_", "isRetargeting_", "navigationTimeMsec_", "serverRedirectChain_", yc0.class, "mainFrameUrl_", "navigationInitiation_", vc0.f16615a, "maybeLaunchedByExternalApplication_", "isSubframeUrlRemoved_", "isSubframeReferrerUrlRemoved_", "isUrlRemovedByPolicy_"};
        return z11.a(DEFAULT_INSTANCE, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0002\u0003\u001a\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007က\u0006\b\u001b\tဈ\u0001\n᠌\u0007\u000bဇ\b\fဇ\t\rဇ\n\u000eဇ\u000b", r4);
    L9:
        if (r3 == 4) goto L17;
        if (r3 == 5) goto L15;
        return null;
    L15:
        return z11.b(bd0.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new uc0();
    L23:
        return new bd0();
    }
}
