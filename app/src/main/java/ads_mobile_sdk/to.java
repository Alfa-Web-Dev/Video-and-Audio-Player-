package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum to extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final to f15550b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final to f15551c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final to f15552d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final to f15553e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final to f15554f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final to f15555g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final to f15556h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ to[] f15557i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15558a;

    static {
        to r3 = new to("UNSUPPORTED", 0, 0);
        f15550b = r3;
        to r4 = new to("ARM7", 1, 2);
        f15551c = r4;
        to r5 = new to("X86", 2, 4);
        f15552d = r5;
        to r6 = new to("ARM64", 3, 5);
        f15553e = r6;
        to r7 = new to("X86_64", 4, 6);
        f15554f = r7;
        to r8 = new to("RISCV64", 5, 7);
        f15555g = r8;
        to r9 = new to("UNKNOWN", 6, 999);
        f15556h = r9;
        f15557i = new to[]{r3, r4, r5, r6, r7, r8, r9};
    }

    public to(String r3, int r4, int r5) {
        super(r3, r4);
        this.f15558a = r5;
    }

    public static to a(int r3) {
        if (r3 == 0) goto L30;
        if (r3 == 2) goto L28;
        if (r3 == 999) goto L26;
        if (r3 == 4) goto L24;
        if (r3 == 5) goto L22;
        if (r3 == 6) goto L20;
        if (r3 == 7) goto L18;
        return null;
    L18:
        return f15555g;
    L20:
        return f15554f;
    L22:
        return f15553e;
    L24:
        return f15552d;
    L26:
        return f15556h;
    L28:
        return f15551c;
    L30:
        return f15550b;
    }

    public static to[] values() {
        return (to[]) f15557i.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f15558a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(to.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f15558a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
