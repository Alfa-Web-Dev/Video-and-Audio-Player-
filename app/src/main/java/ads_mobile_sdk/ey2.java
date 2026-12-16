package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ey2 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ey2 f4182b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ey2 f4183c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ey2 f4184d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ey2[] f4185e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4186a;

    static {
        ey2 r3 = new ey2("EXCESSIVE_BUFFER_TYPE_UNKNOWN", 0, 0);
        ey2 r4 = new ey2("EXCESSIVE_BUFFER_TYPE_PRELOADER_CAP", 1, 1);
        f4182b = r4;
        ey2 r5 = new ey2("EXCESSIVE_BUFFER_TYPE_TOTAL_LIMIT", 2, 2);
        f4183c = r5;
        ey2 r6 = new ey2("UNRECOGNIZED", 3, -1);
        f4184d = r6;
        f4185e = new ey2[]{r3, r4, r5, r6};
    }

    public ey2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f4186a = r5;
    }

    public static ey2[] values() {
        return (ey2[]) f4185e.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f4184d) goto L7;
        return rk1.a();
    L7:
        return this.f4186a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ey2.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f4184d) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
