package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum zw1 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zw1 f20254b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zw1 f20255c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final zw1 f20256d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zw1 f20257e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final zw1 f20258f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final zw1 f20259g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final zw1 f20260h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final zw1 f20261i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final zw1 f20262j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final zw1 f20263k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final zw1 f20264l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ zw1[] f20265m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20266a;

    static {
        zw1 r3 = new zw1("FORMAT_UNKNOWN", 0, 0);
        f20254b = r3;
        zw1 r4 = new zw1("FORMAT_BANNER", 1, 1);
        f20255c = r4;
        zw1 r5 = new zw1("FORMAT_INTERSTITIAL", 2, 2);
        f20256d = r5;
        zw1 r6 = new zw1("FORMAT_REWARDED", 3, 3);
        f20257e = r6;
        zw1 r7 = new zw1("FORMAT_REWARDED_INTERSTITIAL", 4, 4);
        f20258f = r7;
        zw1 r8 = new zw1("FORMAT_APP_OPEN", 5, 5);
        f20259g = r8;
        zw1 r9 = new zw1("FORMAT_NATIVE", 6, 6);
        f20260h = r9;
        zw1 r10 = new zw1("FORMAT_ICON", 7, 7);
        f20261i = r10;
        zw1 r11 = new zw1("FORMAT_SWIPEABLE_INTERSTITIAL", 8, 8);
        f20262j = r11;
        zw1 r12 = new zw1("FORMAT_SQUEEZEBACK", 9, 9);
        f20263k = r12;
        zw1 r13 = new zw1("UNRECOGNIZED", 10, -1);
        f20264l = r13;
        f20265m = new zw1[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13};
    }

    public zw1(String r3, int r4, int r5) {
        super(r3, r4);
        this.f20266a = r5;
    }

    public static zw1[] values() {
        return (zw1[]) f20265m.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f20264l) goto L7;
        return rk1.a();
    L7:
        return this.f20266a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(zw1.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f20264l) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
