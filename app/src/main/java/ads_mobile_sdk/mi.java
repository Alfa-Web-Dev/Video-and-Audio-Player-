package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum mi extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final mi f10282b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final mi f10283c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final mi f10284d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final mi f10285e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final mi f10286f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final mi f10287g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final mi f10288h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ mi[] f10289i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10290a;

    static {
        mi r3 = new mi("UNKNOWN_ENCRYPTION_METHOD", 0, 0);
        f10282b = r3;
        mi r4 = new mi("BITSLICER", 1, 1);
        f10283c = r4;
        mi r5 = new mi("TINK_HYBRID", 2, 2);
        f10284d = r5;
        mi r6 = new mi("UNENCRYPTED", 3, 3);
        f10285e = r6;
        mi r7 = new mi("DG", 4, 4);
        f10286f = r7;
        mi r8 = new mi("DG_XTEA", 5, 5);
        f10287g = r8;
        mi r9 = new mi("ADSHIELD_3", 6, 6);
        f10288h = r9;
        f10289i = new mi[]{r3, r4, r5, r6, r7, r8, r9};
    }

    public mi(String r3, int r4, int r5) {
        super(r3, r4);
        this.f10290a = r5;
    }

    public static mi[] values() {
        return (mi[]) f10289i.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f10290a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(mi.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f10290a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
