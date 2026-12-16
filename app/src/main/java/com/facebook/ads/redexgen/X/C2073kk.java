package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2073kk {
    public static InterfaceC2074kl A00;
    public static byte[] A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 25);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{-24, -21, -12, -23, -18, -13, -25, -8, -15};
    }

    static {
        A02();
        A00 = null;
    }

    public C2073kk() {
    }

    public static void A01() {
        monitor-enter(C2073kk.class);
    L14:
        e = move-exception;
        throw e;
    L5:
        if (A00 != null) goto L8;
        monitor-exit(C2073kk.class);     // Catch: Throwable -> L14
        return;
    L8:
        monitor-exit(C2073kk.class);     // Catch: Throwable -> L14
        C2129lg r4 = new C2129lg(A00.AJu());
        r4.A05(1);
        C0951Hb r3 = AbstractC2096l9.A00();
        if (r3 == null) goto L12;
        r3.A08().ABz(A00(0, 9, 109), 3401, r4);
    L12:
        A00.reset();
    }

    public static void A03(long r3) {
        if (r3 <= 0) goto L6;
        A00 = new C0961Hl();
        new C2075km(r3);
        return;
    }
}
