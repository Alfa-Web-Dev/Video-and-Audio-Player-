package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Preconditions {
    public static void A(boolean r3, Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r4));
    }

    public static void B(boolean r3, String r4, char r5, char r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(Strings.c(r4, new Object[]{Character.valueOf(r5), Character.valueOf(r6)}));
    }

    public static void C(boolean r3, String r4, int r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(Strings.c(r4, new Object[]{Integer.valueOf(r5)}));
    }

    public static void D(boolean r3, String r4, long r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(Strings.c(r4, new Object[]{Long.valueOf(r5)}));
    }

    public static void E(boolean r3, String r4, long r5, long r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(Strings.c(r4, new Object[]{Long.valueOf(r5), Long.valueOf(r6)}));
    }

    public static void F(boolean r3, String r4, Object r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(Strings.c(r4, new Object[]{r5}));
    }

    public static void G(boolean r3, String r4, Object r5, Object r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(Strings.c(r4, new Object[]{r5, r6}));
    }

    private static String a(int r3, int r4, String r5) {
        if (r3 < 0) goto L4;
        if (r4 < 0) goto L9;
        return Strings.c("%s (%s) must be less than size (%s)", new Object[]{r5, Integer.valueOf(r3), Integer.valueOf(r4)});
    L9:
        throw new IllegalArgumentException("negative size: " + r4);
    L4:
        return Strings.c("%s (%s) must not be negative", new Object[]{r5, Integer.valueOf(r3)});
    }

    private static String b(int r3, int r4, String r5) {
        if (r3 < 0) goto L4;
        if (r4 < 0) goto L9;
        return Strings.c("%s (%s) must not be greater than size (%s)", new Object[]{r5, Integer.valueOf(r3), Integer.valueOf(r4)});
    L9:
        throw new IllegalArgumentException("negative size: " + r4);
    L4:
        return Strings.c("%s (%s) must not be negative", new Object[]{r5, Integer.valueOf(r3)});
    }

    private static String c(int r3, int r4, int r5) {
        if (r3 < 0) goto L13;
        if (r3 > r5) goto L13;
        if (r4 < 0) goto L11;
        if (r4 > r5) goto L11;
        return Strings.c("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r4), Integer.valueOf(r3)});
    L11:
        return b(r4, r5, "end index");
    L13:
        return b(r3, r5, "start index");
    }

    public static void d(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void e(boolean r3, Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    public static void f(boolean r3, String r4, char r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{Character.valueOf(r5)}));
    }

    public static void g(boolean r3, String r4, int r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{Integer.valueOf(r5)}));
    }

    public static void h(boolean r3, String r4, int r5, int r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{Integer.valueOf(r5), Integer.valueOf(r6)}));
    }

    public static void i(boolean r3, String r4, long r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{Long.valueOf(r5)}));
    }

    public static void j(boolean r3, String r4, long r5, long r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{Long.valueOf(r5), Long.valueOf(r6)}));
    }

    public static void k(boolean r3, String r4, long r5, Object r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{Long.valueOf(r5), r6}));
    }

    public static void l(boolean r3, String r4, Object r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{r5}));
    }

    public static void m(boolean r3, String r4, Object r5, int r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{r5, Integer.valueOf(r6)}));
    }

    public static void n(boolean r3, String r4, Object r5, Object r6) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{r5, r6}));
    }

    public static void o(boolean r3, String r4, Object r5, Object r6, Object r7) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{r5, r6, r7}));
    }

    public static void p(boolean r3, String r4, Object r5, Object r6, Object r7, Object r8) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, new Object[]{r5, r6, r7, r8}));
    }

    public static void q(boolean r3, String r4, Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(Strings.c(r4, r5));
    }

    public static int r(int r3, int r4) {
        return s(r3, r4, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
    }

    public static int s(int r3, int r4, String r5) {
        if (r3 < 0) goto L6;
        if (r3 >= r4) goto L6;
        return r3;
    L6:
        throw new IndexOutOfBoundsException(a(r3, r4, r5));
    }

    public static Object t(Object r3) {
        r3.getClass();
        return r3;
    }

    public static Object u(Object r3, Object r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(String.valueOf(r4));
    }

    public static Object v(Object r3, String r4, Object r5) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(Strings.c(r4, new Object[]{r5}));
    }

    public static int w(int r3, int r4) {
        return x(r3, r4, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
    }

    public static int x(int r3, int r4, String r5) {
        if (r3 < 0) goto L6;
        if (r3 > r4) goto L6;
        return r3;
    L6:
        throw new IndexOutOfBoundsException(b(r3, r4, r5));
    }

    public static void y(int r3, int r4, int r5) {
        if (r3 < 0) goto L7;
        if (r4 < r3) goto L7;
        if (r4 > r5) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(c(r3, r4, r5));
    }

    public static void z(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }
}
