package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum fa0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fa0 f4422b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fa0 f4423c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final fa0 f4424d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final fa0 f4425e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final fa0 f4426f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final fa0 f4427g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final fa0 f4428h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final fa0 f4429i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final fa0 f4430j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final fa0 f4431k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final fa0 f4432l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final fa0 f4433m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final fa0 f4434n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final fa0 f4435o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final fa0 f4436p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final fa0 f4437q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final fa0 f4438r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final fa0 f4439s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final fa0 f4440t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final fa0 f4441u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final fa0 f4442v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final fa0 f4443w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final fa0 f4444x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ fa0[] f4445y = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4446a;

    static {
        fa0 r3 = new fa0("SAFE", 0, 0);
        f4422b = r3;
        fa0 r4 = new fa0("DANGEROUS", 1, 1);
        f4423c = r4;
        fa0 r5 = new fa0("UNCOMMON", 2, 2);
        f4424d = r5;
        fa0 r6 = new fa0("POTENTIALLY_UNWANTED", 3, 3);
        f4425e = r6;
        fa0 r7 = new fa0("DANGEROUS_HOST", 4, 4);
        f4426f = r7;
        fa0 r8 = new fa0("UNKNOWN", 5, 5);
        f4427g = r8;
        fa0 r9 = new fa0("PLAY_POLICY_VIOLATION_SEVERE", 6, 6);
        f4428h = r9;
        fa0 r10 = new fa0("PLAY_POLICY_VIOLATION_OTHER", 7, 7);
        f4429i = r10;
        fa0 r11 = new fa0("DANGEROUS_ACCOUNT_COMPROMISE", 8, 8);
        f4430j = r11;
        fa0 r12 = new fa0("PENDING", 9, 9);
        f4431k = r12;
        fa0 r13 = new fa0("PLAY_POLICY_VIOLATION_TREATMENT_ON_DEVICE", 10, 10);
        f4432l = r13;
        fa0 r14 = new fa0("HIGH_RISK_BLOCK", 11, 11);
        f4433m = r14;
        fa0 r15 = new fa0("HIGH_RISK_WARN", 12, 12);
        f4434n = r15;
        fa0 r16 = new fa0("PROBABLY_BAD", 13, 13);
        f4435o = r16;
        fa0 r17 = new fa0("VERDICT_UNSPECIFIED", 14, 15);
        f4436p = r17;
        fa0 r18 = new fa0("VERIFIER_APP_VERIFICATION_FAILED", 15, 16);
        f4437q = r18;
        fa0 r19 = new fa0("VERIFIER_APP_VERIFICATION_INCONCLUSIVE_SYSTEM_ERROR", 16, 18);
        f4438r = r19;
        fa0 r20 = new fa0("VERIFIER_APP_VERIFICATION_INCONCLUSIVE_NETWORK_ERROR", 17, 19);
        f4439s = r20;
        fa0 r21 = new fa0("UNCOMMON_APP", 18, 20);
        f4440t = r21;
        fa0 r22 = new fa0("UNVERIFIED_FEATURE_ONE_INSTALL_ATTEMPT", 19, 21);
        f4441u = r22;
        fa0 r23 = new fa0("DPC_NOT_ALLOWLISTED", 20, 22);
        f4442v = r23;
        fa0 r24 = new fa0("FEATURE_ONE_HARMFUL_CONTENT", 21, 23);
        f4443w = r24;
        fa0 r25 = new fa0("SAFE_VERDICT_STALE", 22, 24);
        f4444x = r25;
        f4445y = new fa0[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25};
    }

    public fa0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f4446a = r5;
    }

    public static fa0 a(int r3) {
        switch(r3) {
            case 0: goto L50;
            case 1: goto L48;
            case 2: goto L46;
            case 3: goto L44;
            case 4: goto L42;
            case 5: goto L40;
            case 6: goto L38;
            case 7: goto L36;
            case 8: goto L34;
            case 9: goto L32;
            case 10: goto L30;
            case 11: goto L28;
            case 12: goto L26;
            case 13: goto L24;
            case 14: goto L3;
            case 15: goto L22;
            case 16: goto L20;
            case 17: goto L3;
            case 18: goto L18;
            case 19: goto L16;
            case 20: goto L14;
            case 21: goto L12;
            case 22: goto L10;
            case 23: goto L8;
            case 24: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return f4444x;
    L8:
        return f4443w;
    L10:
        return f4442v;
    L12:
        return f4441u;
    L14:
        return f4440t;
    L16:
        return f4439s;
    L18:
        return f4438r;
    L20:
        return f4437q;
    L22:
        return f4436p;
    L24:
        return f4435o;
    L26:
        return f4434n;
    L28:
        return f4433m;
    L30:
        return f4432l;
    L32:
        return f4431k;
    L34:
        return f4430j;
    L36:
        return f4429i;
    L38:
        return f4428h;
    L40:
        return f4427g;
    L42:
        return f4426f;
    L44:
        return f4425e;
    L46:
        return f4424d;
    L48:
        return f4423c;
    L50:
        return f4422b;
    }

    public static fa0[] values() {
        return (fa0[]) f4445y.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f4446a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(fa0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f4446a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
