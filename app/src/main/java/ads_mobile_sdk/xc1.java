package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class xc1 extends z11 implements h02 {
    private static final xc1 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18234c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f18235d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f18236e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f18237f = 13;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f18238g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f18239h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f18240i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f18241j = 12;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f18242k = 15;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f18243l = 7;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f18244m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f18245n = 14;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f18246o = 9;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f18247p = 10;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f18248q = 11;
    private String arraySeparator_;
    private int bitField0_;
    private int bucketSize_;
    private String captureGroup_;
    private int elementMaxLength_;
    private boolean excludeFalse_;
    private boolean excludeTrue_;
    private String itemSeparator_;
    private String keyValueSeparator_;
    private int maxLength_;
    private int maxSize_;
    private double multiplyingFactor_;
    private rk1.f<String> path_;
    private int round_;
    private int type_;
    private String urlKey_;

    static {
        xc1 r3 = new xc1();
        DEFAULT_INSTANCE = r3;
        z11.a(xc1.class, r3);
    }

    public xc1() {
        this.path_ = z11.k();
        this.urlKey_ = "";
        this.arraySeparator_ = ",";
        this.keyValueSeparator_ = "=";
        this.itemSeparator_ = "&";
        this.captureGroup_ = "";
    }

    static /* bridge */ /* synthetic */ xc1 X() {
        return DEFAULT_INSTANCE;
    }

    public final boolean A() {
        return this.excludeTrue_;
    }

    public final String B() {
        return this.itemSeparator_;
    }

    public final String C() {
        return this.keyValueSeparator_;
    }

    public final int D() {
        return this.maxLength_;
    }

    public final int E() {
        return this.maxSize_;
    }

    public final double F() {
        return this.multiplyingFactor_;
    }

    public final rk1.f G() {
        return this.path_;
    }

    public final int H() {
        return this.round_;
    }

    public final ur3 I() {
        int r3 = this.type_;
        if (r3 != 0) goto L5;
        ur3 r4 = ur3.f16267b;
    L15:
        if (r4 == null) goto L17;
        return r4;
    L17:
        return ur3.f16271f;
    L5:
        if (r3 != 1) goto L7;
        r4 = ur3.f16268c;
        goto L15
    L7:
        if (r3 != 2) goto L9;
        r4 = ur3.f16269d;
        goto L15
    L9:
        if (r3 == 3) goto L11;
        r4 = null;
        goto L15
    L11:
        r4 = ur3.f16270e;
        goto L15
    }

    public final String J() {
        return this.urlKey_;
    }

    public final boolean K() {
        if ((this.bitField0_ & 64) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean L() {
        if ((this.bitField0_ & 8192) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean M() {
        if ((this.bitField0_ & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean N() {
        if ((this.bitField0_ & 256) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean O() {
        if ((this.bitField0_ & 128) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean P() {
        if ((this.bitField0_ & 32) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r18, Object r19, Object r20) {
        int r3 = vc1.f16616a[r18.ordinal()];
        if (r3 == 1) goto L23;
        if (r3 == 2) goto L21;
        if (r3 != 3) goto L9;
        xc1 r4 = DEFAULT_INSTANCE;
        return z11.a(r4, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0001\u0000\u0001Ț\u0002ለ\u0000\u0003ဌ\u0001\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဋ\u0005\u0007ဋ\b\bለ\t\tለ\u000b\nለ\f\u000bለ\r\fဋ\u0006\rဋ\u0002\u000eဋ\n\u000fက\u0007", new Object[]{"bitField0_", "path_", "urlKey_", "type_", "excludeTrue_", "excludeFalse_", "round_", "maxSize_", "arraySeparator_", "keyValueSeparator_", "itemSeparator_", "captureGroup_", "bucketSize_", "maxLength_", "elementMaxLength_", "multiplyingFactor_"});
    L9:
        if (r3 == 4) goto L17;
        if (r3 == 5) goto L15;
        return null;
    L15:
        return z11.b(xc1.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new wc1();
    L23:
        return new xc1();
    }

    public final String v() {
        return this.arraySeparator_;
    }

    public final int w() {
        return this.bucketSize_;
    }

    public final String x() {
        return this.captureGroup_;
    }

    public final int y() {
        return this.elementMaxLength_;
    }

    public final boolean z() {
        return this.excludeFalse_;
    }
}
