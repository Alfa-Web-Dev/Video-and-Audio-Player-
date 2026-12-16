package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class dy extends z11 implements h02 {
    private static final dy DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3296c = 13;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3297d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f3298e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f3299f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f3300g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f3301h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f3302i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f3303j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f3304k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f3305l = 15;
    private int bitField0_;
    private long configTimeUsec_;
    private hy deviceProperties_;
    private rk1.f<ox> downloadedBlob_;
    private int experimentIdMemoizedSerializedSize;
    private rk1.c experimentId_;
    private us0 externalClientExperimentIds_;
    private ev gzipCompressed_;
    private String overrideZwiebackNid_;
    private rk1.f<String> serverToken_;
    private int triggerExperimentIdMemoizedSerializedSize;
    private rk1.c triggerExperimentId_;
    private fy versionInfo_;

    static {
        dy r3 = new dy();
        DEFAULT_INSTANCE = r3;
        z11.a(dy.class, r3);
    }

    public dy() {
        this.experimentIdMemoizedSerializedSize = -1;
        this.triggerExperimentIdMemoizedSerializedSize = -1;
        this.gzipCompressed_ = ev.f4099b;
        this.experimentId_ = z11.i();
        this.triggerExperimentId_ = z11.i();
        this.serverToken_ = z11.k();
        this.overrideZwiebackNid_ = "";
        this.downloadedBlob_ = z11.k();
    }

    static /* bridge */ /* synthetic */ dy X() {
        return DEFAULT_INSTANCE;
    }

    public static dy a(byte[] r3, bt0 r4) {
        return (dy) z11.a(DEFAULT_INSTANCE, r3, r4);
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r13, Object r14, Object r15) {
        int r16 = kx.f8967a[r13.ordinal()];
        if (r16 == 1) goto L23;
        if (r16 == 2) goto L21;
        if (r16 != 3) goto L9;
        dy r17 = DEFAULT_INSTANCE;
        return z11.a(r17, "\u0001\n\u0000\u0001\u0001\u000f\n\u0000\u0004\u0000\u0001'\u0002ဂ\u0001\u0003'\u0004\u001b\u0005ဉ\u0003\u0007ဈ\u0002\tဉ\u0004\n\u001a\rည\u0000\u000fဉ\u0005", new Object[]{"bitField0_", "experimentId_", "configTimeUsec_", "triggerExperimentId_", "downloadedBlob_", ox.class, "versionInfo_", "overrideZwiebackNid_", "deviceProperties_", "serverToken_", "gzipCompressed_", "externalClientExperimentIds_"});
    L9:
        if (r16 == 4) goto L17;
        if (r16 == 5) goto L15;
        return null;
    L15:
        return z11.b(dy.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new cy();
    L23:
        return new dy();
    }
}
