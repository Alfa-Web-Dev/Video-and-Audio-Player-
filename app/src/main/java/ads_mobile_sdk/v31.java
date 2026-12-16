package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum v31 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v31 f16458b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v31 f16459c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v31 f16460d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ v31[] f16461e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16462a;

    static {
        v31 r3 = new v31("CONTENT_PROVIDER_TYPE_NONE", 0, 0);
        v31 r4 = new v31("CONTENT_PROVIDER_TYPE_EARLY_INIT", 1, 1);
        f16458b = r4;
        v31 r5 = new v31("CONTENT_PROVIDER_TYPE_EARLY_INIT_WITH_WEBVIEW", 2, 2);
        f16459c = r5;
        v31 r6 = new v31("UNRECOGNIZED", 3, -1);
        f16460d = r6;
        f16461e = new v31[]{r3, r4, r5, r6};
    }

    public v31(String r3, int r4, int r5) {
        super(r3, r4);
        this.f16462a = r5;
    }

    public static v31[] values() {
        return (v31[]) f16461e.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f16460d) goto L7;
        return rk1.a();
    L7:
        return this.f16462a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(v31.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f16460d) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
