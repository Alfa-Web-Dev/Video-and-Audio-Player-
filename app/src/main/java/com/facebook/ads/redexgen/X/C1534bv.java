package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import androidx.media3.muxer.WebmConstants;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1534bv {
    public static byte[] A02;
    public static String[] A03;
    public static final Pattern A04 = null;
    public static final Pattern A05 = null;
    public static final Pattern A06 = null;
    public static final Pattern A07 = null;
    public final int A00;
    public final PointF A01;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 59);
        if (A03[2].charAt(9) == '5') goto L9;
        A03[2] = "6qz2bz4OX7RDs3QoRSkwDXP6RYd92hSp";
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A05() {
        A02 = new byte[]{32, 44, 21, 6, 17, 17, 10, 7, 6, 67, 11, 2, 16, 67, 1, 12, 23, 11, 67, 63, 19, 12, 16, 75, 27, 79, 26, 74, 67, 2, 13, 7, 67, 63, 14, 12, 21, 6, 75, 27, 82, 79, 26, 82, 79, 27, 81, 79, 26, 81, 74, 88, 67, 22, 16, 10, 13, 4, 67, 63, 19, 12, 16, 67, 21, 2, 15, 22, 6, 16, 77, 67, 12, 21, 6, 17, 17, 10, 7, 6, 94, 68, 74, 106, 120, 74, 109, 96, 117, 124, 55, 86, 111, 124, 107, 107, 112, 125, 124, 106, 59, 59, 6, 9, 79, 59, 3, 76, 78, 48, 48, 1, 3, 26, 9, 48, 68, 73, 93, 72, 31, 64, 73, 93, 72, 31, 64, 68, 73, 93, 72, 31, 69, 64, 68, 73, 93, 72, 31, 69, 68, 83, 86, 64, 73, 93, 72, 31, 64, 73, 93, 72, 31, 69, 83, 48, 69, 48, 48, 28, 3, 31, 48, 68, 68, 73, 93, 72, 31, 69, 64, 68, 73, 93, 72, 31, 69, 48, 69, 45, 2, 91, 45, 21, 90, 89, 78, 75, 45, 95, 45, 21, 90, 88, 78, 45, 2, 91, 57, 30, 77, 62, 59, 24, 56, 79, 76, 57, 24};
    }

    static {
        A03 = new String[]{"kW1hDeNUtC10tqWJP3kbzfKlhjVFHikh", "phn6Qh3zA2H9XBtM6W9ZZ8JCFp5sv", "lkpgTxM7MOA4iC9TmWryDFWtGOdOqOFL", "7UyNPDcne8Q0yRa025pCMg2HdCA5Dbez", "3Kx5IGch5tgSdy5M7bYxpCLUwpyZwknX", "z2w3aRxGr2SVMLOZGPUrF1YfiYRiOJHA", "7haUnRF2jWU0H8OvFrVCTPnNTVf2pYkO", "PPb2ojmgml1Rr7V32yKrumDvrKyyOdFK"};
        A05();
        A05 = Pattern.compile(A03(198, 11, 94));
        String r4 = A03(WebmConstants.MkvEbmlElement.CUE_TIME, 19, 74);
        A07 = Pattern.compile(N1.A0n(A03(157, 22, 87), new Object[]{r4}));
        A06 = Pattern.compile(N1.A0n(A03(109, 48, 87), new Object[]{r4}));
        A04 = Pattern.compile(A03(100, 9, 92));
    }

    public C1534bv(int r3, PointF r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public static int A00(String r3) {
        Matcher r4 = A04.matcher(r3);
        if (r4.find() == true) goto L5;
        return -1;
    L5:
        return C1537by.A03((String) AbstractC1062Ln.A01(r4.group(1)));
    }

    public static PointF A01(String r7) {
        Matcher r5 = A07.matcher(r7);
        Matcher r3 = A06.matcher(r7);
        boolean r4 = r5.find();
        boolean r6 = r3.find();
        if (r4 == false) goto L9;
        if (r6 == false) goto L6;
        MV.A06(A03(82, 18, 34), A03(1, 81, 88) + r7 + A03(0, 1, 60));
    L6:
        String r8 = r5.group(1);
        String r9 = r5.group(2);
    L8:
        return new PointF(Float.parseFloat(((String) AbstractC1062Ln.A01(r8)).trim()), Float.parseFloat(((String) AbstractC1062Ln.A01(r9)).trim()));
    L9:
        if (r6 == false) goto L11;
        r8 = r3.group(1);
        r9 = r3.group(2);
        goto L8
    L11:
        return null;
    }

    public static C1534bv A02(String r6) {
        int parsedAlignment = -1;
        PointF r3 = null;
        Matcher r5 = A05.matcher(r6);
    L3:
        boolean r7 = r5.find();
        if (A03[1].length() == 27) goto L17;
        A03[3] = "5j4W49oWo7V2aba71yHq1gnFYjcOXEId";
        if (r7 == false) goto L15;
        String r4 = (String) AbstractC1062Ln.A01(r5.group(1));
        PointF r8 = A01(r4);     // Catch: RuntimeException -> L19
        if (r8 == null) goto L20;
        r3 = r8;
    L20:
        int r9 = A00(r4);     // Catch: RuntimeException -> L18
        if (r9 == (-1)) goto L3;
        parsedAlignment = r9;
        goto L3
    L15:
        return new C1534bv(parsedAlignment, r3);
    L17:
        throw new RuntimeException();
    }

    public static String A04(String r3) {
        return A05.matcher(r3).replaceAll(A03(0, 0, 71));
    }
}
