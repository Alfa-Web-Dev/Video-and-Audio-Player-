package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class g2 {
    public g2() {
    }

    public static h2 a(int r4) {
        h2 r3 = (h2) h2.d().get(Integer.valueOf(r4));
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new Exception("Invalid value for enum " + g2.class.getName() + ": " + r4);
    }
}
