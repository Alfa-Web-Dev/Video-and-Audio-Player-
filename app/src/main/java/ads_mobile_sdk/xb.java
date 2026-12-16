package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum xb extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xb f18220b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xb f18221c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final xb f18222d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final xb f18223e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final xb f18224f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ xb[] f18225g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18226a;

    static {
        xb r3 = new xb("ADSHIELD_VERSION_UNSPECIFIED", 0, 0);
        f18220b = r3;
        xb r4 = new xb("ADSHIELD_VERSION_1", 1, 1);
        f18221c = r4;
        xb r5 = new xb("ADSHIELD_VERSION_2", 2, 2);
        f18222d = r5;
        xb r6 = new xb("ADSHIELD_VERSION_3", 3, 3);
        f18223e = r6;
        xb r7 = new xb("ADSHIELD_VERSION_3_STATIC_PROGRAM", 4, 4);
        f18224f = r7;
        f18225g = new xb[]{r3, r4, r5, r6, r7};
    }

    public xb(String r3, int r4, int r5) {
        super(r3, r4);
        this.f18226a = r5;
    }

    public static xb a(int r3) {
        if (r3 == 0) goto L22;
        if (r3 == 1) goto L20;
        if (r3 == 2) goto L18;
        if (r3 == 3) goto L16;
        if (r3 == 4) goto L14;
        return null;
    L14:
        return f18224f;
    L16:
        return f18223e;
    L18:
        return f18222d;
    L20:
        return f18221c;
    L22:
        return f18220b;
    }

    public static xb[] values() {
        return (xb[]) f18225g.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f18226a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(xb.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f18226a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
