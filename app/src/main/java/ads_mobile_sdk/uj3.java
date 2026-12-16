package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum uj3 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final uj3 f16128b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final uj3 f16129c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ uj3[] f16130d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16131a;

    static {
        uj3 r3 = new uj3("VIDEO_AUTO_PLAY_START_TIME_UNKNOWN", 0, 0);
        uj3 r4 = new uj3("VIDEO_AUTO_PLAY_START_TIME_ONE_PIXEL", 1, 1);
        uj3 r5 = new uj3("VIDEO_AUTO_PLAY_START_TIME_AD_SETTLED", 2, 2);
        f16128b = r5;
        uj3 r6 = new uj3("UNRECOGNIZED", 3, -1);
        f16129c = r6;
        f16130d = new uj3[]{r3, r4, r5, r6};
    }

    public uj3(String r3, int r4, int r5) {
        super(r3, r4);
        this.f16131a = r5;
    }

    public static uj3 a(String r3) {
        return (uj3) Enum.valueOf(uj3.class, r3);
    }

    public static uj3[] values() {
        return (uj3[]) f16130d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f16129c) goto L7;
        return rk1.a();
    L7:
        return this.f16131a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(uj3.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f16129c) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
