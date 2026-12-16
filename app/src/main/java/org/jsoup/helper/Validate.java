package org.jsoup.helper;

/* JADX INFO: loaded from: classes6.dex */
public final class Validate {
    public static void a(boolean r3) {
        if (r3 == true) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("Must be false");
    }

    public static void b(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("Must be true");
    }

    public static void c(boolean r3, String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r4);
    }

    public static void d(String r3) {
        if (r3 == null) goto L7;
        if (r3.length() == 0) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("String must not be empty");
    }

    public static void e(Object r3) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("Object must not be null");
    }
}
