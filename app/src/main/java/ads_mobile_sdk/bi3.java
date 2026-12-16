package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum bi3 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bi3 f1281b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bi3 f1282c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final bi3 f1283d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ bi3[] f1284e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1285a;

    static {
        bi3 r3 = new bi3("EVICTION_REASON_UNKNOWN", 0, 0);
        bi3 r4 = new bi3("EVICTION_REASON_EXPIRED", 1, 1);
        f1281b = r4;
        bi3 r5 = new bi3("EVICTION_REASON_OVERFLOW", 2, 2);
        f1282c = r5;
        bi3 r6 = new bi3("UNRECOGNIZED", 3, -1);
        f1283d = r6;
        f1284e = new bi3[]{r3, r4, r5, r6};
    }

    public bi3(String r3, int r4, int r5) {
        super(r3, r4);
        this.f1285a = r5;
    }

    public static bi3[] values() {
        return (bi3[]) f1284e.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f1283d) goto L7;
        return rk1.a();
    L7:
        return this.f1285a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(bi3.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f1283d) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
