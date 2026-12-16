package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class Z1 {
    public static String[] A00;

    static {
        A00 = new String[]{"MPeNosSnUXJxAx6mI3JWI0h5U74FiCA7", "kjzKTQHhquf8JsGuO2HgzpcKI6DiQDEE", "m5I4zI5E0q02", "SUKBz8RDpD2tsivFt0mwvILmBo8c01wG", "r9xdFWGVNdOxwZSM6CeCqQnaWsJbT75e", "FmcAr6PO7GTJVn7ylBednreFezo6IsfE", "BJIPVQbelm0s0d58H", "dHAk0OM7BTkqb0E6xESH1QwrQZAQsbTX"};
    }

    public static int A00(C1084Mk r3, int r4) {
        switch(r4) {
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L16;
            case 4: goto L16;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L6;
            case 10: goto L6;
            case 11: goto L6;
            case 12: goto L6;
            case 13: goto L6;
            case 14: goto L6;
            case 15: goto L6;
            default: goto L3;
        };
    L3:
        return -1;
    L7:
        int r5 = r3.A0M() + 1;
        String[] r6 = A00;
        if (r6[6].length() == r6[2].length()) goto L12;
        A00[5] = "yCmvVRHIiGzvLgjamsq686WyJ6KQL1S3";
        return r5;
    L12:
        throw new RuntimeException();
    L17:
        return 192;
    L6:
        return 256 << (r4 - 8);
    L14:
        return r3.A0I() + 1;
    L16:
        return 576 << (r4 - 2);
    }

    public static long A01(Q3 r5, Z5 r6) throws IOException {
        r5.AK4();
        boolean r4 = true;
        r5.A4X(1);
        byte[] r3 = new byte[1];
        r5.AI7(r3, 0, 1);
        if ((r3[0] & 1) != 1) goto L12;
    L4:
        r5.A4X(2);
        if (r4 == false) goto L11;
        int r7 = 7;
    L7:
        C1084Mk r8 = new C1084Mk(r7);
        r8.A0e(AbstractC1387Yx.A00(r5, r8.A0l(), 0, r7));
        r5.AK4();
        Z0 r9 = new Z0();
        boolean isBlockSizeVariable = A08(r8, r6, r4, r9);
        if (isBlockSizeVariable == false) goto L14;
        return r9.A00;
    L14:
        throw L9.A01(null, null);
    L11:
        r7 = 6;
        goto L7
    L12:
        r4 = false;
        goto L4
    }

    public static boolean A02(int r3, Z5 r4) {
        if (r3 != 0) goto L6;
        return true;
    L6:
        if (r3 != r4.A01) goto L8;
        return true;
    L8:
        return false;
    }

    public static boolean A03(int r3, Z5 r4) {
        if (r3 > 7) goto L9;
        if (r3 != (r4.A02 - 1)) goto L15;
        return true;
    L15:
        return false;
    L9:
        if (r3 <= 10) goto L11;
        return false;
    L11:
        if (r4.A02 != 2) goto L16;
        return true;
    L16:
        return false;
    }

    public static boolean A04(C1084Mk r4, int r5) {
        int r3 = r4.A0I();
        int crc = r4.A09();
        if (r3 != N1.A0J(r4.A0l(), r5, crc - 1, 0)) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A05(C1084Mk r3, Z5 r4, int r5) {
        int r6 = A00(r3, r5);
        if (r6 == (-1)) goto L8;
        int blockSizeSamples = r4.A03;
        if (r6 > blockSizeSamples) goto L8;
        return true;
    L8:
        return false;
    }

    public static boolean A06(C1084Mk r7, Z5 r8, int r9) {
        int r3 = r8.A07;
        if (r9 != 0) goto L6;
        return true;
    L6:
        if (r9 > 11) goto L11;
        int expectedSampleRate = r8.A08;
        if (r9 != expectedSampleRate) goto L10;
        return true;
    L10:
        return false;
    L11:
        String[] r4 = A00;
        String r5 = r4[7];
        String r6 = r4[4];
        if (r5.charAt(3) == r6.charAt(3)) goto L29;
        String[] r10 = A00;
        r10[6] = "5G0c2mDttQsYlpS1b";
        r10[2] = "4Phf51yFeYUp";
        if (r9 != 12) goto L20;
        if ((r7.A0I() * 1000) != r3) goto L18;
        return true;
    L18:
        return false;
    L20:
        if (r9 > 14) goto L27;
        int expectedSampleRate2 = r7.A0M();
        if (r9 != 14) goto L24;
        expectedSampleRate2 = expectedSampleRate2 * 10;
    L24:
        if (expectedSampleRate2 != r3) goto L26;
        return true;
    L26:
        return false;
    L27:
        return false;
    L29:
        throw new RuntimeException();
    }

    public static boolean A07(C1084Mk r15, Z5 r16, int r17, Z0 r18) {
        int r5 = r15.A09();
        long r13 = r15.A0Q();
        long frameHeaderBytes = r13 >>> 16;
        if (frameHeaderBytes == r17) goto L6;
        return false;
    L6:
        if (((r13 >>> 16) & 1) != 1) goto L29;
        boolean r8 = true;
    L8:
        int r7 = (int) ((r13 >> 12) & 15);
        int blockSizeKey = (int) ((r13 >> 8) & 15);
        int r9 = (int) ((r13 >> 4) & 15);
        long frameHeaderBytes2 = r13 >> 1;
        int frameStartPosition = (int) (frameHeaderBytes2 & 7);
        if ((r13 & 1) != 1) goto L28;
        boolean r3 = true;
    L12:
        if (A03(r9, r16) == true) goto L14;
        return false;
    L14:
        if (A02(frameStartPosition, r16) == false) goto L33;
        if (r3 == false) goto L17;
        return false;
    L17:
        if (A08(r15, r16, r8, r18) == true) goto L19;
        return false;
    L19:
        if (A05(r15, r16, r7) == true) goto L21;
        return false;
    L21:
        if (A06(r15, r16, blockSizeKey) == false) goto L37;
        boolean r4 = A04(r15, r5);
        String[] r6 = A00;
        if (r6[6].length() == r6[2].length()) goto L31;
        A00[5] = "ZQIN96dVqGvu4yOtVUW9aMiWArn7PKuc";
        if (r4 == false) goto L38;
        return true;
    L38:
        return false;
    L31:
        throw new RuntimeException();
    L37:
        return false;
    L33:
        return false;
    L28:
        r3 = false;
        goto L12
    L29:
        r8 = false;
        goto L8
    }

    public static boolean A08(C1084Mk r3, Z5 r4, boolean r5, Z0 r6) {
        long r7 = r3.A0S();     // Catch: NumberFormatException -> L13
        if (r5 == true) goto L6;
        long utf8Value = r4.A03;
        long utf8Value2 = utf8Value * r7;
    L7:
        r6.A00 = utf8Value2;
        if (A00[5].charAt(9) != 'G') goto L10;
        String[] r8 = A00;
        r8[6] = "O3SHgxsLwvy5FJDTB";
        r8[2] = "742QlVi73sOs";
        return true;
    L10:
        throw new RuntimeException();
    L6:
        utf8Value2 = r7;
    L13:
        return false;
    }

    public static boolean A09(Q3 r8, Z5 r9, int r10, Z0 r11) throws IOException {
        long r3 = r8.A9L();
        byte[] r7 = new byte[2];
        r8.AI7(r7, 0, 2);
        if ((((r7[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r7[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) == r10) goto L6;
        r8.AK4();
        r8.A4X((int) (r3 - r8.A9Q()));
        return false;
    L6:
        C1084Mk r5 = new C1084Mk(16);
        System.arraycopy(r7, 0, r5.A0l(), 0, 2);
        byte[] frameStartBytes = r5.A0l();
        r5.A0e(AbstractC1387Yx.A00(r8, frameStartBytes, 2, 14));
        r8.AK4();
        r8.A4X((int) (r3 - r8.A9Q()));
        return A07(r5, r9, r10, r11);
    }
}
