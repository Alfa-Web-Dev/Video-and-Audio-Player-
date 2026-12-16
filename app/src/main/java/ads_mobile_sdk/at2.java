package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum at2 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final at2 f703b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final at2 f704c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final at2 f705d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final at2 f706e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final at2 f707f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final at2 f708g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final at2 f709h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final at2 f710i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final at2 f711j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final at2 f712k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final at2 f713l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final at2 f714m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final at2 f715n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final at2 f716o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final at2 f717p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ at2[] f718q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f719a;

    static {
        at2 r3 = new at2("USER_POPULATION_UNSPECIFIED", 0, 0);
        f703b = r3;
        at2 r4 = new at2("CARTER_SB_CHROME_INTERSTITIAL", 1, 1);
        f704c = r4;
        at2 r5 = new at2("GMAIL_PHISHY_JOURNEY", 2, 2);
        f705d = r5;
        at2 r6 = new at2("DOWNLOAD_RELATED_POPULATION_MIN", 3, 1000);
        f706e = r6;
        at2 r7 = new at2("RISKY_DOWNLOADER", 4, 1001);
        f707f = r7;
        at2 r8 = new at2("INFREQUENT_DOWNLOADER", 5, 1002);
        f708g = r8;
        at2 r9 = new at2("REGULAR_DOWNLOADER", 6, 1003);
        f709h = r9;
        at2 r10 = new at2("BOTLIKE_DOWNLOADER", 7, 1004);
        f710i = r10;
        at2 r11 = new at2("DOCUMENT_DOWNLOADER", 8, 1005);
        f711j = r11;
        at2 r12 = new at2("HIGHLY_TECHNICAL_DOWNLOADER", 9, 1006);
        f712k = r12;
        at2 r13 = new at2("LOW_DOWNLOAD_WARNING_CLICK_THROUGH_RATE", 10, 1007);
        f713l = r13;
        at2 r14 = new at2("HIGH_DOWNLOAD_WARNING_CLICK_THROUGH_RATE", 11, 1008);
        f714m = r14;
        at2 r15 = new at2("SPAM_PING_SENDER", 12, 1009);
        f715n = r15;
        at2 r16 = new at2("RFA_TRUSTED", 13, 1010);
        f716o = r16;
        at2 r17 = new at2("DOWNLOAD_RELATED_POPULATION_MAX", 14, 1999);
        f717p = r17;
        f718q = new at2[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17};
    }

    public at2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f719a = r5;
    }

    public static at2 a(int r3) {
        if (r3 == 0) goto L41;
        if (r3 == 1) goto L39;
        if (r3 == 2) goto L37;
        if (r3 == 1999) goto L35;
        switch(r3) {
            case 1000: goto L33;
            case 1001: goto L31;
            case 1002: goto L29;
            case 1003: goto L27;
            case 1004: goto L25;
            case 1005: goto L23;
            case 1006: goto L21;
            case 1007: goto L19;
            case 1008: goto L17;
            case 1009: goto L15;
            case 1010: goto L13;
            default: goto L10;
        };
    L10:
        return null;
    L13:
        return f716o;
    L15:
        return f715n;
    L17:
        return f714m;
    L19:
        return f713l;
    L21:
        return f712k;
    L23:
        return f711j;
    L25:
        return f710i;
    L27:
        return f709h;
    L29:
        return f708g;
    L31:
        return f707f;
    L33:
        return f706e;
    L35:
        return f717p;
    L37:
        return f705d;
    L39:
        return f704c;
    L41:
        return f703b;
    }

    public static at2[] values() {
        return (at2[]) f718q.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f719a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(at2.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f719a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
