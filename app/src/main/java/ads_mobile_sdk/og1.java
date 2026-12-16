package ads_mobile_sdk;

import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes.dex */
public final enum og1 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final og1 f11614b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final og1 f11615c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final og1 f11616d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final og1 f11617e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ og1[] f11618f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11619a;

    static {
        og1 r3 = new og1(ListAdTypeShortCode.NONE, 0, 0);
        f11614b = r3;
        og1 r4 = new og1("SHAKE", 1, 1);
        f11615c = r4;
        og1 r5 = new og1("FLICK", 2, 2);
        f11616d = r5;
        og1 r6 = new og1("UNRECOGNIZED", 3, -1);
        f11617e = r6;
        f11618f = new og1[]{r3, r4, r5, r6};
    }

    public og1(String r3, int r4, int r5) {
        super(r3, r4);
        this.f11619a = r5;
    }

    public static og1[] values() {
        return (og1[]) f11618f.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f11617e) goto L7;
        return rk1.a();
    L7:
        return this.f11619a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(og1.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f11617e) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
