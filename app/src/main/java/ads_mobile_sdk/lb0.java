package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum lb0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lb0 f9258b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final lb0 f9259c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final lb0 f9260d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final lb0 f9261e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ lb0[] f9262f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9263a;

    static {
        lb0 r3 = new lb0("UNSPECIFIED", 0, 0);
        f9258b = r3;
        lb0 r4 = new lb0("PHISHY_CLICK_EVENT", 1, 1);
        f9259c = r4;
        lb0 r5 = new lb0("PHISHY_KEY_EVENT", 2, 2);
        f9260d = r5;
        lb0 r6 = new lb0("PHISHY_PASTE_EVENT", 3, 3);
        f9261e = r6;
        f9262f = new lb0[]{r3, r4, r5, r6};
    }

    public lb0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f9263a = r5;
    }

    public static lb0[] values() {
        return (lb0[]) f9262f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f9263a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(lb0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f9263a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
