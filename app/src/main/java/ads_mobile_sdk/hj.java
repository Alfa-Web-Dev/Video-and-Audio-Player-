package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum hj extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final hj f6248b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final hj f6249c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final hj f6250d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final hj f6251e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final hj f6252f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final hj f6253g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final hj f6254h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final hj f6255i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final hj f6256j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ hj[] f6257k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6258a;

    static {
        hj r3 = new hj("UNKNOWN", 0, 0);
        hj r4 = new hj("ON_CREATE", 1, 1);
        f6248b = r4;
        hj r5 = new hj("ON_RESTART", 2, 2);
        f6249c = r5;
        hj r6 = new hj("ON_START", 3, 3);
        f6250d = r6;
        hj r7 = new hj("ON_RESUME", 4, 4);
        f6251e = r7;
        hj r8 = new hj("ON_USER_LEAVE_HINT", 5, 5);
        f6252f = r8;
        hj r9 = new hj("ON_PAUSE", 6, 6);
        f6253g = r9;
        hj r10 = new hj("ON_STOP", 7, 7);
        f6254h = r10;
        hj r11 = new hj("ON_DESTROY", 8, 8);
        f6255i = r11;
        hj r12 = new hj("UNRECOGNIZED", 9, -1);
        f6256j = r12;
        f6257k = new hj[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12};
    }

    public hj(String r3, int r4, int r5) {
        super(r3, r4);
        this.f6258a = r5;
    }

    public static hj[] values() {
        return (hj[]) f6257k.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f6256j) goto L7;
        return rk1.a();
    L7:
        return this.f6258a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(hj.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f6256j) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
