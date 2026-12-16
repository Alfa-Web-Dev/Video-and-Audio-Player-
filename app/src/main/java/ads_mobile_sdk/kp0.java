package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class kp0 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kp0 f8804a = null;

    static {
        f8804a = new kp0();
    }

    public kp0() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        switch(r3) {
            case 0: goto L10;
            case 1: goto L9;
            case 2: goto L8;
            case 3: goto L7;
            case 4: goto L6;
            case 5: goto L5;
            case 6: goto L4;
            default: goto L3;
        };
    L3:
        lp0 r4 = null;
    L11:
        if (r4 == null) goto L14;
        return true;
    L14:
        return false;
    L4:
        r4 = lp0.f9660h;
        goto L11
    L5:
        r4 = lp0.f9659g;
        goto L11
    L6:
        r4 = lp0.f9658f;
        goto L11
    L7:
        r4 = lp0.f9657e;
        goto L11
    L8:
        r4 = lp0.f9656d;
        goto L11
    L9:
        r4 = lp0.f9655c;
        goto L11
    L10:
        r4 = lp0.f9654b;
        goto L11
    }
}
