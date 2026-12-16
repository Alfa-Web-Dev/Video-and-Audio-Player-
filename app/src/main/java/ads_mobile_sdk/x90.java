package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class x90 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x90 f18177a = null;

    static {
        f18177a = new x90();
    }

    public x90() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L13;
        if (r3 != 1) goto L6;
        y90 r4 = y90.f18873c;
    L14:
        if (r4 == null) goto L16;
        return true;
    L16:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = y90.f18874d;
        goto L14
    L8:
        if (r3 == 3) goto L10;
        r4 = null;
        goto L14
    L10:
        r4 = y90.f18875e;
        goto L14
    L13:
        r4 = y90.f18872b;
        goto L14
    }
}
