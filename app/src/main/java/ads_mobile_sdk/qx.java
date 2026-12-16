package ads_mobile_sdk;

import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes.dex */
public final enum qx extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final qx f13374b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final qx f13375c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final qx f13376d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final qx f13377e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ qx[] f13378f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13379a;

    static {
        qx r3 = new qx(ListAdTypeShortCode.NONE, 0, 0);
        f13374b = r3;
        qx r4 = new qx("GZIP", 1, 1);
        f13375c = r4;
        qx r5 = new qx("BROTLI", 2, 2);
        f13376d = r5;
        qx r6 = new qx("UNKNOWN", 3, 3);
        f13377e = r6;
        f13378f = new qx[]{r3, r4, r5, r6};
    }

    public qx(String r3, int r4, int r5) {
        super(r3, r4);
        this.f13379a = r5;
    }

    public static qx[] values() {
        return (qx[]) f13378f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f13379a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(qx.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f13379a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
