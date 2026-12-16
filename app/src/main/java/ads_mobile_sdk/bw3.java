package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum bw3 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bw3 f1557b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bw3 f1558c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final bw3 f1559d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final bw3 f1560e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final bw3 f1561f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final bw3 f1562g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final bw3 f1563h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final bw3 f1564i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final bw3 f1565j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final bw3 f1566k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final bw3 f1567l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final bw3 f1568m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final bw3 f1569n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ bw3[] f1570o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1571a;

    static {
        bw3 r3 = new bw3("STATUS_UNKNOWN", 0, 0);
        f1557b = r3;
        bw3 r4 = new bw3("STATUS_UPDATE_PROGRAM_BYTECODE", 1, 1);
        f1558c = r4;
        bw3 r5 = new bw3("STATUS_UPDATE_VM_AND_PROGRAM_BYTECODE", 2, 2);
        f1559d = r5;
        bw3 r6 = new bw3("STATUS_NO_UPDATE", 3, 3);
        f1560e = r6;
        bw3 r7 = new bw3("STATUS_FAILURE_ARCHITECTURE_NOT_SUPPORTED", 4, 4);
        f1561f = r7;
        bw3 r8 = new bw3("STATUS_FAILURE_INVALID_RESPONSE_DECODE_FAILURE", 5, 5);
        f1562g = r8;
        bw3 r9 = new bw3("STATUS_FAILURE_INVALID_RESPONSE_HTTP_ERROR", 6, 6);
        f1563h = r9;
        bw3 r10 = new bw3("STATUS_FAILURE_INVALID_RESPONSE_EMPTY_BYTECODE", 7, 7);
        f1564i = r10;
        bw3 r11 = new bw3("STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR", 8, 8);
        f1565j = r11;
        bw3 r12 = new bw3("STATUS_FAILURE_INVALID_RESPONSE_PROTO_ERROR_NPE", 9, 9);
        f1566k = r12;
        bw3 r13 = new bw3("STATUS_FAILURE_INVALID_RESPONSE_PROGRAM_VALIDATION_FAILED", 10, 10);
        f1567l = r13;
        bw3 r14 = new bw3("STATUS_FAILURE_INVALID_RESPONSE_SIGNATURE_VALIDATION_FAILED", 11, 11);
        f1568m = r14;
        bw3 r15 = new bw3("STATUS_FAILURE_INVALID_RESPONSE_HTTP_RUNTIME_EXCEPTION", 12, 12);
        f1569n = r15;
        f1570o = new bw3[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15};
    }

    public bw3(String r3, int r4, int r5) {
        super(r3, r4);
        this.f1571a = r5;
    }

    public static bw3 a(int r3) {
        switch(r3) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L8;
            case 12: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return f1569n;
    L8:
        return f1568m;
    L10:
        return f1567l;
    L12:
        return f1566k;
    L14:
        return f1565j;
    L16:
        return f1564i;
    L18:
        return f1563h;
    L20:
        return f1562g;
    L22:
        return f1561f;
    L24:
        return f1560e;
    L26:
        return f1559d;
    L28:
        return f1558c;
    L30:
        return f1557b;
    }

    public static bw3[] values() {
        return (bw3[]) f1570o.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f1571a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(bw3.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f1571a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
