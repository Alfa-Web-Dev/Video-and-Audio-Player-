package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum rn2 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final rn2 f13904b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final rn2 f13905c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final rn2 f13906d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final rn2 f13907e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final rn2 f13908f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ rn2[] f13909g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13910a;

    static {
        rn2 r3 = new rn2("FILL_DISABLED_REASON_UNKNOWN", 0, 0);
        rn2 r4 = new rn2("FILL_DISABLED_REASON_NO_CAPACITY", 1, 1);
        f13904b = r4;
        rn2 r5 = new rn2("FILL_DISABLED_REASON_CONSENT_NOT_ALLOWED", 2, 2);
        f13905c = r5;
        rn2 r6 = new rn2("FILL_DISABLED_REASON_WEB_PROPERTY_DISABLED", 3, 3);
        f13906d = r6;
        rn2 r7 = new rn2("FILL_DISABLED_REASON_CELLULAR_NETWORK", 4, 4);
        f13907e = r7;
        rn2 r8 = new rn2("UNRECOGNIZED", 5, -1);
        f13908f = r8;
        f13909g = new rn2[]{r3, r4, r5, r6, r7, r8};
    }

    public rn2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f13910a = r5;
    }

    public static rn2[] values() {
        return (rn2[]) f13909g.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f13908f) goto L7;
        return rk1.a();
    L7:
        return this.f13910a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(rn2.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f13908f) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
