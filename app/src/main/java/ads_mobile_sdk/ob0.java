package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ob0 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ob0 f11530a = null;

    static {
        f11530a = new ob0();
    }

    public ob0() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L7;
        if (r3 == 1) goto L6;
        pb0 r4 = null;
    L8:
        if (r4 == null) goto L10;
        return true;
    L10:
        return false;
    L6:
        r4 = pb0.f12223c;
        goto L8
    L7:
        r4 = pb0.f12222b;
        goto L8
    }
}
