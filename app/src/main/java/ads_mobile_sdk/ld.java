package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class ld {
    public ld() {
    }

    public static md a(int r4) {
        md r3 = (md) md.d().get(Integer.valueOf(r4));
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new Exception("Invalid for value enum " + ld.class.getName() + ": " + r4);
    }
}
