package ads_mobile_sdk;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ku extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ku f8900b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ku f8901c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ku f8902d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ku f8903e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ku f8904f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ku f8905g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ku f8906h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ku f8907i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ku f8908j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ku f8909k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ku f8910l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ku f8911m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ku f8912n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ku f8913o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ku f8914p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ku f8915q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ku f8916r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ku f8917s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ku f8918t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ku f8919u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ku f8920v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ku f8921w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final ku f8922x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ ku[] f8923y = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8924a;

    static {
        ku r3 = new ku("NO_ERROR", 0, 0);
        f8900b = r3;
        ku r4 = new ku("ADAPTER_CREATION_FAILURE", 1, 1);
        f8901c = r4;
        ku r5 = new ku("SIGNAL_COLLECTION_FAILURE", 2, 2);
        f8902d = r5;
        ku r6 = new ku("SIGNAL_COLLECTION_TIMEOUT", 3, 3);
        f8903e = r6;
        ku r7 = new ku("UNKNOWN_ERROR", 4, 4);
        f8904f = r7;
        ku r8 = new ku("ADAPTER_PROTOCOL_CONFORMANCE_FAILURE", 5, 5);
        f8905g = r8;
        ku r9 = new ku("COLLECTOR_FUNCTION_TIMEDOUT", 6, 100);
        f8906h = r9;
        ku r10 = new ku("COLLECTOR_NOT_REGISTERED", 7, 101);
        f8907i = r10;
        ku r11 = new ku("INVALID_COLLECTOR_ID", 8, 102);
        f8908j = r11;
        ku r12 = new ku("UNKNOWN_COLLECTOR", 9, 103);
        f8909k = r12;
        ku r13 = new ku("COLLECTOR_THROTTLED", 10, 104);
        f8910l = r13;
        ku r14 = new ku("INVALID_COLLECTOR_FUNCTION", 11, 105);
        f8911m = r14;
        ku r15 = new ku("COLLECTOR_FUNCTION_REJECTED", 12, 106);
        f8912n = r15;
        ku r16 = new ku("COLLECTOR_FUNCTION_FAILED", 13, 107);
        f8913o = r16;
        ku r17 = new ku("SIGNAL_EXCEEDS_MAX_LENGTH", 14, 108);
        f8914p = r17;
        ku r18 = new ku("COLLECTOR_SCRIPT_LOAD_FAILED", 15, 109);
        f8915q = r18;
        ku r19 = new ku("UNDEFINED_PROVIDER", 16, 110);
        f8916r = r19;
        ku r20 = new ku("INVALID_PROVIDER_TYPE", 17, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
        f8917s = r20;
        ku r21 = new ku("SIGNAL_NULL_OR_UNDEFINED", 18, 111);
        f8918t = r21;
        ku r22 = new ku("SIGNAL_INVALID_TYPE", 19, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
        f8919u = r22;
        ku r23 = new ku("COLLECTOR_ENDPOINT_LOAD_FAILED", 20, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE);
        f8920v = r23;
        ku r24 = new ku("URL_PARAM_SECURE_SIGNALS_PARSING_FAILED", 21, 200);
        f8921w = r24;
        ku r25 = new ku("URL_PARAM_SECURE_SIGNALS_JSON_PARSING_FAILED", 22, 201);
        f8922x = r25;
        f8923y = new ku[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25};
    }

    public ku(String r3, int r4, int r5) {
        super(r3, r4);
        this.f8924a = r5;
    }

    public static ku a(int r3) {
        if (r3 == 200) goto L65;
        if (r3 == 201) goto L63;
        if (r3 == 0) goto L61;
        if (r3 == 1) goto L59;
        if (r3 == 2) goto L57;
        if (r3 == 3) goto L55;
        if (r3 == 4) goto L53;
        if (r3 == 5) goto L51;
        switch(r3) {
            case 100: goto L49;
            case 101: goto L47;
            case 102: goto L45;
            case 103: goto L43;
            case 104: goto L41;
            case 105: goto L39;
            case 106: goto L37;
            case 107: goto L35;
            case 108: goto L33;
            case 109: goto L31;
            case 110: goto L29;
            case 111: goto L27;
            case 112: goto L25;
            case 113: goto L23;
            case 114: goto L21;
            default: goto L18;
        };
    L18:
        return null;
    L21:
        return f8920v;
    L23:
        return f8919u;
    L25:
        return f8917s;
    L27:
        return f8918t;
    L29:
        return f8916r;
    L31:
        return f8915q;
    L33:
        return f8914p;
    L35:
        return f8913o;
    L37:
        return f8912n;
    L39:
        return f8911m;
    L41:
        return f8910l;
    L43:
        return f8909k;
    L45:
        return f8908j;
    L47:
        return f8907i;
    L49:
        return f8906h;
    L51:
        return f8905g;
    L53:
        return f8904f;
    L55:
        return f8903e;
    L57:
        return f8902d;
    L59:
        return f8901c;
    L61:
        return f8900b;
    L63:
        return f8922x;
    L65:
        return f8921w;
    }

    public static ku[] values() {
        return (ku[]) f8923y.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f8924a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ku.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f8924a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
