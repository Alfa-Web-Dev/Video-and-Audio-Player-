package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C8D implements PA {
    public static byte[] A04;
    public static String[] A05;
    public final long A00;
    public final long A01;
    public final long[] A02;
    public final long[] A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C8D A00(long r18, long r20, Z9 r22, C1084Mk r23) {
        long r3 = r20;
        r23.A0g(10);
        int r4 = r23.A0C();
        if (r4 > 0) goto L5;
        return null;
    L5:
        int r5 = r22.A03;
        long r12 = r4;
        if (r5 < 32000) goto L12;
        int r6 = 1152;
    L8:
        long r15 = N1.A0U(r12, ((long) r6) * 1000000, r5);
        int r7 = r23.A0M();
        int r10 = r23.A0M();
        int r13 = r23.A0M();
        r23.A0g(2);
        long r8 = r3 + ((long) r22.A02);
        String[] r9 = A05;
        if (r9[6].length() != r9[0].length()) goto L11;
        A05[1] = "jjhEcnRvoL";
        long[] r14 = new long[r7];
        long[] r16 = new long[r7];
        int r11 = 0;
    L14:
        if (r11 >= r7) goto L29;
        r14[r11] = (((long) r11) * r15) / ((long) r7);
        r16[r11] = Math.max(r3, r8);
        switch(r13) {
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            default: goto L18;
        };
    L21:
        int r17 = r23.A0L();
    L25:
        r3 = r3 + (((long) r17) * ((long) r10));
        r11 = r11 + 1;
        goto L14
    L22:
        r17 = r23.A0K();
        goto L25
    L23:
        r17 = r23.A0M();
        goto L25
    L24:
        r17 = r23.A0I();
        goto L25
    L18:
        if (A05[2].charAt(9) == 'K') goto L27;
        A05[1] = "atFuU";
        return null;
    L27:
        throw new RuntimeException();
    L29:
        if (r18 == (-1)) goto L34;
        if (r18 == r3) goto L34;
        MV.A07(A01(27, 10, 71), A01(2, 25, 102) + r18 + A01(0, 2, 60) + r3);
    L34:
        return new C8D(r14, r16, r15, r3);
    L11:
        throw new RuntimeException();
    L12:
        r6 = 576;
        goto L8
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 13);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A04 = new byte[]{117, 105, -55, -75, -59, -68, -109, -41, -44, -25, -44, -109, -26, -36, -19, -40, -109, -32, -36, -26, -32, -44, -25, -42, -37, -83, -109, -86, -74, -58, -67, -89, -71, -71, -65, -71, -58};
    }

    static {
        A05 = new String[]{"bA4e1z6As", "c3N1v1uaCfxav4Mw3HMG2AQN8swT9mR", "lUu1rO4zNqXJ4ryfhGc2NKn2fiD0uwNg", "YBEtGvAC1dTSw64hRsmMPn68ptyvPiKl", "FIfb8FnnDVgfBaCjZPhXOUWw0EPTPdMZ", "2ykuuNLiacMWDPAdKRmEygel4j9Z7QqQ", "bNTQkpbEj", "DmYGMWHLpnfjbXb4W2CAsypnKs6pLMqu"};
        A02();
    }

    public C8D(long[] r3, long[] r4, long r5, long r6) {
        this.A03 = r3;
        this.A02 = r4;
        this.A01 = r5;
        this.A00 = r6;
    }

    @Override // com.facebook.ads.redexgen.X.PA
    public final long A8K() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r9) {
        int r7 = N1.A0L(this.A03, r9, true, true);
        ZL r6 = new ZL(this.A03[r7], this.A02[r7]);
        if (r6.A01 >= r9) goto L7;
        int tableIndex = this.A03.length;
        if (r7 == (tableIndex - 1)) goto L7;
        int tableIndex2 = r7 + 1;
        long r4 = this.A03[tableIndex2];
        int tableIndex3 = r7 + 1;
        ZL nextSeekPoint = new ZL(r4, this.A02[tableIndex3]);
        return new ZJ(r6, nextSeekPoint);
    L7:
        return new ZJ(r6);
    }

    @Override // com.facebook.ads.redexgen.X.PA
    public final long A9u(long r4) {
        return this.A03[N1.A0L(this.A02, r4, true, true)];
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        return true;
    }
}
