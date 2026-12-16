package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1821gb {
    public static C1820ga A00;
    public static byte[] A01;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 45);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{58, 54, 52, 119, 63, 56, 58, 60, 59, 54, 54, 50, 119, 56, 61, 42, 119, 24, 29, 6, 11, 28, 9, 22, 11, 13, 16, 23, 30, 6, 26, 22, 23, 31, 16, 30};
    }

    public static C1820ga A00(C0951Hb r4) {
        if (A00 != null) goto L15;
        monitor-enter(C1820ga.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (A00 != null) goto L9;
        A00 = new C1820ga(new JO(r4.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(0, 36, 116), r4), 0)));     // Catch: Throwable -> L11
    L9:
        monitor-exit(C1820ga.class);     // Catch: Throwable -> L11
    L15:
        return A00;
    }
}
