package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC05781d {
    public static byte[] A00;
    public static final C05771c A01 = null;
    public static final InterfaceC05560h[] A02 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 95);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{-2, 2, 7, -1, -4, 1, -63, 5, -8, -7, -1, -8, -10, 7, -63, -3, 9, 0, -63, -4, 1, 7, -8, 5, 1, -12, -1, -63, -27, -8, -7, -1, -8, -10, 7, -4, 2, 1, -39, -12, -10, 7, 2, 5, 12, -36, 0, 3, -1};
    }

    static {
        A02();     // Catch: InstantiationException -> L3 ClassNotFoundException -> L4 ClassCastException -> L5 IllegalAccessException -> L6
        Class<?> implClass = Class.forName(A00(0, 49, 52));     // Catch: InstantiationException -> L3 ClassNotFoundException -> L4 ClassCastException -> L5 IllegalAccessException -> L6
        C05771c impl = (C05771c) implClass.newInstance();     // Catch: InstantiationException -> L3 ClassNotFoundException -> L4 ClassCastException -> L5 IllegalAccessException -> L6
    L7:
        if (impl == null) goto L10;
    L8:
        A01 = impl;
        A02 = new InterfaceC05560h[0];
        return;
    L10:
        impl = new C05771c();
        goto L8
    L5:
        impl = null;
    L4:
        impl = null;
    L6:
        impl = null;
    L3:
        impl = null;
        goto L7
    }

    public static String A01(C0V r3) {
        return A01.A03(r3);
    }
}
