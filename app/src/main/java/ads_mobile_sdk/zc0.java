package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class zc0 implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zc0 f19820a = null;

    static {
        f19820a = new zc0();
    }

    public zc0() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        switch(r3) {
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            case 7: goto L4;
            default: goto L3;
        };
    L3:
        ad0 r4 = null;
    L11:
        if (r4 == null) goto L14;
        return true;
    L14:
        return false;
    L4:
        r4 = ad0.f350h;
        goto L11
    L5:
        r4 = ad0.f349g;
        goto L11
    L6:
        r4 = ad0.f348f;
        goto L11
    L7:
        r4 = ad0.f347e;
        goto L11
    L8:
        r4 = ad0.f346d;
        goto L11
    L9:
        r4 = ad0.f345c;
        goto L11
    L10:
        r4 = ad0.f344b;
        goto L11
    }
}
