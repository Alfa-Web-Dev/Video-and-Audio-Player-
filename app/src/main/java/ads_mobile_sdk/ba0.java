package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ba0 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ba0 f1033a = null;

    static {
        f1033a = new ba0();
    }

    public ba0() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L13;
        if (r3 != 1) goto L6;
        ca0 r4 = ca0.f1858c;
    L14:
        if (r4 == null) goto L16;
        return true;
    L16:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = ca0.f1859d;
        goto L14
    L8:
        if (r3 == 3) goto L10;
        r4 = null;
        goto L14
    L10:
        r4 = ca0.f1860e;
        goto L14
    L13:
        r4 = ca0.f1857b;
        goto L14
    }
}
