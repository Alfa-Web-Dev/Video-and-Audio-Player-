package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class zx implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zx f20279a = null;

    static {
        f20279a = new zx();
    }

    public zx() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L16;
        if (r3 != 1) goto L6;
        ay r4 = ay.f793c;
    L17:
        if (r4 == null) goto L19;
        return true;
    L19:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = ay.f794d;
        goto L17
    L8:
        if (r3 != 3) goto L10;
        r4 = ay.f795e;
        goto L17
    L10:
        if (r3 == 4) goto L12;
        r4 = null;
        goto L17
    L12:
        r4 = ay.f796f;
        goto L17
    L16:
        r4 = ay.f792b;
        goto L17
    }
}
