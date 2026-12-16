package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum b41 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b41 f887b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b41 f888c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b41 f889d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b41 f890e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b41[] f891f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f892a;

    static {
        b41 r3 = new b41("PROCESS_STATE_UNKNOWN", 0, 0);
        f887b = r3;
        b41 r4 = new b41("PROCESS_STATE_FOREGROUND", 1, 1);
        f888c = r4;
        b41 r5 = new b41("PROCESS_STATE_BACKGROUND", 2, 2);
        f889d = r5;
        b41 r6 = new b41("UNRECOGNIZED", 3, -1);
        f890e = r6;
        f891f = new b41[]{r3, r4, r5, r6};
    }

    public b41(String r3, int r4, int r5) {
        super(r3, r4);
        this.f892a = r5;
    }

    public static b41[] values() {
        return (b41[]) f891f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f890e) goto L7;
        return rk1.a();
    L7:
        return this.f892a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(b41.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f890e) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
