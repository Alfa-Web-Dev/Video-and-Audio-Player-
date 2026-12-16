package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum cb extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final cb f1871b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final cb f1872c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ cb[] f1873d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1874a;

    static {
        cb r3 = new cb("UNSPECIFIED", 0, 0);
        cb r4 = new cb("ADSHIELD", 1, 15);
        f1871b = r4;
        cb r5 = new cb("UNRECOGNIZED", 2, -1);
        f1872c = r5;
        f1873d = new cb[]{r3, r4, r5};
    }

    public cb(String r3, int r4, int r5) {
        super(r3, r4);
        this.f1874a = r5;
    }

    public static cb[] values() {
        return (cb[]) f1873d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f1872c) goto L7;
        return rk1.a();
    L7:
        return this.f1874a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(cb.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f1872c) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
