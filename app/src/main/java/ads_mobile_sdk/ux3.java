package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ux3 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ux3 f16365b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ux3 f16366c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ux3 f16367d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ux3 f16368e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ux3[] f16369f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16370a;

    static {
        ux3 r3 = new ux3("VIDEO_AUTO_PLAY_START_TIME_UNKNOWN", 0, 0);
        f16365b = r3;
        ux3 r4 = new ux3("VIDEO_AUTO_PLAY_START_TIME_ONE_PIXEL", 1, 1);
        f16366c = r4;
        ux3 r5 = new ux3("VIDEO_AUTO_PLAY_START_TIME_AD_SETTLED", 2, 2);
        f16367d = r5;
        ux3 r6 = new ux3("UNRECOGNIZED", 3, -1);
        f16368e = r6;
        f16369f = new ux3[]{r3, r4, r5, r6};
    }

    public ux3(String r3, int r4, int r5) {
        super(r3, r4);
        this.f16370a = r5;
    }

    public static ux3[] values() {
        return (ux3[]) f16369f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f16368e) goto L7;
        return rk1.a();
    L7:
        return this.f16370a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ux3.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f16368e) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
