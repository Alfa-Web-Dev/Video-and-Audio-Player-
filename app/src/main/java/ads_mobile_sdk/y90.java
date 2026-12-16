package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum y90 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y90 f18872b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y90 f18873c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y90 f18874d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y90 f18875e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y90[] f18876f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18877a;

    static {
        y90 r3 = new y90("UNKNOWN", 0, 0);
        f18872b = r3;
        y90 r4 = new y90("UNAVAILABLE", 1, 1);
        f18873c = r4;
        y90 r5 = new y90("NOT_MANAGED", 2, 2);
        f18874d = r5;
        y90 r6 = new y90("ENTERPRISE_MANAGED", 3, 3);
        f18875e = r6;
        f18876f = new y90[]{r3, r4, r5, r6};
    }

    public y90(String r3, int r4, int r5) {
        super(r3, r4);
        this.f18877a = r5;
    }

    public static y90[] values() {
        return (y90[]) f18876f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f18877a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(y90.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f18877a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
