package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class j2 {
    public j2() {
    }

    public static k2 a(int r4) {
        k2 r3 = (k2) k2.d().get(Integer.valueOf(r4));
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new Exception("Invalid for value enum " + j2.class.getName() + ": " + r4);
    }
}
