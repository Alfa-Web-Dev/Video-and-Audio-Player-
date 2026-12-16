package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum fb0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fb0 f4460b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fb0 f4461c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final fb0 f4462d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final fb0 f4463e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final fb0 f4464f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final fb0 f4465g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final fb0 f4466h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final fb0 f4467i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final fb0 f4468j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final fb0 f4469k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final fb0 f4470l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final fb0 f4471m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final fb0 f4472n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final fb0 f4473o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final fb0 f4474p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final fb0 f4475q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ fb0[] f4476r = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4477a;

    static {
        fb0 r3 = new fb0("UNSPECIFIED", 0, 0);
        f4460b = r3;
        fb0 r4 = new fb0("CMD_DONT_PROCEED", 1, 1);
        f4461c = r4;
        fb0 r5 = new fb0("CMD_PROCEED", 2, 2);
        f4462d = r5;
        fb0 r6 = new fb0("CMD_SHOW_MORE_SECTION", 3, 3);
        f4463e = r6;
        fb0 r7 = new fb0("CMD_OPEN_HELP_CENTER", 4, 4);
        f4464f = r7;
        fb0 r8 = new fb0("CMD_OPEN_DIAGNOSTIC", 5, 5);
        f4465g = r8;
        fb0 r9 = new fb0("CMD_RELOAD", 6, 6);
        f4466h = r9;
        fb0 r10 = new fb0("CMD_OPEN_DATE_SETTINGS", 7, 7);
        f4467i = r10;
        fb0 r11 = new fb0("CMD_OPEN_LOGIN", 8, 8);
        f4468j = r11;
        fb0 r12 = new fb0("CMD_DO_REPORT", 9, 9);
        f4469k = r12;
        fb0 r13 = new fb0("CMD_DONT_REPORT", 10, 10);
        f4470l = r13;
        fb0 r14 = new fb0("CMD_OPEN_REPORTING_PRIVACY", 11, 11);
        f4471m = r14;
        fb0 r15 = new fb0("CMD_OPEN_WHITEPAPER", 12, 12);
        f4472n = r15;
        fb0 r16 = new fb0("CMD_REPORT_PHISHING_ERROR", 13, 13);
        f4473o = r16;
        fb0 r17 = new fb0("CMD_OPEN_ENHANCED_PROTECTION_SETTINGS", 14, 14);
        f4474p = r17;
        fb0 r18 = new fb0("CMD_CLOSE_INTERSTITIAL_WITHOUT_UI", 15, 15);
        f4475q = r18;
        f4476r = new fb0[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18};
    }

    public fb0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f4477a = r5;
    }

    public static fb0 a(int r3) {
        switch(r3) {
            case 0: goto L36;
            case 1: goto L34;
            case 2: goto L32;
            case 3: goto L30;
            case 4: goto L28;
            case 5: goto L26;
            case 6: goto L24;
            case 7: goto L22;
            case 8: goto L20;
            case 9: goto L18;
            case 10: goto L16;
            case 11: goto L14;
            case 12: goto L12;
            case 13: goto L10;
            case 14: goto L8;
            case 15: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return f4475q;
    L8:
        return f4474p;
    L10:
        return f4473o;
    L12:
        return f4472n;
    L14:
        return f4471m;
    L16:
        return f4470l;
    L18:
        return f4469k;
    L20:
        return f4468j;
    L22:
        return f4467i;
    L24:
        return f4466h;
    L26:
        return f4465g;
    L28:
        return f4464f;
    L30:
        return f4463e;
    L32:
        return f4462d;
    L34:
        return f4461c;
    L36:
        return f4460b;
    }

    public static fb0[] values() {
        return (fb0[]) f4476r.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f4477a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(fb0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f4477a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
