package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ch extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ch f2024b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ch f2025c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ch[] f2026d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2027a;

    static {
        ch r3 = new ch("FALLBACK_NONE", 0, 0);
        f2024b = r3;
        ch r4 = new ch("FALLBACK_TIMEOUT", 1, 1);
        f2025c = r4;
        f2026d = new ch[]{r3, r4};
    }

    public ch(String r3, int r4, int r5) {
        super(r3, r4);
        this.f2027a = r5;
    }

    public static ch[] values() {
        return (ch[]) f2026d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f2027a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ch.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f2027a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
