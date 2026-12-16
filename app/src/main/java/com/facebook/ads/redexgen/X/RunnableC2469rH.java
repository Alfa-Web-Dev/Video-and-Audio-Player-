package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class RunnableC2469rH implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C0906Fi A00;

    static {
        A01();
    }

    public RunnableC2469rH(C0906Fi r3) {
        this.A00 = r3;
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 5);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-73, -75, -89, -76, -95, -92, -73, -88, -88, -89, -76, -89, -90, -95, -91, -82, -85, -91, -83, -95, -93, -88, -74, -89, -76, -95, -90, -89, -82, -93, -69};
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        C0906Fi.A0D(this.A00, A00(0, 31, 61));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
