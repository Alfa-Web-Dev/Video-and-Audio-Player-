package junit.framework;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class Assert {
    public static void c(String r3, Object r4) {
        if (r4 == null) goto L4;
        boolean r5 = true;
    L5:
        d(r3, r5);
        return;
    L4:
        r5 = false;
        goto L5
    }

    public static void d(String r3, boolean r4) {
        if (r4 == true) goto L5;
        e(r3);
        return;
    }

    public static void e(String r3) {
        if (r3 != null) goto L6;
        throw new AssertionFailedError();
    L6:
        throw new AssertionFailedError(r3);
    }

    public static String f(String r3, Object r4, Object r5) {
        if (r3 != null) goto L4;
    L6:
        String r6 = "";
    L8:
        return r6 + "expected:<" + r4 + "> but was:<" + r5 + ">";
    L4:
        if (r3.length() <= 0) goto L6;
        r6 = r3 + " ";
        goto L8
    }
}
