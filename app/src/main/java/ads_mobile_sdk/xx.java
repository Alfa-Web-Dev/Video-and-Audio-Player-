package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class xx implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xx f18610a = null;

    static {
        f18610a = new xx();
    }

    public xx() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 != 1) goto L5;
        yx r4 = yx.f19517b;
    L15:
        if (r4 == null) goto L17;
        return true;
    L17:
        return false;
    L5:
        if (r3 != 2) goto L7;
        r4 = yx.f19518c;
        goto L15
    L7:
        if (r3 != 3) goto L9;
        r4 = yx.f19519d;
        goto L15
    L9:
        if (r3 == 4) goto L11;
        r4 = null;
        goto L15
    L11:
        r4 = yx.f19520e;
        goto L15
    }
}
