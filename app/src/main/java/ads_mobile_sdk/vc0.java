package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class vc0 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final vc0 f16615a = null;

    static {
        f16615a = new vc0();
    }

    public vc0() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L19;
        if (r3 != 1) goto L6;
        wc0 r4 = wc0.f17539c;
    L20:
        if (r4 == null) goto L22;
        return true;
    L22:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = wc0.f17540d;
        goto L20
    L8:
        if (r3 != 3) goto L10;
        r4 = wc0.f17541e;
        goto L20
    L10:
        if (r3 != 4) goto L12;
        r4 = wc0.f17542f;
        goto L20
    L12:
        if (r3 == 5) goto L14;
        r4 = null;
        goto L20
    L14:
        r4 = wc0.f17543g;
        goto L20
    L19:
        r4 = wc0.f17538b;
        goto L20
    }
}
