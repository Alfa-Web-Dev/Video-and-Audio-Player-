package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum aa0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final aa0 f239b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final aa0 f240c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final aa0 f241d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final aa0 f242e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final aa0 f243f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final aa0 f244g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ aa0[] f245h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f246a;

    static {
        aa0 r3 = new aa0("UNSPECIFIED", 0, 0);
        f239b = r3;
        aa0 r4 = new aa0("TAILORED_WARNING_CT_BASE", 1, 1);
        f240c = r4;
        aa0 r5 = new aa0("TAILORED_WARNING_CT", 2, 2);
        f241d = r5;
        aa0 r6 = new aa0("TAILORED_WARNING_CT_ACCOUNT_INFO", 3, 3);
        f242e = r6;
        aa0 r7 = new aa0("TAILORED_WARNING_SUSPICIOUS_BASE", 4, 4);
        f243f = r7;
        aa0 r8 = new aa0("TAILORED_WARNING_SUSPICIOUS", 5, 5);
        f244g = r8;
        f245h = new aa0[]{r3, r4, r5, r6, r7, r8};
    }

    public aa0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f246a = r5;
    }

    public static aa0[] values() {
        return (aa0[]) f245h.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f246a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(aa0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f246a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
