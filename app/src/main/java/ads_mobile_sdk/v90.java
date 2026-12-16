package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum v90 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v90 f16548b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v90 f16549c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ v90[] f16550d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16551a;

    static {
        v90 r3 = new v90("SOURCE_UNSPECIFIED", 0, 0);
        f16548b = r3;
        v90 r4 = new v90("CLIENT_GENERATION", 1, 1);
        f16549c = r4;
        f16550d = new v90[]{r3, r4};
    }

    public v90(String r3, int r4, int r5) {
        super(r3, r4);
        this.f16551a = r5;
    }

    public static v90[] values() {
        return (v90[]) f16550d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f16551a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(v90.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f16551a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
