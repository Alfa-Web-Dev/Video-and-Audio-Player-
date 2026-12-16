package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1843gx {
    public static byte[] A00;
    public static String[] A01;
    public static final ThreadLocal<double[]> A02 = null;

    public static String A07(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 52);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A08() {
        A00 = new byte[]{-104, -93, -89, -97, -104, 87, -92, -84, -86, -85, 87, -103, -100, 87, -103, -100, -85, -82, -100, -100, -91, 87, 103, 87, -104, -91, -101, 87, 105, 108, 108, 101, -72, -73, -71, -63, -67, -56, -59, -53, -60, -70, 118, -71, -73, -60, 118, -60, -59, -54, 118, -72, -69, 118, -54, -56, -73, -60, -55, -62, -53, -71, -69, -60, -54, -112, 118, 121, -11, -5, -6, -34, -1, 0, -90, -13, -5, -7, -6, -90, -18, -25, -4, -21, -90, -25, -90, -14, -21, -12, -19, -6, -18, -90, -11, -20, -90, -71, -76};
    }

    static {
        A01 = new String[]{"5xFyhJyAmXwpndJ9EoKqTFqqLI0O0t2g", "XKBE22ujheeLcTYagdBtfv4d5l35c1GL", "dLXeMiu6Rni", "1iBW7", "i8dAz", "3kaHypJVzQjnFbgNDhrnWnyYOdOCg92b", "E8vO87QQkuay4qK7aMyGFQLc0ZjeOzJS", "6MpCOYCclTS"};
        A08();
        A02 = new ThreadLocal();
    }

    public static double A00(int r3) {
        double[] r4 = A0B();
        A0A(r3, r4);
        return r4[1] / 100.0d;
    }

    public static double A01(int r5, int r6) {
        if (Color.alpha(r6) != 255) goto L10;
        if (Color.alpha(r5) >= 255) goto L7;
        r5 = A04(r5, r6);
    L7:
        double luminance2 = A00(r5) + 0.05d;
        double luminance1 = A00(r6) + 0.05d;
        return Math.max(luminance2, luminance1) / Math.min(luminance2, luminance1);
    L10:
        throw new IllegalArgumentException(A07(32, 36, 34) + Integer.toHexString(r6));
    }

    public static int A02(int r4, int r5) {
        if (r5 < 0) goto L12;
        String[] r3 = A01;
        String r6 = r3[7];
        String r7 = r3[2];
        if (r6.length() != r7.length()) goto L6;
        String[] r8 = A01;
        r8[4] = "QbRpT";
        r8[3] = "VTwjf";
        if (r5 > 255) goto L12;
        return (16777215 & r4) | (r5 << 24);
    L6:
        throw new RuntimeException();
    L12:
        throw new IllegalArgumentException(A07(0, 32, 3));
    }

    public static int A03(int r3, int r4) {
        return 255 - (((255 - r4) * (255 - r3)) / 255);
    }

    public static int A04(int r7, int r8) {
        int r6 = Color.alpha(r8);
        int r5 = Color.alpha(r7);
        int g3 = A03(r5, r6);
        int fgAlpha = Color.red(r7);
        int bgAlpha = Color.red(r8);
        int r3 = A06(fgAlpha, r5, bgAlpha, r6, g3);
        int fgAlpha2 = Color.green(r7);
        int bgAlpha2 = Color.green(r8);
        int a3 = A06(fgAlpha2, r5, bgAlpha2, r6, g3);
        int fgAlpha3 = Color.blue(r7);
        int bgAlpha3 = Color.blue(r8);
        return Color.argb(g3, r3, a3, A06(fgAlpha3, r5, bgAlpha3, r6, g3));
    }

    public static int A05(int r6, int r7, float r8) {
        float r5 = 1.0f - r8;
        float r3 = Color.alpha(r6) * r5;
        float inverseRatio = Color.alpha(r7);
        float g3 = r3 + (inverseRatio * r8);
        float r4 = Color.red(r6) * r5;
        float inverseRatio2 = Color.red(r7);
        float r9 = r4 + (inverseRatio2 * r8);
        float a3 = Color.green(r6);
        float inverseRatio3 = Color.green(r7);
        float a4 = (a3 * r5) + (inverseRatio3 * r8);
        float r10 = Color.blue(r6) * r5;
        float inverseRatio4 = Color.blue(r7);
        float b3 = r10 + (inverseRatio4 * r8);
        return Color.argb((int) g3, (int) r9, (int) a4, (int) b3);
    }

    public static int A06(int r3, int r4, int r5, int r6, int r7) {
        if (r7 != 0) goto L5;
        return 0;
    L5:
        int r8 = (r3 * 255) * r4;
        if (A01[5].charAt(28) != 'g') goto L8;
        String[] r9 = A01;
        r9[6] = "EiJ3SZauLYptPcqesCwpBNypQb2YWqb9";
        r9[0] = "xFHbgEBZ8DdXBDb1YuxLeCnMJFT4PyYq";
        return (r8 + ((r5 * r6) * (255 - r4))) / (r7 * 255);
    L8:
        throw new RuntimeException();
    }

    public static void A09(int r16, int r17, int r18, double[] r19) {
        if (r19.length != 3) goto L19;
        double sb = ((double) r16) / 255.0d;
        if (sb >= 0.04045d) goto L17;
        double sb2 = sb / 12.92d;
    L7:
        double sr = ((double) r17) / 255.0d;
        if (sr >= 0.04045d) goto L16;
        double sr2 = sr / 12.92d;
    L10:
        double sb3 = ((double) r18) / 255.0d;
        if (sb3 >= 0.04045d) goto L15;
        double sb4 = sb3 / 12.92d;
    L13:
        double sg = 0.4124d * sb2;
        r19[0] = ((sg + (0.3576d * sr2)) + (0.1805d * sb4)) * 100.0d;
        double sg2 = 0.2126d * sb2;
        r19[1] = ((sg2 + (0.7152d * sr2)) + (0.0722d * sb4)) * 100.0d;
        double sg3 = 0.0193d * sb2;
        r19[2] = ((sg3 + (0.1192d * sr2)) + (0.9505d * sb4)) * 100.0d;
        return;
    L15:
        double sg4 = 0.055d + sb3;
        sb4 = Math.pow(sg4 / 1.055d, 2.4d);
        goto L13
    L16:
        sr2 = Math.pow((sr + 0.055d) / 1.055d, 2.4d);
        goto L10
    L17:
        sb2 = Math.pow((sb + 0.055d) / 1.055d, 2.4d);
        goto L7
    L19:
        throw new IllegalArgumentException(A07(68, 31, 82));
    }

    public static void A0A(int r3, double[] r4) {
        A09(Color.red(r3), Color.green(r3), Color.blue(r3), r4);
    }

    public static double[] A0B() {
        double[] r3 = A02.get();
        if (r3 != null) goto L6;
        double[] r4 = new double[3];
        A02.set(r4);
        return r4;
    L6:
        return r3;
    }
}
