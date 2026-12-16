package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum vy1 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final vy1 f17180b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vy1 f17181c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final vy1 f17182d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final vy1 f17183e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final vy1 f17184f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final vy1 f17185g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ vy1[] f17186h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17187a;

    static {
        vy1 r3 = new vy1("UNSPECIFIED", 0, 0);
        vy1 r4 = new vy1("SUCCESS", 1, 1);
        f17180b = r4;
        vy1 r5 = new vy1("FAILED_TO_CREATE_ADAPTER", 2, 2);
        f17181c = r5;
        vy1 r6 = new vy1("API_MISMATCH", 3, 3);
        f17182d = r6;
        vy1 r7 = new vy1("MISSING_OR_INVALID_ACCOUNT_KEY", 4, 4);
        vy1 r8 = new vy1("MISSING_OR_INVALID_APP_KEY", 5, 5);
        vy1 r9 = new vy1("TIMEOUT", 6, 6);
        f17183e = r9;
        vy1 r10 = new vy1("USER_IS_CHILD", 7, 7);
        vy1 r11 = new vy1("OS_VERSION_BELOW_MIN_SUPPORTED", 8, 9);
        vy1 r12 = new vy1("INTERNAL_EXCEPTION", 9, 10);
        f17184f = r12;
        vy1 r13 = new vy1("ERROR_FROM_THIRD_PARTY_SDK", 10, 255);
        vy1 r14 = new vy1("UNRECOGNIZED", 11, -1);
        f17185g = r14;
        f17186h = new vy1[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14};
    }

    public vy1(String r3, int r4, int r5) {
        super(r3, r4);
        this.f17187a = r5;
    }

    public static vy1[] values() {
        return (vy1[]) f17186h.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f17185g) goto L7;
        return rk1.a();
    L7:
        return this.f17187a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(vy1.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f17185g) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
