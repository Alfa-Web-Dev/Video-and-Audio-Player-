package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum qo0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final qo0 f13181b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final qo0 f13182c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final qo0 f13183d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final qo0 f13184e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final qo0 f13185f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final qo0 f13186g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final qo0 f13187h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final qo0 f13188i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final qo0 f13189j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final qo0 f13190k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final qo0 f13191l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ qo0[] f13192m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13193a;

    static {
        qo0 r3 = new qo0("AVAILABLE_MEMORY_TIER_UNKNOWN", 0, 0);
        f13181b = r3;
        qo0 r4 = new qo0("AVAILABLE_MEMORY_TIER_INVALID_DATA_SOURCE", 1, 1);
        f13182c = r4;
        qo0 r5 = new qo0("AVAILABLE_MEMORY_TIER_EXTREME_LOW", 2, 2);
        f13183d = r5;
        qo0 r6 = new qo0("AVAILABLE_MEMORY_TIER_VERY_LOW", 3, 3);
        f13184e = r6;
        qo0 r7 = new qo0("AVAILABLE_MEMORY_TIER_LOW", 4, 4);
        f13185f = r7;
        qo0 r8 = new qo0("AVAILABLE_MEMORY_TIER_MID", 5, 5);
        f13186g = r8;
        qo0 r9 = new qo0("AVAILABLE_MEMORY_TIER_MID_PLUS", 6, 6);
        f13187h = r9;
        qo0 r10 = new qo0("AVAILABLE_MEMORY_TIER_HIGH", 7, 7);
        f13188i = r10;
        qo0 r11 = new qo0("AVAILABLE_MEMORY_TIER_VERY_HIGH", 8, 8);
        f13189j = r11;
        qo0 r12 = new qo0("AVAILABLE_MEMORY_TIER_EXTREME_HIGH", 9, 9);
        f13190k = r12;
        qo0 r13 = new qo0("AVAILABLE_MEMORY_TIER_UNPARSABLE", 10, 255);
        qo0 r14 = new qo0("UNRECOGNIZED", 11, -1);
        f13191l = r14;
        f13192m = new qo0[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14};
    }

    public qo0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f13193a = r5;
    }

    public static qo0[] values() {
        return (qo0[]) f13192m.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f13191l) goto L7;
        return rk1.a();
    L7:
        return this.f13193a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(qo0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f13191l) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
