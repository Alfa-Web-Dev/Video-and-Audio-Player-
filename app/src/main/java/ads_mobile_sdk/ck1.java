package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ck1 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ck1 f2158b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ck1 f2159c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ck1 f2160d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ck1 f2161e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ck1 f2162f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ck1 f2163g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ck1 f2164h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ck1 f2165i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ ck1[] f2166j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2167a;

    static {
        ck1 r3 = new ck1("UNKNOWN", 0, 0);
        f2158b = r3;
        ck1 r4 = new ck1("OK", 1, 1);
        f2159c = r4;
        ck1 r5 = new ck1("SERVICE_UNAVAILABLE", 2, 2);
        f2160d = r5;
        ck1 r6 = new ck1("FEATURE_NOT_SUPPORTED", 3, 3);
        f2161e = r6;
        ck1 r7 = new ck1("DEVELOPER_ERROR", 4, 4);
        f2162f = r7;
        ck1 r8 = new ck1("PERMISSION_ERROR", 5, 5);
        f2163g = r8;
        ck1 r9 = new ck1("SERVICE_DISCONNECTED", 6, 6);
        f2164h = r9;
        ck1 r10 = new ck1("UNRECOGNIZED", 7, -1);
        f2165i = r10;
        f2166j = new ck1[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    public ck1(String r3, int r4, int r5) {
        super(r3, r4);
        this.f2167a = r5;
    }

    public static ck1[] values() {
        return (ck1[]) f2166j.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f2165i) goto L7;
        return rk1.a();
    L7:
        return this.f2167a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ck1.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f2165i) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
