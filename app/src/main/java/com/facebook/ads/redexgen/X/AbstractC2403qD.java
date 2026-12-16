package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2403qD {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 103);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{6, 30, 2, 2, 30, 1};
    }

    public static Bundle A00(String r5) {
        Bundle r4 = new Bundle();
        r4.putString(AbstractC1814gU.A01, A01(0, 6, 87));
        r4.putString(AbstractC1814gU.A00, r5);
        return r4;
    }
}
