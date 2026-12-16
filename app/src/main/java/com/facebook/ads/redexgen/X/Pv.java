package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Timeline;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Pv {
    public static String[] A0A;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final Timeline A06;
    public final Timeline A07;
    public final C1194Rc A08;
    public final C1194Rc A09;

    static {
        A0A = new String[]{"fk5sAqMkv8U5R8L5LDoZR43jgBapJMxV", "mPOqtBPsVpcOdFXnNCNU24BrvvmZel", "1BVyZBXOFTjLroM2yy", "Wc28UK0c", "FbkdZrb5P0U8wmE7Hh6e1jSfOM4AAO", "3B6Yd03oP2Jrn", "f7MAD2rdfW5RjfvKNTBCIKoG6PNUu4m4", "rmJTYerwSmR65FNy2H3UrIos1JDvprzt"};
    }

    public Pv(long r3, Timeline r4, int r5, C1194Rc r6, long r7, Timeline r8, int r9, C1194Rc r10, long r11, long r13) {
        this.A04 = r3;
        this.A07 = r4;
        this.A01 = r5;
        this.A09 = r6;
        this.A03 = r7;
        this.A06 = r8;
        this.A00 = r9;
        this.A08 = r10;
        this.A02 = r11;
        this.A05 = r13;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 == null) goto L11;
        Class<?> r3 = getClass();
        if (A0A[2].length() == 21) goto L35;
        A0A[3] = "oz45MnEq";
        if (r3 != r7.getClass()) goto L11;
        Pv r8 = (Pv) r7;
        if (this.A04 == r8.A04) goto L15;
    L33:
        return false;
    L15:
        if (this.A01 != r8.A01) goto L33;
        if (this.A03 != r8.A03) goto L33;
        if (this.A00 != r8.A00) goto L33;
        if (this.A02 != r8.A02) goto L33;
        if (this.A05 != r8.A05) goto L33;
        if (A5.A01(this.A07, r8.A07) == false) goto L33;
        if (A5.A01(this.A09, r8.A09) == false) goto L33;
        if (A5.A01(this.A06, r8.A06) == false) goto L33;
        if (A5.A01(this.A08, r8.A08) == false) goto L33;
        return true;
    L35:
        throw new RuntimeException();
    L11:
        return false;
    }

    public final int hashCode() {
        return A5.A00(new Object[]{Long.valueOf(this.A04), this.A07, Integer.valueOf(this.A01), this.A09, Long.valueOf(this.A03), this.A06, Integer.valueOf(this.A00), this.A08, Long.valueOf(this.A02), Long.valueOf(this.A05)});
    }
}
