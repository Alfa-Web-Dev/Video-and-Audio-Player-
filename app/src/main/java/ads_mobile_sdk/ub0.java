package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ub0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub0 f15947b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub0 f15948c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub0 f15949d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ub0 f15950e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ub0[] f15951f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15952a;

    static {
        ub0 r3 = new ub0("AD_RESOURCE_UNKNOWN", 0, 0);
        f15947b = r3;
        ub0 r4 = new ub0("AD_RESOURCE_CREATIVE", 1, 1);
        f15948c = r4;
        ub0 r5 = new ub0("AD_RESOURCE_POST_CLICK", 2, 2);
        f15949d = r5;
        ub0 r6 = new ub0("AD_RESOURCE_AUTO_CLICK_DESTINATION", 3, 3);
        f15950e = r6;
        f15951f = new ub0[]{r3, r4, r5, r6};
    }

    public ub0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f15952a = r5;
    }

    public static ub0[] values() {
        return (ub0[]) f15951f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f15952a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ub0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f15952a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
