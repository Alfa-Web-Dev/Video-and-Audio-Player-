package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum x31 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x31 f18039b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x31 f18040c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x31 f18041d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x31 f18042e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x31 f18043f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x31 f18044g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x31 f18045h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x31 f18046i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x31 f18047j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x31 f18048k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x31 f18049l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ x31[] f18050m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18051a;

    static {
        x31 r3 = new x31("FORMAT_UNKNOWN", 0, 0);
        f18039b = r3;
        x31 r4 = new x31("FORMAT_BANNER", 1, 1);
        f18040c = r4;
        x31 r5 = new x31("FORMAT_INTERSTITIAL", 2, 2);
        f18041d = r5;
        x31 r6 = new x31("FORMAT_REWARDED", 3, 3);
        f18042e = r6;
        x31 r7 = new x31("FORMAT_REWARDED_INTERSTITIAL", 4, 4);
        f18043f = r7;
        x31 r8 = new x31("FORMAT_APP_OPEN", 5, 5);
        f18044g = r8;
        x31 r9 = new x31("FORMAT_NATIVE", 6, 6);
        f18045h = r9;
        x31 r10 = new x31("FORMAT_ICON", 7, 7);
        f18046i = r10;
        x31 r11 = new x31("FORMAT_SWIPEABLE_INTERSTITIAL", 8, 8);
        f18047j = r11;
        x31 r12 = new x31("FORMAT_SQUEEZEBACK", 9, 9);
        f18048k = r12;
        x31 r13 = new x31("UNRECOGNIZED", 10, -1);
        f18049l = r13;
        f18050m = new x31[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13};
    }

    public x31(String r3, int r4, int r5) {
        super(r3, r4);
        this.f18051a = r5;
    }

    public static x31[] values() {
        return (x31[]) f18050m.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f18049l) goto L7;
        return rk1.a();
    L7:
        return this.f18051a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(x31.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f18049l) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
