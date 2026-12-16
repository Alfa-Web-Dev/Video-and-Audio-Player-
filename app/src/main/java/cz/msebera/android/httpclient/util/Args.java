package cz.msebera.android.httpclient.util;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public class Args {
    public Args() {
    }

    public static void check(boolean r3, String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r4);
    }

    public static <T extends CharSequence> T containsNoBlanks(T r3, String r4) {
        if (r3 == null) goto L13;
        if (r3.length() == 0) goto L11;
        if (TextUtils.containsBlanks(r3) == true) goto L9;
        return r3;
    L9:
        throw new IllegalArgumentException(r4 + " may not contain blanks");
    L11:
        throw new IllegalArgumentException(r4 + " may not be empty");
    L13:
        throw new IllegalArgumentException(r4 + " may not be null");
    }

    public static <T extends CharSequence> T notBlank(T r3, String r4) {
        if (r3 == null) goto L9;
        if (TextUtils.isBlank(r3) == true) goto L7;
        return r3;
    L7:
        throw new IllegalArgumentException(r4 + " may not be blank");
    L9:
        throw new IllegalArgumentException(r4 + " may not be null");
    }

    public static <T extends CharSequence> T notEmpty(T r3, String r4) {
        if (r3 == null) goto L9;
        if (TextUtils.isEmpty(r3) == true) goto L7;
        return r3;
    L7:
        throw new IllegalArgumentException(r4 + " may not be empty");
    L9:
        throw new IllegalArgumentException(r4 + " may not be null");
    }

    public static int notNegative(int r3, String r4) {
        if (r3 < 0) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException(r4 + " may not be negative");
    }

    public static <T> T notNull(T r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException(r4 + " may not be null");
    }

    public static int positive(int r3, String r4) {
        if (r3 <= 0) goto L5;
        return r3;
    L5:
        throw new IllegalArgumentException(r4 + " may not be negative or zero");
    }

    public static void check(boolean r3, String r4, Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.format(r4, r5));
    }

    public static long notNegative(long r3, String r4) {
        if (r3 < 0) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(r4 + " may not be negative");
    }

    public static long positive(long r3, String r4) {
        if (r3 <= 0) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException(r4 + " may not be negative or zero");
    }

    public static void check(boolean r3, String r4, Object r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.format(r4, new Object[]{r5}));
    }

    public static <E, T extends Collection<E>> T notEmpty(T r3, String r4) {
        if (r3 == null) goto L9;
        if (r3.isEmpty() == true) goto L7;
        return r3;
    L7:
        throw new IllegalArgumentException(r4 + " may not be empty");
    L9:
        throw new IllegalArgumentException(r4 + " may not be null");
    }
}
