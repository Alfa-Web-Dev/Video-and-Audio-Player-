package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum a41 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a41 f123b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a41 f124c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a41[] f125d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f126a;

    static {
        a41 r3 = new a41("OS_UNKNOWN", 0, 0);
        a41 r4 = new a41("OS_ANDROID", 1, 1);
        f123b = r4;
        a41 r5 = new a41("OS_IOS", 2, 2);
        a41 r6 = new a41("UNRECOGNIZED", 3, -1);
        f124c = r6;
        f125d = new a41[]{r3, r4, r5, r6};
    }

    public a41(String r3, int r4, int r5) {
        super(r3, r4);
        this.f126a = r5;
    }

    public static a41[] values() {
        return (a41[]) f125d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f124c) goto L7;
        return rk1.a();
    L7:
        return this.f126a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(a41.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f124c) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
