package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum nc0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final nc0 f10743b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final nc0 f10744c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final nc0 f10745d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final nc0 f10746e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final nc0 f10747f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final nc0 f10748g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final nc0 f10749h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final nc0 f10750i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ nc0[] f10751j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10752a;

    static {
        nc0 r3 = new nc0("UNKNOWN", 0, 0);
        f10743b = r3;
        nc0 r4 = new nc0("PHISHING_INTERSTITIAL", 1, 1);
        f10744c = r4;
        nc0 r5 = new nc0("CLIENT_SIDE_PHISHING_INTERSTITIAL", 2, 2);
        f10745d = r5;
        nc0 r6 = new nc0("MALWARE_INTERSTITIAL", 3, 3);
        f10746e = r6;
        nc0 r7 = new nc0("UWS_INTERSTITIAL", 4, 4);
        f10747f = r7;
        nc0 r8 = new nc0("BILLING_INTERSTITIAL", 5, 5);
        f10748g = r8;
        nc0 r9 = new nc0("BINARY_MALWARE_DOWNLOAD_WARNING", 6, 6);
        f10749h = r9;
        nc0 r10 = new nc0("SUSPICIOUS_SITE_WARNING", 7, 7);
        f10750i = r10;
        f10751j = new nc0[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    public nc0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f10752a = r5;
    }

    public static nc0[] values() {
        return (nc0[]) f10751j.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f10752a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(nc0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f10752a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
