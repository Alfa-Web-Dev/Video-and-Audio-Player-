package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class qa0 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qa0 f12935a = null;

    static {
        f12935a = new qa0();
    }

    public qa0() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L19;
        if (r3 != 1) goto L6;
        ra0 r4 = ra0.f13594c;
    L20:
        if (r4 == null) goto L22;
        return true;
    L22:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = ra0.f13595d;
        goto L20
    L8:
        if (r3 != 3) goto L10;
        r4 = ra0.f13596e;
        goto L20
    L10:
        if (r3 != 4) goto L12;
        r4 = ra0.f13597f;
        goto L20
    L12:
        if (r3 == 5) goto L14;
        r4 = null;
        goto L20
    L14:
        r4 = ra0.f13598g;
        goto L20
    L19:
        r4 = ra0.f13593b;
        goto L20
    }
}
