package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum wg extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wg f17656b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final wg f17657c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wg f17658d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final wg f17659e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final wg f17660f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final wg f17661g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final wg f17662h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ wg[] f17663i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17664a;

    static {
        wg r3 = new wg("DEBUGGER_STATE_UNSPECIFIED", 0, 0);
        f17656b = r3;
        wg r4 = new wg("DEBUGGER_STATE_NOT_INSTALLED", 1, 1);
        f17657c = r4;
        wg r5 = new wg("DEBUGGER_STATE_INSTALLED", 2, 2);
        f17658d = r5;
        wg r6 = new wg("DEBUGGER_STATE_ACTIVE", 3, 3);
        f17659e = r6;
        wg r7 = new wg("DEBUGGER_STATE_ENVVAR", 4, 4);
        f17660f = r7;
        wg r8 = new wg("DEBUGGER_STATE_MACHPORT", 5, 5);
        f17661g = r8;
        wg r9 = new wg("DEBUGGER_STATE_ENVVAR_MACHPORT", 6, 6);
        f17662h = r9;
        f17663i = new wg[]{r3, r4, r5, r6, r7, r8, r9};
    }

    public wg(String r3, int r4, int r5) {
        super(r3, r4);
        this.f17664a = r5;
    }

    public static wg[] values() {
        return (wg[]) f17663i.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f17664a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(wg.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f17664a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
