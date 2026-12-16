package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum fa1 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fa1 f4447b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fa1 f4448c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final fa1 f4449d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final fa1 f4450e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final fa1 f4451f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ fa1[] f4452g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4453a;

    static {
        fa1 r3 = new fa1("UNKNOWN", 0, 0);
        fa1 r4 = new fa1("PREWARM", 1, 1);
        f4447b = r4;
        fa1 r5 = new fa1("PREFETCH", 2, 2);
        f4448c = r5;
        fa1 r6 = new fa1("OPEN", 3, 3);
        f4449d = r6;
        fa1 r7 = new fa1("DESTROY", 4, 4);
        f4450e = r7;
        fa1 r8 = new fa1("UNRECOGNIZED", 5, -1);
        f4451f = r8;
        f4452g = new fa1[]{r3, r4, r5, r6, r7, r8};
    }

    public fa1(String r3, int r4, int r5) {
        super(r3, r4);
        this.f4453a = r5;
    }

    public static fa1[] values() {
        return (fa1[]) f4452g.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f4451f) goto L7;
        return rk1.a();
    L7:
        return this.f4453a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(fa1.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f4451f) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
