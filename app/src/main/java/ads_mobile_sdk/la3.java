package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum la3 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final la3 f9252b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final la3 f9253c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ la3[] f9254d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9255a;

    static {
        la3 r3 = new la3("REQUEST_TYPE_UNKNOWN", 0, 0);
        la3 r4 = new la3("REQUEST_TYPE_ADX", 1, 1);
        f9252b = r4;
        la3 r5 = new la3("REQUEST_TYPE_ADMOB", 2, 2);
        la3 r6 = new la3("REQUEST_TYPE_AD_MANAGER", 3, 3);
        la3 r7 = new la3("REQUEST_TYPE_SCAR", 4, 6);
        la3 r8 = new la3("UNRECOGNIZED", 5, -1);
        f9253c = r8;
        f9254d = new la3[]{r3, r4, r5, r6, r7, r8};
    }

    public la3(String r3, int r4, int r5) {
        super(r3, r4);
        this.f9255a = r5;
    }

    public static la3[] values() {
        return (la3[]) f9254d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f9253c) goto L7;
        return rk1.a();
    L7:
        return this.f9255a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(la3.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f9253c) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
