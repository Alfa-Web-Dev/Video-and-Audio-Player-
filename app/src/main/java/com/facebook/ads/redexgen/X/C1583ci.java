package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1583ci {
    public static String[] A04;
    public static final byte[] A05 = null;
    public int A00;
    public int A01;
    public byte[] A02;
    public boolean A03;

    static {
        A04 = new String[]{"FH7QfcEZGyvjBlIYHtv1m0qDr", "5Zl2dwblbkX6m8G166WzuMI2Ub9aKUHq", "E7nh1WR8P86jgbeK1FJQDa8Vw4em1h", "K3wrG2m6xhACXNATMrYnZq9Olq75yJin", "DCU3IqRwRRhIh", "X0FWhz9pDXt", "O3SkkilEjtUjYXGkQYvFa6FeWEKjSgkj", "oroUdAH2J0J"};
        A05 = new byte[]{0, 0, 1};
    }

    public C1583ci(int r3) {
        this.A02 = new byte[r3];
    }

    public final void A00() {
        this.A03 = false;
        this.A00 = 0;
        this.A01 = 0;
    }

    public final void A01(byte[] r6, int r7, int r8) {
        if (this.A03 == true) goto L5;
        return;
    L5:
        int r9 = r8 - r7;
        int r3 = this.A02.length;
        if (A04[2].length() != 30) goto L8;
        A04[3] = "GV7Yq15ZE6iqVCSYqSdqBHA6ixR9fJcn";
        int readLength = this.A00;
        if (r3 >= (readLength + r9)) goto L14;
        byte[] r4 = this.A02;
        int r5 = this.A00;
        if (A04[0].length() == 25) goto L16;
        A04[6] = "hbLrfcvatORDSrDn2C3KvYG2coE3E3li";
        int readLength2 = (r5 + r9) * 1;
        this.A02 = Arrays.copyOf(r4, readLength2);
        goto L14
    L16:
        A04[6] = "tno0zaTLTLAKNutgeWkuviadQVo650E6";
        int readLength3 = (r5 + r9) * 2;
        this.A02 = Arrays.copyOf(r4, readLength3);
    L14:
        byte[] r10 = this.A02;
        int readLength4 = this.A00;
        System.arraycopy(r6, r7, r10, readLength4, r9);
        int readLength5 = this.A00;
        this.A00 = readLength5 + r9;
        return;
    L8:
        throw new RuntimeException();
    }

    public final boolean A02(int r4, int r5) {
        if (this.A03 == false) goto L12;
        this.A00 -= r5;
        if (this.A01 == 0) goto L7;
    L14:
        this.A03 = false;
        return true;
    L7:
        if (r4 != 181) goto L14;
        this.A01 = this.A00;
    L9:
        A01(A05, 0, A05.length);
        return false;
    L12:
        if (r4 != 179) goto L9;
        this.A03 = true;
        goto L9
    }
}
