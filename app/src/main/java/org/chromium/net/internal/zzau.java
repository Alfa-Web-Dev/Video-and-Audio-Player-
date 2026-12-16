package org.chromium.net.internal;

/* JADX INFO: loaded from: classes7.dex */
public final class zzau {
    public static int a(long r3) {
        e(r3, "Request body size is negative");
        double r4 = r3 / 1024.0d;
        if (r4 != 0.0d) goto L6;
        return 1;
    L6:
        if (r4 <= 0.0d) goto L12;
        if (r4 >= 10.0d) goto L12;
        return 2;
    L12:
        if (f(r4, 10, 50) == false) goto L16;
        return 3;
    L16:
        if (f(r4, 50, 200) == false) goto L20;
        return 4;
    L20:
        if (f(r4, 200, 500) == false) goto L24;
        return 5;
    L24:
        if (f(r4, 500, 1000) == false) goto L28;
        return 6;
    L28:
        if (f(r4, 1000, 5000) == false) goto L31;
        return 7;
    L31:
        return 8;
    }

    public static int b(long r3) {
        e(r3, "Request header size is negative");
        double r4 = r3 / 1024.0d;
        if (f(r4, 0, 1) == false) goto L6;
        return 1;
    L6:
        if (f(r4, 1, 10) == false) goto L10;
        return 2;
    L10:
        if (f(r4, 10, 25) == false) goto L14;
        return 3;
    L14:
        if (f(r4, 25, 50) == false) goto L18;
        return 4;
    L18:
        if (f(r4, 50, 100) == false) goto L21;
        return 5;
    L21:
        return 6;
    }

    public static int c(long r3) {
        e(r3, "Response body size is negative");
        double r4 = r3 / 1024.0d;
        if (r4 != 0.0d) goto L6;
        return 1;
    L6:
        if (r4 <= 0.0d) goto L12;
        if (r4 >= 10.0d) goto L12;
        return 2;
    L12:
        if (f(r4, 10, 50) == false) goto L16;
        return 3;
    L16:
        if (f(r4, 50, 200) == false) goto L20;
        return 4;
    L20:
        if (f(r4, 200, 500) == false) goto L24;
        return 5;
    L24:
        if (f(r4, 500, 1000) == false) goto L28;
        return 6;
    L28:
        if (f(r4, 1000, 5000) == false) goto L31;
        return 7;
    L31:
        return 8;
    }

    public static int d(long r3) {
        e(r3, "Response header size is negative");
        double r4 = r3 / 1024.0d;
        if (f(r4, 0, 1) == false) goto L6;
        return 1;
    L6:
        if (f(r4, 1, 10) == false) goto L10;
        return 2;
    L10:
        if (f(r4, 10, 25) == false) goto L14;
        return 3;
    L14:
        if (f(r4, 25, 50) == false) goto L18;
        return 4;
    L18:
        if (f(r4, 50, 100) == false) goto L21;
        return 5;
    L21:
        return 6;
    }

    private static void e(long r3, String r4) {
        if (r3 < 0) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(r4);
    }

    private static boolean f(double r3, int r4, int r5) {
        if (r3 >= r4) goto L5;
        return false;
    L5:
        if (r3 >= r5) goto L10;
        return true;
    L10:
        return false;
    }
}
