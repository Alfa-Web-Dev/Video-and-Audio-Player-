package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum si extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final si f14521b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final si f14522c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final si f14523d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final si f14524e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final si f14525f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ si[] f14526g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14527a;

    static {
        si r3 = new si("UNKNOWN_PROTO", 0, 0);
        f14521b = r3;
        si r4 = new si("AFMA_SIGNALS", 1, 1);
        f14522c = r4;
        si r5 = new si("UNITY_SIGNALS", 2, 2);
        f14523d = r5;
        si r6 = new si("PARTNER_SIGNALS", 3, 3);
        f14524e = r6;
        si r7 = new si("FALLBACK_SIGNALS", 4, 4);
        f14525f = r7;
        f14526g = new si[]{r3, r4, r5, r6, r7};
    }

    public si(String r3, int r4, int r5) {
        super(r3, r4);
        this.f14527a = r5;
    }

    public static si[] values() {
        return (si[]) f14526g.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f14527a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(si.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f14527a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
