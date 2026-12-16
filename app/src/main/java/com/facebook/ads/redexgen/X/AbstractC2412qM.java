package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.StringTokenizer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2412qM {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 97);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{25, 65, 65, 65};
    }

    public static String A01(String r8) {
        if (r8 == null) goto L25;
        String truncatedBody = A00(0, 1, 88);
        StringTokenizer r7 = new StringTokenizer(r8, truncatedBody, true);
        int r6 = 0;
        int maxLength = r8.length();
        if (maxLength <= 90) goto L26;
        int tokenLength = r8.length();
        String r3 = A00(1, 3, 14);
        if (tokenLength > 93) goto L10;
        if (r8.endsWith(r3) == false) goto L10;
        return r8;
    L10:
        if (r7.hasMoreTokens() == false) goto L15;
        int r4 = r7.nextToken().length();
        int maxLength2 = r6 + r4;
        if (maxLength2 >= 90) goto L10;
        r6 = r6 + r4;
        goto L10
    L15:
        if (r6 != 0) goto L28;
        return r8.substring(0, 90) + r3;
    L28:
        return r8.substring(0, r6) + r3;
    L26:
        return r8;
    L25:
        return r8;
    }
}
