package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class iy implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final iy f7431a = null;

    static {
        f7431a = new iy();
    }

    public iy() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L10;
        if (r3 != 1) goto L6;
        jy r4 = jy.f8208c;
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
        r4 = jy.f8209d;
        goto L11
    L10:
        r4 = jy.f8207b;
        goto L11
    }
}
