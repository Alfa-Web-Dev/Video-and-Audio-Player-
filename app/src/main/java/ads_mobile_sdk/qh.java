package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum qh extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final qh f13043b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final qh f13044c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final qh f13045d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final qh f13046e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final qh f13047f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final qh f13048g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final qh f13049h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final qh f13050i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final qh f13051j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ qh[] f13052k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13053a;

    static {
        qh r3 = new qh("NETWORK_INTERFACE_UNSPECIFIED", 0, 0);
        f13043b = r3;
        qh r4 = new qh("NETWORK_INTERFACE_NOT_SET", 1, 1);
        f13044c = r4;
        qh r5 = new qh("NETWORK_INTERFACE_ERROR", 2, 2);
        f13045d = r5;
        qh r6 = new qh("NETWORK_INTERFACE_WIFI", 3, 3);
        f13046e = r6;
        qh r7 = new qh("NETWORK_INTERFACE_CELLULAR", 4, 4);
        f13047f = r7;
        qh r8 = new qh("NETWORK_INTERFACE_ETHERNET", 5, 5);
        f13048g = r8;
        qh r9 = new qh("NETWORK_INTERFACE_LOOPBACK", 6, 6);
        f13049h = r9;
        qh r10 = new qh("NETWORK_INTERFACE_OTHER", 7, 7);
        f13050i = r10;
        qh r11 = new qh("NETWORK_INTERFACE_NO_CONNECTION", 8, 8);
        f13051j = r11;
        f13052k = new qh[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
    }

    public qh(String r3, int r4, int r5) {
        super(r3, r4);
        this.f13053a = r5;
    }

    public static qh[] values() {
        return (qh[]) f13052k.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f13053a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(qh.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f13053a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
