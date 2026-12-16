package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class px implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final px f12667a = null;

    static {
        f12667a = new px();
    }

    public px() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L13;
        if (r3 != 1) goto L6;
        qx r4 = qx.f13375c;
    L14:
        if (r4 == null) goto L16;
        return true;
    L16:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = qx.f13376d;
        goto L14
    L8:
        if (r3 == 3) goto L10;
        r4 = null;
        goto L14
    L10:
        r4 = qx.f13377e;
        goto L14
    L13:
        r4 = qx.f13374b;
        goto L14
    }
}
