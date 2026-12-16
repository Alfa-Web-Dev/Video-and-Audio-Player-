package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum fy2 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fy2 f5199b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fy2 f5200c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final fy2 f5201d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final fy2 f5202e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final fy2 f5203f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final fy2 f5204g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final fy2 f5205h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ fy2[] f5206i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5207a;

    static {
        fy2 r3 = new fy2("VIOLATION_REASON_UNKNOWN", 0, 0);
        fy2 r4 = new fy2("VIOLATION_REASON_POLLED_IN_CALLBACK", 1, 1);
        f5199b = r4;
        fy2 r5 = new fy2("VIOLATION_REASON_EXCESSIVE_BUFFER", 2, 2);
        f5200c = r5;
        fy2 r6 = new fy2("VIOLATION_REASON_STARTED_OR_STOPPED_IN_FAILED_CALLBACK", 3, 3);
        f5201d = r6;
        fy2 r7 = new fy2("VIOLATION_REASON_EXCESSIVE_AVAILABILITY_CHECKS", 4, 4);
        f5202e = r7;
        fy2 r8 = new fy2("VIOLATION_REASON_RAPID_REINITIALIZATION", 5, 5);
        f5203f = r8;
        fy2 r9 = new fy2("VIOLATION_REASON_HELD_TOO_LONG_AFTER_POLL", 6, 6);
        f5204g = r9;
        fy2 r10 = new fy2("UNRECOGNIZED", 7, -1);
        f5205h = r10;
        f5206i = new fy2[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    public fy2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f5207a = r5;
    }

    public static fy2[] values() {
        return (fy2[]) f5206i.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f5205h) goto L7;
        return rk1.a();
    L7:
        return this.f5207a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(fy2.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f5205h) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
