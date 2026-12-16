package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum cw3 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final cw3 f2341b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final cw3 f2342c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final cw3 f2343d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ cw3[] f2344e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2345a;

    static {
        cw3 r3 = new cw3("STATUS_UNKNOWN", 0, 0);
        f2341b = r3;
        cw3 r4 = new cw3("STATUS_SUCCESS", 1, 1);
        f2342c = r4;
        cw3 r5 = new cw3("STATUS_FAIL", 2, 2);
        f2343d = r5;
        f2344e = new cw3[]{r3, r4, r5};
    }

    public cw3(String r3, int r4, int r5) {
        super(r3, r4);
        this.f2345a = r5;
    }

    public static cw3[] values() {
        return (cw3[]) f2344e.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f2345a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(cw3.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f2345a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
