package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class XW {
    public static String[] A08;
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public final boolean[] A07;

    static {
        A08 = new String[]{"0tyK0ADICv4wKdYK7zO0aIpXCTAujWTH", "jEFpuqw0tQkNAQYDH3y7ctAa70mXE2BH", "mgTzrmeWAqL9H5RkM3AF3H4MwCyXbFLz", "MpOICz3Ec36sF2e8dpjiTZ7pUq4Hqs4N", "K1I3v9luXEne9Amra3LArTgdwLGOrCyk", "lvNUH5c9DjtnICc", "M3jXIwWF", "CvezMNlmHXUm0GyBJHTQhbG"};
    }

    public XW() {
        this.A07 = new boolean[15];
    }

    public static int A00(long r3) {
        return (int) (r3 % 15);
    }

    public final long A01() {
        if (this.A05 != 0) goto L5;
        return 0;
    L5:
        long r3 = this.A06;
        if (A08[2].charAt(3) != 'z') goto L8;
        A08[7] = "xMd0t6Xf9tkaeaPeSEnATrj";
        return r3 / this.A05;
    L8:
        throw new RuntimeException();
    }

    public final long A02() {
        return this.A06;
    }

    public final void A03() {
        this.A03 = 0;
        this.A05 = 0;
        this.A06 = 0;
        this.A00 = 0;
        Arrays.fill(this.A07, false);
    }

    public final void A04(long r12) {
        if (this.A03 != 0) goto L8;
        this.A02 = r12;
    L5:
        this.A03++;
        this.A04 = r12;
        return;
    L8:
        if (this.A03 != 1) goto L10;
        this.A01 = r12 - this.A02;
        this.A06 = this.A01;
        this.A05 = 1;
        goto L5
    L10:
        long r9 = r12 - this.A04;
        int r8 = A00(this.A03);
        if (Math.abs(r9 - this.A01) > 1000000) goto L16;
        this.A05++;
        this.A06 += r9;
        if (this.A07[r8] == false) goto L5;
        this.A07[r8] = false;
        this.A00--;
        goto L5
    L16:
        if (this.A07[r8] == true) goto L5;
        this.A07[r8] = true;
        this.A00++;
        goto L5
    }

    public final boolean A05() {
        if (this.A03 != 0) goto L7;
        return false;
    L7:
        return this.A07[A00(this.A03 - 1)];
    }

    public final boolean A06() {
        if (this.A03 > 15) goto L5;
    L8:
        return false;
    L5:
        if (this.A00 != 0) goto L8;
        return true;
    }
}
