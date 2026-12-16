package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum eh extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final eh f3773b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final eh f3774c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final eh f3775d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final eh f3776e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final eh f3777f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ eh[] f3778g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3779a;

    static {
        eh r3 = new eh("FUNCTION_UNSPECIFIED", 0, 0);
        f3773b = r3;
        eh r4 = new eh("FUNCTION_METHOD_EXCHANGEIMPLEMENTATIONS", 1, 1);
        f3774c = r4;
        eh r5 = new eh("FUNCTION_METHOD_SETIMPLEMENTATIONS", 2, 2);
        f3775d = r5;
        eh r6 = new eh("FUNCTION_CLASS_ADDMETHOD", 3, 3);
        f3776e = r6;
        eh r7 = new eh("FUNCTION_CLASS_REPLACEMETHOD", 4, 4);
        f3777f = r7;
        f3778g = new eh[]{r3, r4, r5, r6, r7};
    }

    public eh(String r3, int r4, int r5) {
        super(r3, r4);
        this.f3779a = r5;
    }

    public static eh[] values() {
        return (eh[]) f3778g.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f3779a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(eh.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f3779a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
