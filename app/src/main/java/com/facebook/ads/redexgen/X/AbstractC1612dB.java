package com.facebook.ads.redexgen.X;

import android.util.Pair;
import androidx.media3.extractor.WavUtil;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1612dB {
    public static byte[] A00;

    static {
        A05();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1610d9 A02(Q3 r15) throws IOException {
        C1084Mk r7 = new C1084Mk(16);
        C1611dA r6 = A03(WavUtil.FMT_FOURCC, r15, r7);
        if (r6.A01 < 16) goto L11;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
        r15.AI7(r7.A0l(), 0, 16);
        r7.A0f(0);
        int r8 = r7.A0G();
        int r9 = r7.A0G();
        int r10 = r7.A0F();
        int r11 = r7.A0F();
        int r12 = r7.A0G();
        int r13 = r7.A0G();
        int r4 = ((int) r6.A01) - 16;
        if (r4 <= 0) goto L10;
        byte[] r14 = new byte[r4];
        r15.AI7(r14, 0, r4);
    L8:
        r15.ALM((int) (r15.A9L() - r15.A9Q()));
        return new C1610d9(r8, r9, r10, r11, r12, r13, r14);
    L10:
        r14 = N1.A07;
        goto L8
    L11:
        r3 = false;
        goto L5
    }

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 102);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{105, 66, 95, 68, 65, 10, 67, 89, 10, 94, 69, 69, 10, 70, 75, 88, 77, 79, 10, 2, 84, 24, 109, 104, 1, 3, 10, 94, 69, 10, 89, 65, 67, 90, 17, 10, 67, 78, 16, 10, 37, 11, 2, 3, 30, 5, 2, 11, 76, 25, 2, 7, 2, 3, 27, 2, 76, 59, 45, 58, 76, 15, 4, 25, 2, 7, 86, 76, 55, 12, 17, 23, 18, 18, 13, 16, 22, 7, 6, 66, 4, 13, 16, 15, 66, 22, 27, 18, 7, 88, 66, 51, 5, 18, 44, 1, 5, 0, 1, 22, 54, 1, 5, 0, 1, 22};
    }

    public static long A00(Q3 r6) throws IOException {
        C1084Mk r3 = new C1084Mk(8);
        C1611dA chunkHeader = C1611dA.A00(r6, r3);
        if (chunkHeader.A00 == 1685272116) goto L6;
        r6.AK4();
        return -1;
    L6:
        r6.A4X(8);
        r3.A0f(0);
        r6.AI7(r3.A0l(), 0, 8);
        long sampleDataSize = r3.A0N();
        r6.ALM(((int) chunkHeader.A01) + 8);
        return sampleDataSize;
    }

    public static Pair<Long, Long> A01(Q3 r4) throws IOException {
        r4.AK4();
        C1611dA r3 = A03(1684108385, r4, new C1084Mk(8));
        r4.ALM(8);
        return Pair.create(Long.valueOf(r4.A9Q()), Long.valueOf(r3.A01));
    }

    public static C1611dA A03(int r6, Q3 r7, C1084Mk r8) throws IOException {
        C1611dA r5 = C1611dA.A00(r7, r8);
    L4:
        if (r5.A00 == r6) goto L10;
        MV.A07(A04(91, 15, 2), A04(40, 28, 10) + r5.A00);
        long r3 = r5.A01 + 8;
        if (r3 > 2147483647L) goto L9;
        r7.ALM((int) r3);
        r5 = C1611dA.A00(r7, r8);
        goto L4
    L9:
        throw L9.A00(A04(0, 40, 76) + r5.A00);
    L10:
        return r5;
    }

    public static boolean A06(Q3 r6) throws IOException {
        C1084Mk r3 = new C1084Mk(8);
        C1611dA r4 = C1611dA.A00(r6, r3);
        if (r4.A00 != 1380533830) goto L5;
    L7:
        r6.AI7(r3.A0l(), 0, 4);
        r3.A0f(0);
        int r5 = r3.A0C();
        if (r5 == 1463899717) goto L11;
        MV.A05(A04(91, 15, 2), A04(68, 23, 4) + r5);
        return false;
    L11:
        return true;
    L5:
        if (r4.A00 == 1380333108) goto L7;
        return false;
    }
}
