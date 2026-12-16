package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class bh implements rk1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bh f1174a = null;

    static {
        f1174a = new bh();
    }

    public bh() {
    }

    @Override // ads_mobile_sdk.rk1.b
    public final boolean a(int r3) {
        if (r3 == 0) goto L7;
        if (r3 == 1) goto L6;
        ch r4 = null;
    L8:
        if (r4 == null) goto L10;
        return true;
    L10:
        return false;
    L6:
        r4 = ch.f2025c;
        goto L8
    L7:
        r4 = ch.f2024b;
        goto L8
    }
}
