package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum c41 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c41 f1726b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c41 f1727c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c41 f1728d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c41 f1729e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c41 f1730f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c41 f1731g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c41 f1732h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c41 f1733i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c41 f1734j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c41 f1735k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c41 f1736l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ c41[] f1737m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1738a;

    static {
        c41 r3 = new c41("SCAR_REQUEST_TYPE_ADMOB", 0, 0);
        f1726b = r3;
        c41 r4 = new c41("SCAR_REQUEST_TYPE_UNSPECIFIED", 1, -1);
        f1727c = r4;
        c41 r5 = new c41("SCAR_REQUEST_TYPE_INBOUND_MEDIATION", 2, 1);
        f1728d = r5;
        c41 r6 = new c41("SCAR_REQUEST_TYPE_GBID", 3, 2);
        f1729e = r6;
        c41 r7 = new c41("SCAR_REQUEST_TYPE_GOLDENEYE", 4, 3);
        f1730f = r7;
        c41 r8 = new c41("SCAR_REQUEST_TYPE_YAVIN", 5, 4);
        f1731g = r8;
        c41 r9 = new c41("SCAR_REQUEST_TYPE_UNITY", 6, 5);
        f1732h = r9;
        c41 r10 = new c41("SCAR_REQUEST_TYPE_PAW", 7, 6);
        f1733i = r10;
        c41 r11 = new c41("SCAR_REQUEST_TYPE_GUILDER", 8, 7);
        f1734j = r11;
        c41 r12 = new c41("SCAR_REQUEST_TYPE_GAM_S2S", 9, 8);
        f1735k = r12;
        c41 r13 = new c41("UNRECOGNIZED", 10, -2);
        f1736l = r13;
        f1737m = new c41[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13};
    }

    public c41(String r3, int r4, int r5) {
        super(r3, r4);
        this.f1738a = r5;
    }

    public static c41[] values() {
        return (c41[]) f1737m.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f1736l) goto L7;
        return rk1.a();
    L7:
        return this.f1738a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(c41.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f1736l) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
