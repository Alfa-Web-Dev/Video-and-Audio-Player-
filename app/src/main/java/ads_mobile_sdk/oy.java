package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class oy implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final oy f11954a = null;

    static {
        f11954a = new oy();
    }

    public oy() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L7;
        if (r3 == 1) goto L6;
        py r4 = null;
    L8:
        if (r4 == null) goto L10;
        return true;
    L10:
        return false;
    L6:
        r4 = py.f12680c;
        goto L8
    L7:
        r4 = py.f12679b;
        goto L8
    }
}
