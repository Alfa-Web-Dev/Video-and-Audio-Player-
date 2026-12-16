package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum za extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final za f19769b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final za f19770c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final za f19771d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final za f19772e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final za f19773f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final za f19774g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final za f19775h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final za f19776i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ za[] f19777j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19778a;

    static {
        za r3 = new za("UNKNOWN_HOST_TYPE", 0, 0);
        f19769b = r3;
        za r4 = new za("GMA", 1, 1);
        f19770c = r4;
        za r5 = new za("YOUTUBE", 2, 2);
        f19771d = r5;
        za r6 = new za("GPAY", 3, 3);
        f19772e = r6;
        za r7 = new za("IMA", 4, 4);
        f19773f = r7;
        za r8 = new za("PAL", 5, 5);
        f19774g = r8;
        za r9 = new za("MAPS", 6, 6);
        f19775h = r9;
        za r10 = new za("UNRECOGNIZED", 7, -1);
        f19776i = r10;
        f19777j = new za[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    public za(String r3, int r4, int r5) {
        super(r3, r4);
        this.f19778a = r5;
    }

    public static za[] values() {
        return (za[]) f19777j.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f19776i) goto L7;
        return rk1.a();
    L7:
        return this.f19778a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(za.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f19776i) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
