package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum lp0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lp0 f9654b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final lp0 f9655c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final lp0 f9656d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final lp0 f9657e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final lp0 f9658f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final lp0 f9659g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final lp0 f9660h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ lp0[] f9661i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9662a;

    static {
        lp0 r3 = new lp0("DEVICE_TYPE_UNKNOWN", 0, 0);
        f9654b = r3;
        lp0 r4 = new lp0("DEVICE_TYPE_PHONE", 1, 1);
        f9655c = r4;
        lp0 r5 = new lp0("DEVICE_TYPE_TABLET", 2, 2);
        f9656d = r5;
        lp0 r6 = new lp0("DEVICE_TYPE_WATCH", 3, 3);
        f9657e = r6;
        lp0 r7 = new lp0("DEVICE_TYPE_AUTO", 4, 4);
        f9658f = r7;
        lp0 r8 = new lp0("DEVICE_TYPE_TV", 5, 5);
        f9659g = r8;
        lp0 r9 = new lp0("DEVICE_TYPE_PC", 6, 6);
        f9660h = r9;
        f9661i = new lp0[]{r3, r4, r5, r6, r7, r8, r9};
    }

    public lp0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f9662a = r5;
    }

    public static lp0[] values() {
        return (lp0[]) f9661i.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f9662a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(lp0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f9662a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
