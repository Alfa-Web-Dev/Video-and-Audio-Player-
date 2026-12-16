package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum yx extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final yx f19517b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final yx f19518c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final yx f19519d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final yx f19520e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ yx[] f19521f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19522a;

    static {
        yx r3 = new yx("BLOB_STATE_AVAILABLE", 0, 1);
        f19517b = r3;
        yx r4 = new yx("BLOB_STATE_INACTIVE", 1, 2);
        f19518c = r4;
        yx r5 = new yx("BLOB_STATE_ACTIVE", 2, 3);
        f19519d = r5;
        yx r6 = new yx("BLOB_STATE_FAILED", 3, 4);
        f19520e = r6;
        f19521f = new yx[]{r3, r4, r5, r6};
    }

    public yx(String r3, int r4, int r5) {
        super(r3, r4);
        this.f19522a = r5;
    }

    public static yx[] values() {
        return (yx[]) f19521f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f19522a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(yx.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f19522a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
