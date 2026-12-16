package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum o9 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o9 f11482b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o9 f11483c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o9 f11484d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o9 f11485e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o9[] f11486f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11487a;

    static {
        o9 r3 = new o9("UNSPECIFIED", 0, 0);
        f11482b = r3;
        o9 r4 = new o9("AVAILABLE", 1, 1);
        f11483c = r4;
        o9 r5 = new o9("READ", 2, 2);
        f11484d = r5;
        o9 r6 = new o9("UNRECOGNIZED", 3, -1);
        f11485e = r6;
        f11486f = new o9[]{r3, r4, r5, r6};
    }

    public o9(String r3, int r4, int r5) {
        super(r3, r4);
        this.f11487a = r5;
    }

    public static o9[] values() {
        return (o9[]) f11486f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f11485e) goto L7;
        return rk1.a();
    L7:
        return this.f11487a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(o9.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f11485e) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
