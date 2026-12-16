package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ou extends z11 implements h02 {
    private static final ou DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11876c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11877d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f11878e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f11879f = 7;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f11880g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f11881h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f11882i = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f11883j = 6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f11884k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f11885l = 11;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f11886m = 10;
    private int backoffStep_;
    private int bitField0_;
    private String buyerGeneratedRequestData_;
    private long cacheTimestamp_;
    private nu error_;
    private float executionCredit_;
    private int failedExecutions_;
    private boolean isFromPrebid_;
    private boolean isPublisherCreated_;
    private String javascriptLibraryName_;
    private long lastExecutionTimestamp_;
    private int skippedExecutions_;

    static {
        ou r3 = new ou();
        DEFAULT_INSTANCE = r3;
        z11.a(ou.class, r3);
    }

    public ou() {
        this.javascriptLibraryName_ = "";
        this.buyerGeneratedRequestData_ = "";
    }

    static /* bridge */ /* synthetic */ ou X() {
        return DEFAULT_INSTANCE;
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r13, Object r14, Object r15) {
        int r16 = hu.f6582a[r13.ordinal()];
        if (r16 == 1) goto L23;
        if (r16 == 2) goto L21;
        if (r16 != 3) goto L9;
        ou r17 = DEFAULT_INSTANCE;
        return z11.a(r17, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004င\u0005\u0005င\u0006\u0006င\u0007\u0007ဂ\u0003\bခ\u0004\tဇ\b\nဉ\n\u000bဇ\t", new Object[]{"bitField0_", "javascriptLibraryName_", "buyerGeneratedRequestData_", "cacheTimestamp_", "failedExecutions_", "skippedExecutions_", "backoffStep_", "lastExecutionTimestamp_", "executionCredit_", "isPublisherCreated_", "error_", "isFromPrebid_"});
    L9:
        if (r16 == 4) goto L17;
        if (r16 == 5) goto L15;
        return null;
    L15:
        return z11.b(ou.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new lu();
    L23:
        return new ou();
    }
}
