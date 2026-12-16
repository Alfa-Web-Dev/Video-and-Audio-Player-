package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum pb0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pb0 f12222b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final pb0 f12223c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ pb0[] f12224d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12225a;

    static {
        pb0 r3 = new pb0("TYPE_UNKNOWN", 0, 0);
        f12222b = r3;
        pb0 r4 = new pb0("TYPE_CREATIVE", 1, 1);
        f12223c = r4;
        f12224d = new pb0[]{r3, r4};
    }

    public pb0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f12225a = r5;
    }

    public static pb0[] values() {
        return (pb0[]) f12224d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f12225a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(pb0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f12225a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
