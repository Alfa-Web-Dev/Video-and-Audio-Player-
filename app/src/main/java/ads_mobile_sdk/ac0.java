package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ac0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ac0 f316b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ac0 f317c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ac0 f318d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ac0 f319e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ac0 f320f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ac0 f321g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ac0 f322h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ac0 f323i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ac0 f324j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ac0 f325k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ac0 f326l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ac0 f327m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ ac0[] f328n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f329a;

    static {
        ac0 r3 = new ac0("SAFE_BROWSING_URL_API_TYPE_UNSPECIFIED", 0, 0);
        f316b = r3;
        ac0 r4 = new ac0("PVER3_NATIVE", 1, 1);
        f317c = r4;
        ac0 r5 = new ac0("PVER4_NATIVE", 2, 2);
        f318d = r5;
        ac0 r6 = new ac0("ANDROID_SAFETYNET", 3, 3);
        f319e = r6;
        ac0 r7 = new ac0("FLYWHEEL", 4, 4);
        f320f = r7;
        ac0 r8 = new ac0("REAL_TIME", 5, 5);
        f321g = r8;
        ac0 r9 = new ac0("PVER5_NATIVE_REAL_TIME", 6, 6);
        f322h = r9;
        ac0 r10 = new ac0("ANDROID_SAFEBROWSING_REAL_TIME", 7, 7);
        f323i = r10;
        ac0 r11 = new ac0("ANDROID_SAFEBROWSING", 8, 8);
        f324j = r11;
        ac0 r12 = new ac0("CLIENT_SIDE_DETECTION", 9, 9);
        f325k = r12;
        ac0 r13 = new ac0("GLIC", 10, 10);
        f326l = r13;
        ac0 r14 = new ac0("PVER5_NATIVE_LOCAL_BLOCKLIST", 11, 11);
        f327m = r14;
        f328n = new ac0[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14};
    }

    public ac0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f329a = r5;
    }

    public static ac0[] values() {
        return (ac0[]) f328n.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f329a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ac0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f329a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
