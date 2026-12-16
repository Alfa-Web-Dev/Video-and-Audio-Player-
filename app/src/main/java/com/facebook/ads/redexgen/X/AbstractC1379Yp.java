package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1379Yp {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 83);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{7, 33, 37, 17, 48, 45, 40, 20, 44, 46, 55, 55, 46, 41, 32, 103, 53, 34, 42, 38, 46, 41, 35, 34, 53, 103, 40, 33, 103, 42, 38, 43, 33, 40, 53, 42, 34, 35, 103, 20, 2, 14, 103, 9, 6, 11, 103, 50, 41, 46, 51, 105};
    }

    static {
        A01 = new String[]{"JKm0JUAjQEUHOkcp6hO5rnWr8MwHHkDW", "TUTC0kMJz1fV", "ctliOTGP2wkkCylecXDLY", "7yUThtqIf", "AJVWBaJPAROkxsDLWVyTf9VXCdLa0S3R", "l9NKwaE5DphjYVOjujGINoU8XccIVo6S", "LcQIihvayP3Cbpd3FHlBSzSyBU3Sxvoc", "huNpIJsJ2h6PoPtozajWK"};
        A02();
    }

    public static int A00(C1084Mk r3) {
        int r4 = 0;
    L3:
        int value = r3.A07();
        if (value == 0) goto L5;
        int b3 = r3.A0I();
        r4 = r4 + b3;
        if (b3 == 255) goto L3;
        return r4;
    L5:
        return -1;
    }

    public static void A03(long r9, C1084Mk r11, ZP[] r12) {
    L2:
        int r4 = r11.A07();
        boolean r3 = true;
        String[] r5 = A01;
        String r6 = r5[0];
        String r7 = r5[6];
        if (r6.charAt(12) == r7.charAt(12)) goto L39;
        String[] r8 = A01;
        r8[0] = "QuwVt3McBrRQsTYg5HbYJlPhURdGltNk";
        r8[6] = "E2RIVQJLzAlCF03p6JKrmJJT1m8evFc3";
        if (r4 <= 1) goto L37;
        int r10 = A00(r11);
        int r13 = A00(r11);
        int r14 = r11.A09() + r13;
        if (r13 == (-1)) goto L10;
        int payloadType = r11.A07();
        if (r13 > payloadType) goto L10;
        if (r10 != 4) goto L11;
        if (r13 < 8) goto L11;
        int r15 = r11.A0I();
        int userIdentifier = r11.A0M();
        int providerCode = 0;
        if (userIdentifier != 49) goto L19;
        providerCode = r11.A0C();
    L19:
        int r16 = r11.A0I();
        if (userIdentifier != 47) goto L23;
        r11.A0g(1);
    L23:
        if (r15 != 181) goto L36;
        if (userIdentifier == 49) goto L27;
        if (userIdentifier != 47) goto L36;
    L27:
        if (r16 != 3) goto L36;
        boolean r17 = true;
    L29:
        if (userIdentifier == 49) goto L31;
    L33:
        if (r17 == false) goto L11;
        A04(r9, r11, r12);
        goto L11
    L31:
        if (providerCode != 1195456820) goto L35;
    L32:
        r17 = r17 & r3;
        goto L33
    L35:
        r3 = false;
    L36:
        r17 = false;
    L11:
        r11.A0f(r14);
    L10:
        MV.A07(A01(0, 7, 23), A01(7, 45, 20));
        r14 = r11.A0A();
        goto L11
    L37:
        return;
    L39:
        throw new RuntimeException();
    }

    public static void A04(long r16, C1084Mk r18, ZP[] r19) {
        int firstByte = r18.A0I();
        int r4 = 0;
        if ((firstByte & 64) == 0) goto L7;
        boolean r3 = true;
    L5:
        if (r3 == true) goto L8;
        return;
    L8:
        r18.A0g(1);
        int r13 = (firstByte & 31) * 3;
        int r5 = r18.A09();
        int firstByte2 = r19.length;
    L9:
        if (r4 >= firstByte2) goto L18;
        ZP r9 = r19[r4];
        r18.A0f(r5);
        r9.AKA(r18, r13);
        if (r16 == (-9223372036854775807L)) goto L15;
        String[] r7 = A01;
        String r6 = r7[0];
        String r8 = r7[6];
        if (r6.charAt(12) == r8.charAt(12)) goto L17;
        String[] r10 = A01;
        r10[0] = "lwAucefG6GoIk2MFZH0nph40fdR061wg";
        r10[6] = "Yi999lFOlA7299JVgsHEsxtW0HZbsSnk";
        r9.AKD(r16, 1, r13, 0, null);
        goto L15
    L17:
        throw new RuntimeException();
    L15:
        r4 = r4 + 1;
        goto L9
    L18:
        return;
    L7:
        r3 = false;
        goto L5
    }
}
