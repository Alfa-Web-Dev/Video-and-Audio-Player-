package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1371Yh {
    public static byte[] A06;
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final String A04;
    public final List<byte[]> A05;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1371Yh A00(C1084Mk r9) throws L9 {
        r9.A0g(4);     // Catch: ArrayIndexOutOfBoundsException -> L18
        int r5 = (r9.A0I() & 3) + 1;     // Catch: ArrayIndexOutOfBoundsException -> L18
        if (r5 == 3) goto L17;
        ArrayList r4 = new ArrayList();     // Catch: ArrayIndexOutOfBoundsException -> L18
        int r3 = r9.A0I() & 31;     // Catch: ArrayIndexOutOfBoundsException -> L18
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L8;
        r4.add(A03(r9));     // Catch: ArrayIndexOutOfBoundsException -> L18
        r6 = r6 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L18
        goto L6
    L8:
        int r7 = r9.A0I();     // Catch: ArrayIndexOutOfBoundsException -> L18
        int r8 = 0;
    L9:
        if (r8 >= r7) goto L11;
        r4.add(A03(r9));     // Catch: ArrayIndexOutOfBoundsException -> L18
        r8 = r8 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L18
        goto L9
    L11:
        int r10 = -1;
        int r11 = -1;
        float r12 = 1.0f;
        String r13 = null;
        if (r3 <= 0) goto L15;
        byte[] r14 = (byte[]) r4.get(0);     // Catch: ArrayIndexOutOfBoundsException -> L18
        ZD r15 = ZE.A09((byte[]) r4.get(0), r5, r14.length);     // Catch: ArrayIndexOutOfBoundsException -> L18
        r10 = r15.A0A;     // Catch: ArrayIndexOutOfBoundsException -> L18
        r11 = r15.A03;     // Catch: ArrayIndexOutOfBoundsException -> L18
        r12 = r15.A00;     // Catch: ArrayIndexOutOfBoundsException -> L18
        r13 = Lv.A01(r15.A08, r15.A01, r15.A04);     // Catch: ArrayIndexOutOfBoundsException -> L18
    L15:
        return new C1371Yh(r4, r5, r10, r11, r12, r13);
    L17:
        throw new IllegalStateException();     // Catch: ArrayIndexOutOfBoundsException -> L18
    L18:
        e = move-exception;
        throw L9.A01(A01(0, 24, 92), e);
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 106);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A06 = new byte[]{11, 56, 56, 53, 56, -26, 54, 39, 56, 57, 47, 52, 45, -26, 7, 28, 9, -26, 41, 53, 52, 44, 47, 45};
    }

    public C1371Yh(List<byte[]> initializationData, int r3, int r4, int r5, float r6, String r7) {
        this.A05 = initializationData;
        this.A02 = r3;
        this.A03 = r4;
        this.A01 = r5;
        this.A00 = r6;
        this.A04 = r7;
    }

    public static byte[] A03(C1084Mk r3) {
        int r4 = r3.A0M();
        int offset = r3.A09();
        r3.A0g(r4);
        return Lv.A07(r3.A0l(), offset, r4);
    }
}
