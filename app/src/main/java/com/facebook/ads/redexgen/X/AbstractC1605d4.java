package com.facebook.ads.redexgen.X;

import androidx.media3.extractor.ts.TsExtractor;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1605d4 {
    public static String[] A00;

    static {
        A00 = new String[]{CampaignEx.JSON_KEY_AD_Q, "", "cPr4W3", "kHXWkKmkRb2eUHnaHguQys1Si10FXsIA", "uZFKxIG3z3l5tcvE1Z6QufsEmHWnbqe6", "qN4HGXOIb", "YM48h", "AHYaa4vORgLBjrBGzfRTL0sqCQyhHS18"};
    }

    public static int A00(byte[] r5, int r6, int r7) {
    L2:
        if (r6 >= r7) goto L10;
        byte r4 = r5[r6];
        String[] r3 = A00;
        String r8 = r3[3];
        String r9 = r3[7];
        int r10 = r8.charAt(6);
        int position = r9.charAt(6);
        if (r10 == position) goto L9;
        String[] r11 = A00;
        r11[0] = "U";
        r11[6] = "9vOO0";
        if (r4 == 71) goto L10;
        r6 = r6 + 1;
        goto L2
    L9:
        throw new RuntimeException();
    L10:
        return r6;
    }

    public static long A01(C1084Mk r9, int r10, int r11) {
        r9.A0f(r10);
        if (r9.A07() >= 5) goto L5;
        return -9223372036854775807L;
    L5:
        int pid = r9.A0C();
        int tsPacketHeader = 8388608 & pid;
        if (tsPacketHeader == 0) goto L8;
        return -9223372036854775807L;
    L8:
        int tsPacketHeader2 = 2096896 & pid;
        if ((tsPacketHeader2 >> 8) == r11) goto L11;
        return -9223372036854775807L;
    L11:
        int tsPacketHeader3 = pid & 32;
        boolean r6 = true;
        if (tsPacketHeader3 == 0) goto L16;
        int tsPacketHeader4 = 1;
    L14:
        if (tsPacketHeader4 != 0) goto L17;
        return -9223372036854775807L;
    L17:
        int tsPacketHeader5 = r9.A0I();
        if (tsPacketHeader5 < 7) goto L35;
        int r4 = r9.A07();
        if (A00[4].charAt(29) == 90) goto L34;
        A00[5] = "kSPQfSkaSYbD7hJ";
        if (r4 < 7) goto L35;
        int tsPacketHeader6 = r9.A0I();
        if ((tsPacketHeader6 & 16) != 16) goto L30;
    L25:
        if (r6 == false) goto L35;
        String[] r3 = A00;
        String r5 = r3[3];
        String r7 = r3[7];
        int pid2 = r5.charAt(6);
        int tsPacketHeader7 = r7.charAt(6);
        if (pid2 == tsPacketHeader7) goto L31;
        String[] r8 = A00;
        r8[2] = "1UwvFb";
        r8[1] = "";
        byte[] r12 = new byte[6];
        int tsPacketHeader8 = r12.length;
        r9.A0k(r12, 0, tsPacketHeader8);
        return A02(r12);
    L31:
        byte[] r13 = new byte[6];
        int tsPacketHeader9 = r13.length;
        r9.A0k(r13, 0, tsPacketHeader9);
        return A02(r13);
    L30:
        r6 = false;
        goto L25
    L34:
        throw new RuntimeException();
    L35:
        return -9223372036854775807L;
    L16:
        tsPacketHeader4 = 0;
        goto L14
    }

    public static long A02(byte[] r9) {
        return (((((((long) r9[0]) & 255) << 25) | ((((long) r9[1]) & 255) << 17)) | ((((long) r9[2]) & 255) << 9)) | ((((long) r9[3]) & 255) << 1)) | ((255 & ((long) r9[4])) >> 7);
    }

    public static boolean A03(byte[] r6, int r7, int r8, int r9) {
        int r4 = 0;
        int r3 = -4;
    L4:
        if (r3 > 4) goto L22;
        int r5 = (r3 * TsExtractor.TS_PACKET_SIZE) + r9;
        String[] r10 = A00;
        String r11 = r10[3];
        String r12 = r10[7];
        int i3 = r11.charAt(6);
        int consecutiveSyncByteCount = r12.charAt(6);
        if (i3 == consecutiveSyncByteCount) goto L21;
        A00[5] = "yLEdlsl7C97OfRYEy8LQZix7JYsmYm";
        if (r5 < r7) goto L12;
        if (r5 >= r8) goto L12;
        int i4 = r6[r5];
        if (i4 != 71) goto L12;
        r4 = r4 + 1;
        if (r4 != 5) goto L13;
        int i5 = A00[5].length();
        if (i5 == 29) goto L21;
        String[] r13 = A00;
        r13[0] = "8";
        r13[6] = "tDl2F";
        return true;
    L13:
        r3 = r3 + 1;
    L12:
        r4 = 0;
    L21:
        throw new RuntimeException();
    L22:
        return false;
    }
}
