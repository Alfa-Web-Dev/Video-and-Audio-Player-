package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ro0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ro0 f13917b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ro0 f13918c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ro0 f13919d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ro0 f13920e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ro0 f13921f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ro0 f13922g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ro0 f13923h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ro0 f13924i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ro0 f13925j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ ro0[] f13926k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13927a;

    static {
        ro0 r3 = new ro0("PROCESSOR_TIER_UNKNOWN", 0, 0);
        f13917b = r3;
        ro0 r4 = new ro0("PROCESSOR_TIER_INVALID_DATA_SOURCE", 1, 1);
        f13918c = r4;
        ro0 r5 = new ro0("PROCESSOR_TIER_EXTREME_LOW", 2, 2);
        f13919d = r5;
        ro0 r6 = new ro0("PROCESSOR_TIER_LOW", 3, 3);
        f13920e = r6;
        ro0 r7 = new ro0("PROCESSOR_TIER_MID", 4, 4);
        f13921f = r7;
        ro0 r8 = new ro0("PROCESSOR_TIER_MID_PLUS", 5, 5);
        f13922g = r8;
        ro0 r9 = new ro0("PROCESSOR_TIER_HIGH", 6, 6);
        f13923h = r9;
        ro0 r10 = new ro0("PROCESSOR_TIER_EXTREME_HIGH", 7, 7);
        f13924i = r10;
        ro0 r11 = new ro0("PROCESSOR_TIER_UNPARSABLE", 8, 255);
        ro0 r12 = new ro0("UNRECOGNIZED", 9, -1);
        f13925j = r12;
        f13926k = new ro0[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12};
    }

    public ro0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f13927a = r5;
    }

    public static ro0[] values() {
        return (ro0[]) f13926k.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f13925j) goto L7;
        return rk1.a();
    L7:
        return this.f13927a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ro0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f13925j) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
