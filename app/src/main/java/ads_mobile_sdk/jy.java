package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum jy extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final jy f8207b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jy f8208c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final jy f8209d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ jy[] f8210e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8211a;

    static {
        jy r3 = new jy("BLOB_INCREMENT_NOOP", 0, 0);
        f8207b = r3;
        jy r4 = new jy("BLOB_INCREMENT_BSDIFF", 1, 1);
        f8208c = r4;
        jy r5 = new jy("BLOB_INCREMENT_FILEBYFILE", 2, 2);
        f8209d = r5;
        f8210e = new jy[]{r3, r4, r5};
    }

    public jy(String r3, int r4, int r5) {
        super(r3, r4);
        this.f8211a = r5;
    }

    public static jy[] values() {
        return (jy[]) f8210e.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f8211a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(jy.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f8211a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
