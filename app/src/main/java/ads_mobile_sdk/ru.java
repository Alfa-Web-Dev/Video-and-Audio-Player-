package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ru extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ru f13997b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ru f13998c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ ru[] f13999d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14000a;

    static {
        ru r3 = new ru("UNKNOWN", 0, 0);
        f13997b = r3;
        ru r4 = new ru("COLLECTED_BIDDING_SIGNAL", 1, 1);
        f13998c = r4;
        f13999d = new ru[]{r3, r4};
    }

    public ru(String r3, int r4, int r5) {
        super(r3, r4);
        this.f14000a = r5;
    }

    public static ru[] values() {
        return (ru[]) f13999d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f14000a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ru.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f14000a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
