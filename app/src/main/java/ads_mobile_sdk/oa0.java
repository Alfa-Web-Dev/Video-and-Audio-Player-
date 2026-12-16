package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum oa0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final oa0 f11508b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final oa0 f11509c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oa0 f11510d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final oa0 f11511e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final oa0 f11512f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final oa0 f11513g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final oa0 f11514h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final oa0 f11515i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final oa0 f11516j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final oa0 f11517k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final oa0 f11518l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ oa0[] f11519m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11520a;

    static {
        oa0 r3 = new oa0("ACTION_UNSPECIFIED", 0, 0);
        f11508b = r3;
        oa0 r4 = new oa0("PROCEED", 1, 1);
        f11509c = r4;
        oa0 r5 = new oa0("DISCARD", 2, 2);
        f11510d = r5;
        oa0 r6 = new oa0("KEEP", 3, 3);
        f11511e = r6;
        oa0 r7 = new oa0("CLOSE", 4, 4);
        f11512f = r7;
        oa0 r8 = new oa0("CANCEL", 5, 5);
        f11513g = r8;
        oa0 r9 = new oa0("DISMISS", 6, 6);
        f11514h = r9;
        oa0 r10 = new oa0("BACK", 7, 7);
        f11515i = r10;
        oa0 r11 = new oa0("OPEN_SUBPAGE", 8, 8);
        f11516j = r11;
        oa0 r12 = new oa0("PROCEED_DEEP_SCAN", 9, 9);
        f11517k = r12;
        oa0 r13 = new oa0("OPEN_LEARN_MORE_LINK", 10, 10);
        f11518l = r13;
        f11519m = new oa0[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13};
    }

    public oa0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f11520a = r5;
    }

    public static oa0[] values() {
        return (oa0[]) f11519m.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f11520a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(oa0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f11520a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
