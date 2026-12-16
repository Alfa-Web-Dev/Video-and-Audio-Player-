package org.junit;

import org.hamcrest.Matcher;
import org.hamcrest.MatcherAssert;

/* JADX INFO: loaded from: classes6.dex */
public class Assert {
    public static void a(long r3, long r4) {
        b(null, r3, r4);
    }

    public static void b(String r3, long r4, long r5) {
        if (r4 == r5) goto L6;
        g(r3, Long.valueOf(r4), Long.valueOf(r5));
        return;
    }

    public static void c(Object r3, Matcher r4) {
        d("", r3, r4);
    }

    public static void d(String r3, Object r4, Matcher r5) {
        MatcherAssert.a(r3, r4, r5);
    }

    private static boolean e(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return j(r3, r4);
    }

    public static void f(String r3) {
        if (r3 != null) goto L6;
        throw new AssertionError();
    L6:
        throw new AssertionError(r3);
    }

    private static void g(String r3, Object r4, Object r5) {
        f(h(r3, r4, r5));
    }

    static String h(String r3, Object r4, Object r5) {
        String r6 = "";
        if (r3 != null) goto L5;
    L7:
        String r7 = String.valueOf(r4);
        String r8 = String.valueOf(r5);
        if (e(r7, r8) == false) goto L12;
        return r6 + "expected: " + i(r4, r7) + " but was: " + i(r5, r8);
    L12:
        return r6 + "expected:<" + r7 + "> but was:<" + r8 + ">";
    L5:
        if ("".equals(r3) == true) goto L7;
        r6 = r3 + " ";
        goto L7
    }

    private static String i(Object r3, String r4) {
        if (r3 != null) goto L4;
        String r5 = "null";
    L6:
        return r5 + "<" + r4 + ">";
    L4:
        r5 = r3.getClass().getName();
        goto L6
    }

    private static boolean j(Object r3, Object r4) {
        return r3.equals(r4);
    }
}
