package cz.msebera.android.httpclient.util;

/* JADX INFO: loaded from: classes6.dex */
public final class LangUtils {
    public static final int HASH_OFFSET = 37;
    public static final int HASH_SEED = 17;

    private LangUtils() {
    }

    public static boolean equals(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r3.equals(r4);
    }

    public static int hashCode(int r3, int r4) {
        return (r3 * 37) + r4;
    }

    public static boolean equals(Object[] r5, Object[] r6) {
        if (r5 != null) goto L7;
        if (r6 != null) goto L6;
        return true;
    L6:
        return false;
    L7:
        if (r6 != null) goto L9;
    L18:
        return false;
    L9:
        if (r5.length != r6.length) goto L18;
        int r3 = 0;
    L12:
        if (r3 >= r5.length) goto L17;
        if (equals(r5[r3], r6[r3]) == false) goto L15;
        r3 = r3 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    }

    public static int hashCode(int r3, boolean r4) {
        return hashCode(r3, r4 ? 1 : 0);
    }

    public static int hashCode(int r3, Object r4) {
        if (r4 == null) goto L4;
        int r5 = r4.hashCode();
    L6:
        return hashCode(r3, r5);
    L4:
        r5 = 0;
        goto L6
    }
}
