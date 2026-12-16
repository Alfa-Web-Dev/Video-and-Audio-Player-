package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ca0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ca0 f1857b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ca0 f1858c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ca0 f1859d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ca0 f1860e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ca0[] f1861f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1862a;

    static {
        ca0 r3 = new ca0("UNKNOWN_USER_POPULATION", 0, 0);
        f1857b = r3;
        ca0 r4 = new ca0("SAFE_BROWSING", 1, 1);
        f1858c = r4;
        ca0 r5 = new ca0("EXTENDED_REPORTING", 2, 2);
        f1859d = r5;
        ca0 r6 = new ca0("ENHANCED_PROTECTION", 3, 3);
        f1860e = r6;
        f1861f = new ca0[]{r3, r4, r5, r6};
    }

    public ca0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f1862a = r5;
    }

    public static ca0[] values() {
        return (ca0[]) f1861f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f1862a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ca0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f1862a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
