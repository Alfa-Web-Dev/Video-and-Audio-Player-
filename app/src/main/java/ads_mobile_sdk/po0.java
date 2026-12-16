package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum po0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final po0 f12503b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final po0 f12504c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final po0 f12505d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final po0 f12506e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final po0 f12507f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final po0 f12508g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final po0 f12509h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final po0 f12510i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final po0 f12511j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final po0 f12512k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final po0 f12513l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ po0[] f12514m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12515a;

    static {
        po0 r3 = new po0("TIER_UNKNOWN", 0, 0);
        f12503b = r3;
        po0 r4 = new po0("TIER_INVALID_DATA_SOURCE", 1, 1);
        f12504c = r4;
        po0 r5 = new po0("TIER_EXTREME_LOW", 2, 2);
        f12505d = r5;
        po0 r6 = new po0("TIER_VERY_LOW", 3, 3);
        f12506e = r6;
        po0 r7 = new po0("TIER_LOW", 4, 4);
        f12507f = r7;
        po0 r8 = new po0("TIER_MID", 5, 5);
        f12508g = r8;
        po0 r9 = new po0("TIER_MID_PLUS", 6, 6);
        f12509h = r9;
        po0 r10 = new po0("TIER_HIGH", 7, 7);
        f12510i = r10;
        po0 r11 = new po0("TIER_VERY_HIGH", 8, 8);
        f12511j = r11;
        po0 r12 = new po0("TIER_EXTREME_HIGH", 9, 9);
        f12512k = r12;
        po0 r13 = new po0("TIER_UNPARSABLE", 10, 255);
        po0 r14 = new po0("UNRECOGNIZED", 11, -1);
        f12513l = r14;
        f12514m = new po0[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14};
    }

    public po0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f12515a = r5;
    }

    public static po0[] values() {
        return (po0[]) f12514m.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f12513l) goto L7;
        return rk1.a();
    L7:
        return this.f12515a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(po0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f12513l) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
