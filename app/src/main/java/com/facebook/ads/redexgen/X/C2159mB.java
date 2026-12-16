package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2159mB {
    public static HashMap<String, String> A00;
    public static byte[] A01;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 101);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{63, 46, 46, 60, 43, 55, 50, 58, 118, 103, 103, 121, 118, 122, 114, 27, 10, 10, 12, 31, 8, 9, 14, 25, 2, 8, 0, 9, 47, 45, 38, 39, 46, 15, 19, 53, 41, 44, 63, 40, 41, 101, 114, 125, 114, 101, 106, 126, 119, 100, 115, 114, 104, 110, 111, 126, 104, 126, 126, 100, 98, 99, 114, 100, 105, 51, 60, 54, 32, 61, 59, 54};
    }

    public C2159mB() {
    }

    public static synchronized Map<String, String> A01(C2097lA r5) {
        monitor-enter(C2159mB.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (A00 == null) goto L9;
        HashMap r3 = new HashMap(A00);     // Catch: Throwable -> L12
        monitor-exit(C2159mB.class);
        return r3;
    L9:
        A00 = new HashMap();     // Catch: Throwable -> L12
        A00.put(A00(22, 6, 41), r5.getPackageName());     // Catch: Throwable -> L12
        A03(r5, A00, null);     // Catch: Throwable -> L12
        HashMap r4 = new HashMap(A00);     // Catch: Throwable -> L12
        monitor-exit(C2159mB.class);
        return r4;
    }

    public static synchronized void A03(C2097lA r5, Map<String, String> r6, String r7) {
        monitor-enter(C2159mB.class);
        r6.put(A00(41, 3, 83), A00(65, 7, 55));     // Catch: Throwable -> L7
        r6.put(A00(44, 11, 68), r5.A05().AA6());     // Catch: Throwable -> L7
        r6.put(A00(33, 2, 37), r5.A05().AA5());     // Catch: Throwable -> L7
        r6.put(A00(35, 6, 31), C2139lq.A04);     // Catch: Throwable -> L7
        C2139lq r3 = new C2139lq(r5, r7);     // Catch: Throwable -> L7
        r6.put(A00(15, 7, 63), r3.A06());     // Catch: Throwable -> L7
        r6.put(A00(8, 7, 82), r3.A05());     // Catch: Throwable -> L7
        r6.put(A00(0, 8, 27), String.valueOf(r3.A04()));     // Catch: Throwable -> L7
        r6.put(A00(28, 5, 7), r3.A0A());     // Catch: Throwable -> L7
        r6.put(A00(55, 10, 72), r5.A09().A02());     // Catch: Throwable -> L7
        monitor-exit(C2159mB.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
