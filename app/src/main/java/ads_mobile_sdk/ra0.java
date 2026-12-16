package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ra0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ra0 f13593b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ra0 f13594c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ra0 f13595d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ra0 f13596e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ra0 f13597f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ra0 f13598g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ra0[] f13599h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13600a;

    static {
        ra0 r3 = new ra0("SURFACE_UNSPECIFIED", 0, 0);
        f13593b = r3;
        ra0 r4 = new ra0("BUBBLE_MAINPAGE", 1, 1);
        f13594c = r4;
        ra0 r5 = new ra0("BUBBLE_SUBPAGE", 2, 2);
        f13595d = r5;
        ra0 r6 = new ra0("DOWNLOADS_PAGE", 3, 3);
        f13596e = r6;
        ra0 r7 = new ra0("DOWNLOAD_PROMPT", 4, 4);
        f13597f = r7;
        ra0 r8 = new ra0("DOWNLOAD_NOTIFICATION", 5, 5);
        f13598g = r8;
        f13599h = new ra0[]{r3, r4, r5, r6, r7, r8};
    }

    public ra0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f13600a = r5;
    }

    public static ra0[] values() {
        return (ra0[]) f13599h.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f13600a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ra0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f13600a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
