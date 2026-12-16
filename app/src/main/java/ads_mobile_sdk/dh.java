package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class dh implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dh f2778a = null;

    static {
        f2778a = new dh();
    }

    public dh() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L16;
        if (r3 != 1) goto L6;
        eh r4 = eh.f3774c;
    L17:
        if (r4 == null) goto L19;
        return true;
    L19:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = eh.f3775d;
        goto L17
    L8:
        if (r3 != 3) goto L10;
        r4 = eh.f3776e;
        goto L17
    L10:
        if (r3 == 4) goto L12;
        r4 = null;
        goto L17
    L12:
        r4 = eh.f3777f;
        goto L17
    L16:
        r4 = eh.f3773b;
        goto L17
    }
}
