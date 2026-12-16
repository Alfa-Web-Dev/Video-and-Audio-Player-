package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum eq2 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final eq2 f4024b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final eq2 f4025c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final eq2 f4026d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final eq2 f4027e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ eq2[] f4028f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4029a;

    static {
        eq2 r3 = new eq2("MISS_REASON_UNKNOWN", 0, 0);
        eq2 r4 = new eq2("MISS_REASON_EMPTY", 1, 1);
        f4024b = r4;
        eq2 r5 = new eq2("MISS_REASON_EXPIRED", 2, 2);
        f4025c = r5;
        eq2 r6 = new eq2("MISS_REASON_CORRUPTED", 3, 3);
        f4026d = r6;
        eq2 r7 = new eq2("UNRECOGNIZED", 4, -1);
        f4027e = r7;
        f4028f = new eq2[]{r3, r4, r5, r6, r7};
    }

    public eq2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f4029a = r5;
    }

    public static eq2[] values() {
        return (eq2[]) f4028f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f4027e) goto L7;
        return rk1.a();
    L7:
        return this.f4029a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(eq2.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f4027e) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
