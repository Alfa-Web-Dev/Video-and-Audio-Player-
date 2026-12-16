package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum oi extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final oi f11654b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final oi f11655c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oi f11656d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final oi f11657e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ oi[] f11658f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11659a;

    static {
        oi r3 = new oi("ENUM_FALSE", 0, 0);
        f11654b = r3;
        oi r4 = new oi("ENUM_TRUE", 1, 1);
        f11655c = r4;
        oi r5 = new oi("ENUM_FAILURE", 2, 2);
        f11656d = r5;
        oi r6 = new oi("ENUM_UNKNOWN", 3, 1000);
        f11657e = r6;
        f11658f = new oi[]{r3, r4, r5, r6};
    }

    public oi(String r3, int r4, int r5) {
        super(r3, r4);
        this.f11659a = r5;
    }

    public static oi a(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 1000) goto L12;
        return null;
    L12:
        return f11657e;
    L14:
        return f11656d;
    L16:
        return f11655c;
    L18:
        return f11654b;
    }

    public static oi[] values() {
        return (oi[]) f11658f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f11659a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(oi.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f11659a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
