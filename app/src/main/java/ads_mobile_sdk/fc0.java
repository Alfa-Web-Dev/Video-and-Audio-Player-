package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum fc0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fc0 f4501b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fc0 f4502c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final fc0 f4503d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final fc0 f4504e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final fc0 f4505f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ fc0[] f4506g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4507a;

    static {
        fc0 r3 = new fc0("SAFE_OR_OTHER", 0, 0);
        f4501b = r3;
        fc0 r4 = new fc0("MALWARE", 1, 1);
        f4502c = r4;
        fc0 r5 = new fc0("PHISHING", 2, 2);
        f4503d = r5;
        fc0 r6 = new fc0("UNWANTED", 3, 3);
        f4504e = r6;
        fc0 r7 = new fc0("BILLING", 4, 4);
        f4505f = r7;
        f4506g = new fc0[]{r3, r4, r5, r6, r7};
    }

    public fc0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f4507a = r5;
    }

    public static fc0[] values() {
        return (fc0[]) f4506g.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f4507a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(fc0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f4507a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
