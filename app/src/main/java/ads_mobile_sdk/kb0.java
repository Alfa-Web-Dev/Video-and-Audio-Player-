package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class kb0 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kb0 f8493a = null;

    static {
        f8493a = new kb0();
    }

    public kb0() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L13;
        if (r3 != 1) goto L6;
        lb0 r4 = lb0.f9259c;
    L14:
        if (r4 == null) goto L16;
        return true;
    L16:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = lb0.f9260d;
        goto L14
    L8:
        if (r3 == 3) goto L10;
        r4 = null;
        goto L14
    L10:
        r4 = lb0.f9261e;
        goto L14
    L13:
        r4 = lb0.f9258b;
        goto L14
    }
}
