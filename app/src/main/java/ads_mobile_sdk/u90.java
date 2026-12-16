package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class u90 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u90 f15894a = null;

    static {
        f15894a = new u90();
    }

    public u90() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L7;
        if (r3 == 1) goto L6;
        v90 r4 = null;
    L8:
        if (r4 == null) goto L10;
        return true;
    L10:
        return false;
    L6:
        r4 = v90.f16549c;
        goto L8
    L7:
        r4 = v90.f16548b;
        goto L8
    }
}
