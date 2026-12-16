package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum u31 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u31 f15788b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u31 f15789c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u31 f15790d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u31 f15791e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u31 f15792f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ u31[] f15793g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15794a;

    static {
        u31 r3 = new u31("NOT_CACHEABLE", 0, 0);
        u31 r4 = new u31("EXPIRED", 1, 1);
        f15788b = r4;
        u31 r5 = new u31("CACHED", 2, 2);
        f15789c = r5;
        u31 r6 = new u31("UPDATING", 3, 3);
        f15790d = r6;
        u31 r7 = new u31("STALE", 4, 4);
        f15791e = r7;
        u31 r8 = new u31("UNRECOGNIZED", 5, -1);
        f15792f = r8;
        f15793g = new u31[]{r3, r4, r5, r6, r7, r8};
    }

    public u31(String r3, int r4, int r5) {
        super(r3, r4);
        this.f15794a = r5;
    }

    public static u31[] values() {
        return (u31[]) f15793g.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f15792f) goto L7;
        return rk1.a();
    L7:
        return this.f15794a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(u31.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f15792f) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
