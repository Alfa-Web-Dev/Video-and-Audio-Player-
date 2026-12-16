package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ax1 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ax1 f783b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ax1 f784c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ax1[] f785d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f786a;

    static {
        ax1 r3 = new ax1("OS_UNKNOWN", 0, 0);
        ax1 r4 = new ax1("OS_ANDROID", 1, 1);
        f783b = r4;
        ax1 r5 = new ax1("OS_IOS", 2, 2);
        ax1 r6 = new ax1("UNRECOGNIZED", 3, -1);
        f784c = r6;
        f785d = new ax1[]{r3, r4, r5, r6};
    }

    public ax1(String r3, int r4, int r5) {
        super(r3, r4);
        this.f786a = r5;
    }

    public static ax1[] values() {
        return (ax1[]) f785d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f784c) goto L7;
        return rk1.a();
    L7:
        return this.f786a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ax1.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f784c) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
