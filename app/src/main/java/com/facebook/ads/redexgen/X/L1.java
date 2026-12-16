package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class L1 {
    public static String[] A05;
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final Object A04;

    static {
        A05 = new String[]{"f6K7DQ97kjhMp6e96IfUD1ROMZN5JpkK", "QwYBycT0FTWZa8nJBY", "3uodYSK8C6OX1LFhx21z1J5DAO9B2Y88", "WfAPzDK4866XuGHShT5nLyHJ8ia15vxZ", "39nAjeasm1UhaxU5R2", "tLevDQRZ", "7oo3R6cem9jVFfi9FmEtuZfAFIL", "J79G1nuGGyRQozDDNXU572mTc7Cw9hmf"};
    }

    public L1(L1 r3) {
        this.A04 = r3.A04;
        this.A00 = r3.A00;
        this.A01 = r3.A01;
        this.A03 = r3.A03;
        this.A02 = r3.A02;
    }

    public L1(Object r3) {
        this(r3, -1);
    }

    public L1(Object r8, int r9, int r10, long r11) {
        this(r8, r9, r10, r11, -1);
    }

    public L1(Object r3, int r4, int r5, long r6, int r7) {
        this.A04 = r3;
        this.A00 = r4;
        this.A01 = r5;
        this.A03 = r6;
        this.A02 = r7;
    }

    public L1(Object r8, long r9) {
        this(r8, -1, -1, r9, -1);
    }

    public final boolean A00() {
        if (this.A00 == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof L1) == true) goto L8;
        return false;
    L8:
        L1 r8 = (L1) r7;
        if (this.A04.equals(r8.A04) == true) goto L11;
    L18:
        return false;
    L11:
        if (this.A00 != r8.A00) goto L18;
        if (this.A01 != r8.A01) goto L18;
        long r3 = this.A03;
        if (A05[5].length() != 8) goto L17;
        A05[6] = "lY5HX9NlvaxNSEjfAfbBVBcWsIPxH7Zc";
        if (r3 != r8.A03) goto L18;
        if (this.A02 != r8.A02) goto L18;
        return true;
    L17:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A04.hashCode();
        int result2 = ((((17 * 31) + result) * 31) + this.A00) * 31;
        int result3 = this.A01;
        int result4 = (((result2 + result3) * 31) + ((int) this.A03)) * 31;
        int result5 = this.A02;
        return result4 + result5;
    }
}
