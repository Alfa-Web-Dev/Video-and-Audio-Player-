package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum z31 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z31 f19642b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z31 f19643c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z31 f19644d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z31 f19645e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z31[] f19646f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19647a;

    static {
        z31 r3 = new z31("JS_RUNTIME_UNSPECIFIED", 0, 0);
        f19642b = r3;
        z31 r4 = new z31("JS_RUNTIME_WEBVIEW", 1, 1);
        f19643c = r4;
        z31 r5 = new z31("JS_RUNTIME_SANDBOX", 2, 2);
        f19644d = r5;
        z31 r6 = new z31("UNRECOGNIZED", 3, -1);
        f19645e = r6;
        f19646f = new z31[]{r3, r4, r5, r6};
    }

    public z31(String r3, int r4, int r5) {
        super(r3, r4);
        this.f19647a = r5;
    }

    public static z31[] values() {
        return (z31[]) f19646f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f19645e) goto L7;
        return rk1.a();
    L7:
        return this.f19647a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(z31.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f19645e) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
