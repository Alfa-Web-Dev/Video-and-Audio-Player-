package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class tb0 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final tb0 f15256a = null;

    static {
        f15256a = new tb0();
    }

    public tb0() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L13;
        if (r3 != 1) goto L6;
        ub0 r4 = ub0.f15948c;
    L14:
        if (r4 == null) goto L16;
        return true;
    L16:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = ub0.f15949d;
        goto L14
    L8:
        if (r3 == 3) goto L10;
        r4 = null;
        goto L14
    L10:
        r4 = ub0.f15950e;
        goto L14
    L13:
        r4 = ub0.f15947b;
        goto L14
    }
}
