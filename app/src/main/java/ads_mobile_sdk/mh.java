package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum mh extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final mh f10259b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final mh f10260c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final mh f10261d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final mh f10262e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final mh f10263f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final mh f10264g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final mh f10265h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final mh f10266i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final mh f10267j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final mh f10268k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ mh[] f10269l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10270a;

    static {
        mh r3 = new mh("MARKETPLACE_UNSPECIFIED", 0, 0);
        f10259b = r3;
        mh r4 = new mh("MARKETPLACE_NOT_SET", 1, 1);
        f10260c = r4;
        mh r5 = new mh("MARKETPLACE_UNKNOWN", 2, 2);
        f10261d = r5;
        mh r6 = new mh("MARKETPLACE_ERROR", 3, 3);
        f10262e = r6;
        mh r7 = new mh("MARKETPLACE_API_NOT_AVAILABLE", 4, 4);
        f10263f = r7;
        mh r8 = new mh("MARKETPLACE_APPSTORE", 5, 5);
        f10264g = r8;
        mh r9 = new mh("MARKETPLACE_TESTFLIGHT", 6, 6);
        f10265h = r9;
        mh r10 = new mh("MARKETPLACE_ALTERNATE", 7, 7);
        f10266i = r10;
        mh r11 = new mh("MARKETPLACE_WEB", 8, 8);
        f10267j = r11;
        mh r12 = new mh("MARKETPLACE_OTHER", 9, 9);
        f10268k = r12;
        f10269l = new mh[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12};
    }

    public mh(String r3, int r4, int r5) {
        super(r3, r4);
        this.f10270a = r5;
    }

    public static mh[] values() {
        return (mh[]) f10269l.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f10270a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(mh.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f10270a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
