package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class AbstractC1100Na {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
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

    public static void A01() {
        A00 = new byte[]{1, 29, 4, 5, 10, 27, 6, 10, 48, 33, 60, 48, 107, 50, 48, 48, 22, 3, 2};
    }

    public static /* synthetic */ boolean A02(String r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        String r3 = AbstractC1335Wu.A01(r5);
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return false;
    L8:
        if (r3.contains(A00(4, 4, 25)) == false) goto L12;
        if (r3.contains(A00(8, 8, 35)) == true) goto L12;
        return false;
    L12:
        if (r3.contains(A00(0, 4, 14)) == false) goto L14;
        return false;
    L14:
        if (r3.contains(A00(16, 3, 9)) == true) goto L20;
        return true;
    L20:
        return false;
    }
}
