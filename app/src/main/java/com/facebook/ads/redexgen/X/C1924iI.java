package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1924iI {
    public static byte[] A02;
    public static String[] A03;
    public long A00;
    public C1924iI A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 5);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{-34, -34};
    }

    static {
        A03 = new String[]{"bULQ32o9JJN83aCucFVWf9xMaMFfdsau", "BEVDZxUetTHXZyMQk8onv0fPj1ZBZ1Qa", "0vYpub5LBkfCpAgXclsnPo1", "vVWBcEJQjEsfNalmzVe1r7miASaPIW1B", "LFkzDQh", "g5RhG8eWHWtWI7ENz9qYtKd", "50dEOoYhOQRa91fvkd77j3svvS12NHRj", "eQbNRdF"};
        A02();
    }

    public C1924iI() {
        this.A00 = 0;
    }

    private void A01() {
        if (this.A01 != null) goto L6;
        this.A01 = new C1924iI();
        return;
    }

    public final int A03(int r7) {
        if (this.A01 != null) goto L9;
        if (r7 < 64) goto L8;
        return Long.bitCount(this.A00);
    L8:
        return Long.bitCount(this.A00 & ((1 << r7) - 1));
    L9:
        if (r7 >= 64) goto L13;
        return Long.bitCount(this.A00 & ((1 << r7) - 1));
    L13:
        return this.A01.A03(r7 - 64) + Long.bitCount(this.A00);
    }

    public final void A04() {
        this.A00 = 0;
        if (this.A01 == null) goto L6;
        this.A01.A04();
        return;
    }

    public final void A05(int r7) {
        if (r7 >= 64) goto L5;
        long r3 = this.A00 & (~(1 << r7));
        if (A03[1].charAt(31) != 'a') goto L11;
        String[] r4 = A03;
        r4[6] = "FQtQPqX5zshXn4VmNwTVsnzPJS3Krcw4";
        r4[3] = "mEVd87EgPvtBoIzzDeJnjIPIOSUL2jIs";
        this.A00 = r3;
        return;
    L11:
        throw new RuntimeException();
    L5:
        if (this.A01 == null) goto L13;
        this.A01.A05(r7 - 64);
        return;
    }

    public final void A06(int r5) {
        if (r5 < 64) goto L6;
        A01();
        this.A01.A06(r5 - 64);
        return;
    L6:
        this.A00 |= 1 << r5;
    }

    public final void A07(int r12, boolean r13) {
        if (r12 < 64) goto L7;
        A01();
        this.A01.A07(r12 - 64, r13);
        return;
    L7:
        if ((this.A00 & Long.MIN_VALUE) == 0) goto L17;
        boolean r8 = true;
    L9:
        long r4 = (1 << r12) - 1;
        long r3 = this.A00 & r4;
        long r5 = this.A00;
        long mask = ~r4;
        this.A00 = r3 | ((r5 & mask) << 1);
        if (r13 == false) goto L16;
        A06(r12);
    L12:
        if (r8 == false) goto L14;
    L15:
        A01();
        this.A01.A07(0, r8);
        return;
    L14:
        if (this.A01 != null) goto L15;
        return;
    L16:
        A05(r12);
        goto L12
    L17:
        r8 = false;
        goto L9
    }

    public final boolean A08(int r6) {
        if (r6 < 64) goto L7;
        A01();
        return this.A01.A08(r6 - 64);
    L7:
        if ((this.A00 & (1 << r6)) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean A09(int r14) {
        if (r14 < 64) goto L6;
        A01();
        return this.A01.A09(r14 - 64);
    L6:
        long r7 = 1 << r14;
        if ((this.A00 & r7) == 0) goto L16;
        boolean r9 = true;
    L9:
        long mask = this.A00;
        this.A00 = mask & (~r7);
        long r8 = r7 - 1;
        long r4 = this.A00 & r8;
        long mask2 = this.A00;
        long before = ~r8;
        this.A00 = r4 | Long.rotateRight(mask2 & before, 1);
        if (this.A01 != null) goto L12;
    L15:
        return r9;
    L12:
        if (this.A01.A08(0) == false) goto L14;
        A06(63);
    L14:
        this.A01.A09(0);
        goto L15
    L16:
        r9 = false;
        goto L9
    }

    public final String toString() {
        if (this.A01 != null) goto L11;
        long r3 = this.A00;
        if (A03[1].charAt(31) != 'a') goto L7;
        String[] r4 = A03;
        r4[2] = "hJ9KUEYMHtIt6rT1Ez0KfdL";
        r4[5] = "B6CHA8tZa8vt0H5l4hWvu9Y";
        return Long.toBinaryString(r3);
    L7:
        throw new RuntimeException();
    L11:
        return this.A01.toString() + A00(0, 2, 97) + Long.toBinaryString(this.A00);
    }
}
