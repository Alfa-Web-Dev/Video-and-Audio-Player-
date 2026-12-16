package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C8C implements PA {
    public static byte[] A06;
    public static String[] A07;
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long[] A05;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 61);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A06 = new byte[]{53, 57, 55, 38, 33, 40, 79, 11, 14, 27, 14, 79, 28, 6, 21, 10, 79, 2, 6, 28, 2, 14, 27, 12, 7, 85, 79, 44, 29, 26, 19, 39, 17, 17, 31, 17, 6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r15) {
        if (ABR() == false) goto L5;
        long r3 = N1.A0T(r15, 0, this.A04);
        double r8 = (r3 * 100.0d) / this.A04;
        String[] r4 = A07;
        if (r4[1].length() != r4[5].length()) goto L9;
        String[] r5 = A07;
        r5[7] = "nxnS3Iyg9PiuUdWtqhBJQvBJGWbhZfSg";
        r5[4] = "1oEjCPIpwi3C7MyFSVvQFWTEeeNlBH3O";
        if (r8 > 0.0d) goto L16;
        double r6 = 0.0d;
    L14:
        return new ZJ(new ZL(r3, this.A03 + N1.A0T(Math.round((r6 / 256.0d) * this.A02), this.A00, this.A02 - 1)));
    L16:
        if (r8 < 100.0d) goto L18;
        r6 = 256.0d;
        goto L14
    L18:
        int r7 = (int) r8;
        long[] r9 = (long[]) AbstractC1062Ln.A02(this.A05);
        double r10 = r9[r7];
        if (r7 != 99) goto L22;
        double r11 = 256.0d;
    L21:
        r6 = ((r11 - r10) * (r8 - ((double) r7))) + r10;
        goto L14
    L22:
        r11 = r9[r7 + 1];
        goto L21
    L9:
        throw new RuntimeException();
    L5:
        return new ZJ(new ZL(0, this.A03 + ((long) this.A00)));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.PA
    public final long A9u(long r14) {
        long r15 = r14 - this.A03;
        if (ABR() == true) goto L5;
        return 0;
    L5:
        if (r15 <= this.A00) goto L26;
        long[] r3 = (long[]) AbstractC1062Ln.A02(this.A05);
        double r4 = (r15 * 256.0d) / this.A02;
        int r5 = N1.A0L(r3, (long) r4, true, true);
        long r11 = A00(r5);
        long r8 = r3[r5];
        long r6 = A00(r5 + 1);
        if (r5 != 99) goto L21;
        long r7 = 256;
    L12:
        if (r8 != r7) goto L18;
        double r9 = 0.0d;
        if (A07[2].charAt(1) == 'Q') goto L23;
        A07[0] = "ueEX";
    L17:
        return Math.round((r6 - r11) * r9) + r11;
    L23:
        throw new RuntimeException();
    L18:
        double r10 = r4 - r8;
        String[] r12 = A07;
        if (r12[3].length() == r12[6].length()) goto L25;
        String[] r13 = A07;
        r13[1] = "dAQlRgg5QkuGXjliK7E";
        r13[5] = "DLUTf60wXPxv8TEoq0F";
        r9 = r10 / (r7 - r8);
        goto L17
    L25:
        throw new RuntimeException();
    L21:
        r7 = r3[r5 + 1];
        goto L12
    L26:
        return 0;
    }

    static {
        A07 = new String[]{"2icu", "B1mvOt7GkHbPF2TtK7X", "pwBOz21jQxIaXXFUVlm8ueXuTAny3iEF", "ISgGsIP", "UZOBFuQkU6lCREC17idqsI9J9nMogxu1", "jF2Onx4fIdhG58rhfua", "ifZhvt9ghZ", "suE1VeL5mSWFetVzskM26xFxAQQfG2iy"};
        A03();
    }

    public C8C(long r10, int r12, long r13) {
        this(r10, r12, r13, -1, null);
    }

    public C8C(long r4, int r6, long r7, long r9, long[] r11) {
        this.A03 = r4;
        this.A00 = r6;
        this.A04 = r7;
        this.A05 = r11;
        this.A02 = r9;
        long r3 = -1;
        if (r9 != (-1)) goto L6;
    L4:
        this.A01 = r3;
        return;
    L6:
        r3 = r4 + r9;
        goto L4
    }

    private long A00(int r5) {
        return (this.A04 * ((long) r5)) / 100;
    }

    public static C8C A01(long durationUs, long dataSize, Z9 r20, C1084Mk r21) {
        int r5 = r20.A04;
        int r4 = r20.A03;
        int r3 = r21.A0C();
        if ((r3 & 1) != 1) goto L6;
        int r6 = r21.A0L();
        if (r6 == 0) goto L28;
        long r11 = N1.A0U(r6, ((long) r5) * 1000000, r4);
        if ((r3 & 6) != 6) goto L11;
        long r13 = r21.A0Q();
        long[] r15 = new long[100];
        int r7 = 0;
    L13:
        if (r7 >= 100) goto L20;
        long r8 = r21.A0I();
        String[] r9 = A07;
        String r10 = r9[7];
        String r12 = r9[4];
        int r14 = r10.charAt(12);
        int i3 = r12.charAt(12);
        if (r14 == i3) goto L18;
        A07[2] = "bCdxHBjEQ3bU3PwRoZGtHXPzNO9Tmadn";
        r15[r7] = r8;
        r7 = r7 + 1;
        goto L13
    L18:
        throw new RuntimeException();
    L20:
        if (durationUs == (-1)) goto L25;
        if (durationUs == (dataSize + r13)) goto L25;
        MV.A07(A02(27, 10, 73), A02(2, 25, 82) + durationUs + A02(0, 2, 36) + (dataSize + r13));
    L25:
        return new C8C(dataSize, r20.A02, r11, r13, r15);
    L11:
        return new C8C(dataSize, r20.A02, r11);
    L28:
        return null;
    L6:
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.PA
    public final long A8K() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        if (this.A05 == null) goto L6;
        return true;
    L6:
        return false;
    }
}
