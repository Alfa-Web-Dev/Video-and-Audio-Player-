package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum v91 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v91 f16552b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v91 f16553c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v91 f16554d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v91 f16555e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v91 f16556f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final v91 f16557g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v91 f16558h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final v91 f16559i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ v91[] f16560j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16561a;

    static {
        v91 r3 = new v91("UNKNOWN_HOST_TYPE", 0, 0);
        f16552b = r3;
        v91 r4 = new v91("GMA", 1, 1);
        f16553c = r4;
        v91 r5 = new v91("YOUTUBE", 2, 2);
        f16554d = r5;
        v91 r6 = new v91("GPAY", 3, 3);
        f16555e = r6;
        v91 r7 = new v91("IMA", 4, 4);
        f16556f = r7;
        v91 r8 = new v91("PAL", 5, 5);
        f16557g = r8;
        v91 r9 = new v91("MAPS", 6, 6);
        f16558h = r9;
        v91 r10 = new v91("UNRECOGNIZED", 7, -1);
        f16559i = r10;
        f16560j = new v91[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    public v91(String r3, int r4, int r5) {
        super(r3, r4);
        this.f16561a = r5;
    }

    public static v91 a(int r3) {
        switch(r3) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return f16558h;
    L8:
        return f16557g;
    L10:
        return f16556f;
    L12:
        return f16555e;
    L14:
        return f16554d;
    L16:
        return f16553c;
    L18:
        return f16552b;
    }

    public static v91[] values() {
        return (v91[]) f16560j.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f16559i) goto L7;
        return rk1.a();
    L7:
        return this.f16561a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(v91.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f16559i) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
