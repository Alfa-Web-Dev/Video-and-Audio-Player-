package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ku, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1045Ku {
    public static boolean A00;
    public static String A01;
    public static byte[] A02;
    public static final HashSet<String> A03 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 34);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{108, 96, -119, -111, -111, -119, 80, -121, -102, -111, 80, -123, -111, -108, -121};
    }

    static {
        A02();
        A00 = true;
        A03 = new HashSet();
        A01 = A01(2, 13, 0);
    }

    public C1045Ku() {
    }

    public static synchronized String A00() {
        monitor-enter(C1045Ku.class);
        String r3 = A01;     // Catch: Throwable -> L7
        monitor-exit(C1045Ku.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void A03(String r5) {
        monitor-enter(C1045Ku.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (A03.add(r5) == false) goto L7;
        A01 += A01(0, 2, 30) + r5;     // Catch: Throwable -> L9
    L7:
        monitor-exit(C1045Ku.class);
    }
}
