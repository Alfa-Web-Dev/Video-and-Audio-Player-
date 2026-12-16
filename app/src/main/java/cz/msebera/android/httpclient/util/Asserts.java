package cz.msebera.android.httpclient.util;

/* JADX INFO: loaded from: classes6.dex */
public class Asserts {
    public Asserts() {
    }

    public static void check(boolean r3, String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(r4);
    }

    public static void notBlank(CharSequence r3, String r4) {
        if (TextUtils.isBlank(r3) == true) goto L6;
        return;
    L6:
        throw new IllegalStateException(r4 + " is blank");
    }

    public static void notEmpty(CharSequence r3, String r4) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return;
    L6:
        throw new IllegalStateException(r4 + " is empty");
    }

    public static void notNull(Object r3, String r4) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalStateException(r4 + " is null");
    }

    public static void check(boolean r3, String r4, Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.format(r4, r5));
    }

    public static void check(boolean r3, String r4, Object r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.format(r4, new Object[]{r5}));
    }
}
