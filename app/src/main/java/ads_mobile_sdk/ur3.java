package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ur3 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ur3 f16267b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ur3 f16268c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ur3 f16269d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ur3 f16270e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ur3 f16271f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ur3[] f16272g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16273a;

    static {
        ur3 r3 = new ur3("SIGNAL_TYPE_UNKNOWN", 0, 0);
        f16267b = r3;
        ur3 r4 = new ur3("STRING", 1, 1);
        f16268c = r4;
        ur3 r5 = new ur3("BOOLEAN", 2, 2);
        f16269d = r5;
        ur3 r6 = new ur3("NUMBER", 3, 3);
        f16270e = r6;
        ur3 r7 = new ur3("UNRECOGNIZED", 4, -1);
        f16271f = r7;
        f16272g = new ur3[]{r3, r4, r5, r6, r7};
    }

    public ur3(String r3, int r4, int r5) {
        super(r3, r4);
        this.f16273a = r5;
    }

    public static ur3[] values() {
        return (ur3[]) f16272g.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f16271f) goto L7;
        return rk1.a();
    L7:
        return this.f16273a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ur3.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f16271f) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
