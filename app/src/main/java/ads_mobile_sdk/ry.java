package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ry extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ry f14080b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ry f14081c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ry[] f14082d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14083a;

    static {
        ry r3 = new ry("UNSPECIFIED", 0, 0);
        ry r4 = new ry("UNIT_TEST", 1, 1);
        ry r5 = new ry("ADSENSE", 2, 2);
        ry r6 = new ry("GPT_PROD_IMPL_CONTEXT", 3, 4);
        ry r7 = new ry("GENOTYPE_OBSERVER", 4, 6);
        ry r8 = new ry("CLIENT_AGE", 5, 7);
        ry r9 = new ry("GENERATE_BID_WIN", 6, 8);
        ry r10 = new ry("GENERATE_BID_LOSS", 7, 9);
        ry r11 = new ry("SCORE_ADS", 8, 10);
        ry r12 = new ry("GPT_LOADER", 9, 11);
        ry r13 = new ry("GPT_LOADER_FOR_NON_GPT_TESTS", 10, 18);
        ry r14 = new ry("GMA_SDK", 11, 12);
        f14080b = r14;
        ry r15 = new ry("GPT_PUB_CONSOLE", 12, 14);
        ry r16 = new ry("ADSHIELD", 13, 15);
        ry r17 = new ry("IMA", 14, 16);
        ry r18 = new ry("GPT_SHOPPIT", 15, 17);
        ry r19 = new ry("REAL_USER_MONITORING", 16, 19);
        ry r20 = new ry("HYPERACTIVE_BUCKET", 17, 20);
        ry r21 = new ry("UNITY_GMA_SDK", 18, 21);
        ry r22 = new ry("UNRECOGNIZED", 19, -1);
        f14081c = r22;
        f14082d = new ry[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22};
    }

    public ry(String r3, int r4, int r5) {
        super(r3, r4);
        this.f14083a = r5;
    }

    public static ry[] values() {
        return (ry[]) f14082d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f14081c) goto L7;
        return rk1.a();
    L7:
        return this.f14083a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ry.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f14081c) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
