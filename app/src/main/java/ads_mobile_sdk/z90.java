package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class z90 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z90 f19756a = null;

    static {
        f19756a = new z90();
    }

    public z90() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L19;
        if (r3 != 1) goto L6;
        aa0 r4 = aa0.f240c;
    L20:
        if (r4 == null) goto L22;
        return true;
    L22:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = aa0.f241d;
        goto L20
    L8:
        if (r3 != 3) goto L10;
        r4 = aa0.f242e;
        goto L20
    L10:
        if (r3 != 4) goto L12;
        r4 = aa0.f243f;
        goto L20
    L12:
        if (r3 == 5) goto L14;
        r4 = null;
        goto L20
    L14:
        r4 = aa0.f244g;
        goto L20
    L19:
        r4 = aa0.f239b;
        goto L20
    }
}
