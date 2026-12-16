package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ad0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ad0 f344b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ad0 f345c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ad0 f346d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ad0 f347e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ad0 f348f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ad0 f349g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ad0 f350h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ ad0[] f351i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f352a;

    static {
        ad0 r3 = new ad0("EVENT_URL", 0, 1);
        f344b = r3;
        ad0 r4 = new ad0("LANDING_PAGE", 1, 2);
        f345c = r4;
        ad0 r5 = new ad0("LANDING_REFERRER", 2, 3);
        f346d = r5;
        ad0 r6 = new ad0("CLIENT_REDIRECT", 3, 4);
        f347e = r6;
        ad0 r7 = new ad0("SERVER_REDIRECT", 4, 5);
        f348f = r7;
        ad0 r8 = new ad0("RECENT_NAVIGATION", 5, 6);
        f349g = r8;
        ad0 r9 = new ad0("REFERRER", 6, 7);
        f350h = r9;
        f351i = new ad0[]{r3, r4, r5, r6, r7, r8, r9};
    }

    public ad0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f352a = r5;
    }

    public static ad0[] values() {
        return (ad0[]) f351i.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f352a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ad0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f352a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
