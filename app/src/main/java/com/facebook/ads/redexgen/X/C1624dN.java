package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1624dN {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 64);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{71};
    }

    public C1624dN() {
    }

    private String A01(String r4) {
        int r3 = r4.lastIndexOf(46);
        int slashIndex = r4.lastIndexOf(47);
        if (r3 == (-1)) goto L10;
        if (r3 <= slashIndex) goto L10;
        int dotIndex = r3 + 2;
        int slashIndex2 = dotIndex + 4;
        int dotIndex2 = r4.length();
        if (slashIndex2 <= dotIndex2) goto L10;
        int slashIndex3 = r3 + 1;
        int dotIndex3 = r4.length();
        return r4.substring(slashIndex3, dotIndex3);
    L10:
        return A00(0, 0, 13);
    }

    public final String A03(String r6) {
        String r4 = A01(r6);
        String name = C1632dV.A02(r6);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return name;
    L5:
        StringBuilder r3 = new StringBuilder().append(name);
        String extension = A00(0, 1, 41);
        return r3.append(extension).append(r4).toString();
    }
}
