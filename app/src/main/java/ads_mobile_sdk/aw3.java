package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class aw3 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aw3 f772a = null;

    static {
        f772a = new aw3();
    }

    public aw3() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L10;
        if (r3 != 1) goto L6;
        cw3 r4 = cw3.f2342c;
    L11:
        if (r4 == null) goto L13;
        return true;
    L13:
        return false;
    L6:
        if (r3 == 2) goto L8;
        r4 = null;
        goto L11
    L8:
        r4 = cw3.f2343d;
        goto L11
    L10:
        r4 = cw3.f2341b;
        goto L11
    }
}
