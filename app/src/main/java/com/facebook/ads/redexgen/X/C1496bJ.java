package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1496bJ {
    public static byte[] A0B;
    public static String[] A0C;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public final int[] A09;
    public final C1084Mk A0A;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0B, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 20);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A0B = new byte[]{34, 57, 36, 34, 39, 39, 56, 37, 35, 50, 51, 119, 53, 62, 35, 119, 36, 35, 37, 50, 54, 58, 119, 37, 50, 33, 62, 36, 62, 56, 57};
    }

    static {
        A0C = new String[]{"HGPuB8qmuxBgpGTqkkjvYzrCDskUp", "sF6fS75l2Cff0tziaX", "Zza04ks", "dNGMYSaiVbuE60ePOHja3XP4IlV", "q5npa5t", "wgntkRyUJ0qfijEJi4TyzmgID1", "fepOHmymjACox7eFs8FhQnXrtP3Evpqq", "KxtJjVrZLWzYUfpgJdwgfb5Z4AGZ"};
        A01();
    }

    public C1496bJ() {
        this.A09 = new int[255];
        this.A0A = new C1084Mk(255);
    }

    public final void A02() {
        this.A03 = 0;
        this.A04 = 0;
        this.A05 = 0;
        this.A08 = 0;
        this.A07 = 0;
        this.A06 = 0;
        this.A02 = 0;
        this.A01 = 0;
        this.A00 = 0;
    }

    public final boolean A03(Q3 r3) throws IOException {
        return A04(r3, -1);
    }

    public final boolean A04(Q3 r11, long r12) throws IOException {
        if (r11.A9Q() != r11.A9L()) goto L21;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A07(r3);
        this.A0A.A0d(4);
    L7:
        if (r12 != (-1)) goto L9;
    L10:
        byte[] r5 = this.A0A.A0l();
        if (A0C[1].length() != 18) goto L13;
        A0C[0] = "talPG6FYcHiBUTQzt0zzTBAf7LU39";
        if (AbstractC1387Yx.A04(r11, r5, 0, 4, true) == false) goto L23;
        this.A0A.A0f(0);
        if (this.A0A.A0Q() == 1332176723) goto L18;
        r11.ALM(1);
        goto L7
    L18:
        r11.AK4();
        return true;
    L23:
        if (r12 == (-1)) goto L27;
        if (r11.A9Q() < r12) goto L27;
    L29:
        return false;
    L27:
        if (r11.ALJ(1) == (-1)) goto L29;
    L13:
        throw new RuntimeException();
    L9:
        if ((r11.A9Q() + 4) >= r12) goto L23;
    L21:
        r3 = false;
        goto L5
    }

    public final boolean A05(Q3 r9, boolean r10) throws IOException {
        A02();
        this.A0A.A0d(27);
        if (AbstractC1387Yx.A04(r9, this.A0A.A0l(), 0, 27, r10) == true) goto L5;
    L6:
        return false;
    L5:
        if (this.A0A.A0Q() != 1332176723) goto L6;
        this.A03 = this.A0A.A0I();
        if (this.A03 == 0) goto L13;
        if (r10 == false) goto L12;
        return false;
    L12:
        throw L9.A00(A00(0, 31, 67));
    L13:
        this.A04 = this.A0A.A0I();
        this.A05 = this.A0A.A0N();
        this.A08 = this.A0A.A0O();
        this.A07 = this.A0A.A0O();
        this.A06 = this.A0A.A0O();
        this.A02 = this.A0A.A0I();
        this.A01 = this.A02 + 27;
        this.A0A.A0d(this.A02);
        if (AbstractC1387Yx.A04(r9, this.A0A.A0l(), 0, this.A02, r10) == true) goto L16;
        return false;
    L16:
        int r3 = 0;
    L17:
        int i3 = this.A02;
        if (r3 >= i3) goto L20;
        int[] r4 = this.A09;
        int i4 = this.A0A.A0I();
        r4[r3] = i4;
        int r5 = this.A00;
        int i5 = this.A09[r3];
        this.A00 = r5 + i5;
        r3 = r3 + 1;
        goto L17
    L20:
        return true;
    }
}
