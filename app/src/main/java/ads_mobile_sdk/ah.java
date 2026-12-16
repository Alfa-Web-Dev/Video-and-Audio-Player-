package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ah extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ah f480b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ah f481c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ah f482d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ah f483e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ah f484f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ah f485g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ah f486h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ah f487i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ah f488j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ah f489k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ ah[] f490l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f491a;

    static {
        ah r3 = new ah("DEVICE_IDENTIFIER_NO_ID", 0, 0);
        f480b = r3;
        ah r4 = new ah("DEVICE_IDENTIFIER_APP_SPECIFIC_ID", 1, 1);
        f481c = r4;
        ah r5 = new ah("DEVICE_IDENTIFIER_GLOBAL_ID", 2, 2);
        f482d = r5;
        ah r6 = new ah("DEVICE_IDENTIFIER_ADVERTISER_ID", 3, 3);
        f483e = r6;
        ah r7 = new ah("DEVICE_IDENTIFIER_ADVERTISER_ID_UNHASHED", 4, 4);
        f484f = r7;
        ah r8 = new ah("DEVICE_IDENTIFIER_ANDROID_AD_ID", 5, 5);
        f485g = r8;
        ah r9 = new ah("DEVICE_IDENTIFIER_GFIBER_ADVERTISING_ID", 6, 6);
        f486h = r9;
        ah r10 = new ah("DEVICE_IDENTIFIER_PER_APP_ID", 7, 7);
        f487i = r10;
        ah r11 = new ah("DEVICE_IDENTIFIER_PER_APP_ID_V2", 8, 8);
        f488j = r11;
        ah r12 = new ah("DEVICE_IDENTIFIER_CONNECTED_TV_IFA", 9, 9);
        f489k = r12;
        f490l = new ah[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12};
    }

    public ah(String r3, int r4, int r5) {
        super(r3, r4);
        this.f491a = r5;
    }

    public static ah[] values() {
        return (ah[]) f490l.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f491a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ah.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f491a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
