package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum ay extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ay f792b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ay f793c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ay f794d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ay f795e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ay f796f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ay[] f797g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f798a;

    static {
        ay r3 = new ay("BLOB_TYPE_UNKNOWN", 0, 0);
        f792b = r3;
        ay r4 = new ay("BLOB_TYPE_DEFAULT", 1, 1);
        f793c = r4;
        ay r5 = new ay("BLOB_TYPE_JAR", 2, 2);
        f794d = r5;
        ay r6 = new ay("BLOB_TYPE_WEB_SUGGEST", 3, 3);
        f795e = r6;
        ay r7 = new ay("BLOB_TYPE_BRAIN_SUGGEST", 4, 4);
        f796f = r7;
        f797g = new ay[]{r3, r4, r5, r6, r7};
    }

    public ay(String r3, int r4, int r5) {
        super(r3, r4);
        this.f798a = r5;
    }

    public static ay[] values() {
        return (ay[]) f797g.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f798a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(ay.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f798a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
