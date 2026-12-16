package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum sn2 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sn2 f14626b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sn2 f14627c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sn2 f14628d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final sn2 f14629e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final sn2 f14630f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final sn2 f14631g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final sn2 f14632h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final sn2 f14633i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ sn2[] f14634j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14635a;

    static {
        sn2 r3 = new sn2("CLEAR_REASON_UNKNOWN", 0, 0);
        sn2 r4 = new sn2("CLEAR_REASON_CONSENT_DENIED", 1, 1);
        f14626b = r4;
        sn2 r5 = new sn2("CLEAR_REASON_CONSENT_ALLOWLIST_CHANGED", 2, 2);
        f14627c = r5;
        sn2 r6 = new sn2("CLEAR_REASON_CONSENT_HASH_CHANGED", 3, 3);
        f14628d = r6;
        sn2 r7 = new sn2("CLEAR_REASON_PACKAGE_NAME_CHANGE", 4, 4);
        f14629e = r7;
        sn2 r8 = new sn2("CLEAR_REASON_VERSION_CODE_CHANGE", 5, 5);
        f14630f = r8;
        sn2 r9 = new sn2("CLEAR_REASON_DEVICE_MODEL_CHANGE", 6, 6);
        f14631g = r9;
        sn2 r10 = new sn2("CLEAR_REASON_API_VERSION_CHANGE", 7, 7);
        f14632h = r10;
        sn2 r11 = new sn2("UNRECOGNIZED", 8, -1);
        f14633i = r11;
        f14634j = new sn2[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
    }

    public sn2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f14635a = r5;
    }

    public static sn2[] values() {
        return (sn2[]) f14634j.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f14633i) goto L7;
        return rk1.a();
    L7:
        return this.f14635a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(sn2.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f14633i) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
