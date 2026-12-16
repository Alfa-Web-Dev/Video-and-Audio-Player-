package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Z7 {
    public static byte[] A09;
    public static String[] A0A;
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final String A07;
    public final List<byte[]> A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Z7 A00(C1084Mk r29) throws L9 {
        r29.A0g(21);     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r19 = r29.A0I() & 3;     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r13 = r29.A0I();     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r12 = 0;
        int r5 = r29.A09();     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r4 = 0;
    L4:
        if (r4 >= r13) goto L9;
        r29.A0g(1);     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r3 = r29.A0M();     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L8;
        int r7 = r29.A0M();     // Catch: ArrayIndexOutOfBoundsException -> L24
        r12 = r12 + (r7 + 4);     // Catch: ArrayIndexOutOfBoundsException -> L24
        r29.A0g(r7);     // Catch: ArrayIndexOutOfBoundsException -> L24
        r6 = r6 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L24
        goto L6
    L8:
        r4 = r4 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L24
        goto L4
    L9:
        r29.A0f(r5);     // Catch: ArrayIndexOutOfBoundsException -> L24
        byte[] r11 = new byte[r12];     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r10 = 0;
        int r18 = -1;
        int r17 = -1;
        int r16 = -1;
        int r15 = -1;
        int r9 = -1;
        float r8 = 1.0f;
        String r26 = null;
        int r14 = 0;
    L10:
        if (r14 >= r13) goto L19;
        int r20 = r29.A0I() & 63;     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r21 = r29.A0M();     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r22 = 0;
    L12:
        if (r22 >= r21) goto L18;
        int r23 = r29.A0M();     // Catch: ArrayIndexOutOfBoundsException -> L24
        System.arraycopy(ZE.A03, 0, r11, r10, ZE.A03.length);     // Catch: ArrayIndexOutOfBoundsException -> L24
        int r110 = r10 + ZE.A03.length;     // Catch: ArrayIndexOutOfBoundsException -> L24
        System.arraycopy(r29.A0l(), r29.A09(), r11, r110, r23);     // Catch: ArrayIndexOutOfBoundsException -> L24
        if (r20 != 33) goto L17;
        if (r22 != 0) goto L17;
        ZB r24 = ZE.A05(r11, r110, r110 + r23);     // Catch: ArrayIndexOutOfBoundsException -> L24
        r18 = r24.A0A;     // Catch: ArrayIndexOutOfBoundsException -> L24
        r17 = r24.A08;     // Catch: ArrayIndexOutOfBoundsException -> L24
        r16 = r24.A02;     // Catch: ArrayIndexOutOfBoundsException -> L24
        r15 = r24.A01;     // Catch: ArrayIndexOutOfBoundsException -> L24
        r9 = r24.A03;     // Catch: ArrayIndexOutOfBoundsException -> L24
        r8 = r24.A00;     // Catch: ArrayIndexOutOfBoundsException -> L24
        r26 = Lv.A03(r24.A07, r24.A0B, r24.A06, r24.A05, r24.A0C, r24.A04);     // Catch: ArrayIndexOutOfBoundsException -> L24
    L17:
        r10 = r110 + r23;     // Catch: ArrayIndexOutOfBoundsException -> L24
        r29.A0g(r23);     // Catch: ArrayIndexOutOfBoundsException -> L24
        r22 = r22 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L24
        goto L12
    L18:
        r14 = r14 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L24
        goto L10
    L19:
        if (r12 != 0) goto L21;
        List r25 = Collections.emptyList();     // Catch: ArrayIndexOutOfBoundsException -> L24
    L22:
        int r27 = r18;
        int r28 = r17;
        float r210 = r8;
        return new Z7(r25, r19 + 1, r27, r28, r210, r26, r16, r15, r9);
    L21:
        r25 = Collections.singletonList(r11);     // Catch: ArrayIndexOutOfBoundsException -> L24
    L24:
        e = move-exception;
        throw L9.A01(A01(0, 25, 39), e);
    }

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A09, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A0A;
        if (r9[1].charAt(30) == r9[0].charAt(30)) goto L11;
        String[] r10 = A0A;
        r10[6] = "OWGNzODCc3sXotxEe2bKsTodwr07GUPT";
        r10[7] = "ajyXzdpkreABZpkMDEnWCkAnbIcU3asn";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 24);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A09 = new byte[]{-124, -79, -79, -82, -79, 95, -81, -96, -79, -78, -88, -83, -90, 95, -121, -124, -107, -126, 95, -94, -82, -83, -91, -88, -90};
    }

    static {
        A0A = new String[]{"zOmLVw1wOYNuCJ1TjwgbMqsIM5Xd7opF", "DAw4BH5fWJuC1obpY7F4FxSeogTwBsQZ", "aXYxY1", "iTPUJszOkDlZsEWmywTZiXhhhCUznJst", "Q6aDniWoDlm9yDNpt2RsHRUKhb3wqfmT", "PKWa1tqjowvfh4JX3", "gayczC2P77oJFgKeJRxvyPW3YGaeKHSf", "4UIRzKxl0gqc5LO5mrecLRijl69UlOly"};
        A02();
    }

    public Z7(List<byte[]> initializationData, int r3, int r4, int r5, float r6, String r7, int r8, int r9, int r10) {
        this.A08 = initializationData;
        this.A05 = r3;
        this.A06 = r4;
        this.A04 = r5;
        this.A00 = r6;
        this.A07 = r7;
        this.A02 = r8;
        this.A01 = r9;
        this.A03 = r10;
    }
}
