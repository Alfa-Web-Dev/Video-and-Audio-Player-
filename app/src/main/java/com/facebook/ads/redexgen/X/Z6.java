package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.CommentFrame;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.InternalFrame;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Z6 {
    public static byte[] A02;
    public static String[] A03;
    public static final Pattern A04 = null;
    public int A00;
    public int A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A03;
        String r10 = r9[2];
        String r11 = r9[7];
        if (r10.charAt(14) != r11.charAt(14)) goto L6;
        String[] r12 = A03;
        r12[5] = "kHcW9";
        r12[4] = "jyKl2";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 3);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A02 = new byte[]{96, 30, 101, 14, 19, 7, 95, 19, 88, 127, 19, 120, 99, 69, 6, 67, 30, 22, 101, 14, 19, 7, 95, 19, 88, 127, 19, 120, 99, 69, 6, 67, 23, 30, 22, 101, 14, 19, 7, 95, 19, 88, 127, 19, 120, 99, 69, 6, 67, 23, 34, 46, 44, 111, 32, 49, 49, 45, 36, 111, 40, 21, 52, 47, 36, 50, 3, 62, 31, 4, 57, 39, 58, 40};
    }

    static {
        A03 = new String[]{"5C5MgsIa9PpNkbmDIOckXdgN8bNWJu40", "UoSf8BkyJ0is9eJHeJEEd25Yl88Narbs", "cndQmvJK2lbpUHLfTcCybvfaX46x7zx3", "sYzIfM2eIqwRkrW1UDPLJXBmSSC7kLky", "igX8V", "Hcb8m", "5WRfL2xfAQB1OLK5rOEaW3DejC4H2cv3", "zXEKiGH5LBoh71LUM1AArx8kb80jLzb7"};
        A01();
        A04 = Pattern.compile(A00(0, 50, 61));
    }

    public Z6() {
        this.A00 = -1;
        this.A01 = -1;
    }

    private boolean A02(String r6) {
        Matcher r4 = A04.matcher(r6);
        if (r4.find() == true) goto L13;
        return false;
    L13:
        int r3 = Integer.parseInt((String) N1.A0f(r4.group(1)), 16);     // Catch: NumberFormatException -> L12
        int r5 = Integer.parseInt((String) N1.A0f(r4.group(2)), 16);     // Catch: NumberFormatException -> L12
        if (r3 > 0) goto L8;
        if (r5 > 0) goto L8;
        return false;
    L8:
        this.A00 = r3;     // Catch: NumberFormatException -> L12
        this.A01 = r5;     // Catch: NumberFormatException -> L12
        return true;
    L16:
        return false;
    }

    public final boolean A03() {
        if (this.A00 != (-1)) goto L5;
    L8:
        return false;
    L5:
        if (this.A01 == (-1)) goto L8;
        return true;
    }

    public final boolean A04(int r5) {
        int encoderDelay = r5 >> 12;
        int r3 = r5 & 4095;
        if (encoderDelay > 0) goto L5;
        if (r3 > 0) goto L5;
        String[] r4 = A03;
        String r6 = r4[6];
        String r7 = r4[0];
        int encoderPadding = r6.charAt(17);
        if (encoderPadding != r7.charAt(17)) goto L14;
        String[] r8 = A03;
        r8[5] = "Zznty";
        r8[4] = "hZ8yw";
        return false;
    L14:
        throw new RuntimeException();
    L5:
        this.A00 = encoderDelay;
        String[] r9 = A03;
        String r10 = r9[6];
        String r11 = r9[0];
        int encoderPadding2 = r10.charAt(17);
        if (encoderPadding2 != r11.charAt(17)) goto L8;
        String[] r12 = A03;
        r12[2] = "UO2hDT3GmEt5f6LVg4xc25G07U0Y3fAG";
        r12[7] = "BFJ1sfZUnD4e94LvLJfDF6QEMH59jnIu";
        this.A01 = r3;
        return true;
    L8:
        throw new RuntimeException();
    }

    public final boolean A05(Metadata r10) {
        int r3 = 0;
    L3:
        int i3 = r10.A02();
        if (r3 >= i3) goto L30;
        Metadata.Entry r4 = r10.A03(r3);
        boolean r6 = r4 instanceof CommentFrame;
        String r5 = A00(66, 8, 105);
        if (r6 == false) goto L13;
        CommentFrame r7 = (CommentFrame) r4;
        if (r5.equals(r7.A00) == false) goto L29;
        if (A02(r7.A02) == false) goto L29;
        return true;
    L29:
        r3 = r3 + 1;
        goto L3
    L13:
        if ((r4 instanceof InternalFrame) == false) goto L29;
        InternalFrame r8 = (InternalFrame) r4;
        String[] r9 = A03;
        String r11 = r9[5];
        String r12 = r9[4];
        int r13 = r11.length();
        int i4 = r12.length();
        if (r13 != i4) goto L17;
        String[] r14 = A03;
        r14[3] = "9yJoaawEqghSPuG10gvCiNjmpMUaC0Ey";
        r14[1] = "nsXKN93UFUIcnPwZtFdEmqmRUMe5x5wO";
        if (A00(50, 16, 66).equals(r8.A01) == false) goto L29;
        if (r5.equals(r8.A00) == false) goto L29;
        String r15 = r8.A02;
        String[] r16 = A03;
        String r17 = r16[6];
        String r18 = r16[0];
        int r19 = r17.charAt(17);
        int i5 = r18.charAt(17);
        if (r19 != i5) goto L25;
        String[] r20 = A03;
        r20[3] = "YjLtRPolmFhOysJQrTvDO5L2b6I2Jmqf";
        r20[1] = "jBXyBewQrGO9SibG340hsBi5pNaZeqyL";
        if (A02(r15) == false) goto L29;
        return true;
    L25:
        throw new RuntimeException();
    L17:
        throw new RuntimeException();
    L30:
        String[] r21 = A03;
        String r22 = r21[2];
        String r23 = r21[7];
        if (r22.charAt(14) != r23.charAt(14)) goto L33;
        String[] r24 = A03;
        r24[3] = "8wPmvPRk4HC1zIjowmroFW1Z47pu4nv1";
        r24[1] = "wEbgiPywVnyiTKafS8gJZxGNVogztgOX";
        return false;
    L33:
        throw new RuntimeException();
    }
}
