package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum py extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final py f12679b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final py f12680c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ py[] f12681d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12682a;

    static {
        py r3 = new py("DOWNLOADABLE", 0, 0);
        f12679b = r3;
        py r4 = new py("DOWNLOADED", 1, 1);
        f12680c = r4;
        f12681d = new py[]{r3, r4};
    }

    public py(String r3, int r4, int r5) {
        super(r3, r4);
        this.f12682a = r5;
    }

    public static py[] values() {
        return (py[]) f12681d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f12682a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(py.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f12682a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
