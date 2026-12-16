package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ZN {
    public final int A00;
    public final int A01;
    public final int A02;
    public final byte[] A03;

    public ZN(int r3, byte[] r4, int r5, int r6) {
        this.A01 = r3;
        this.A03 = r4;
        this.A02 = r5;
        this.A00 = r6;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        ZN r6 = (ZN) r5;
        if (this.A01 == r6.A01) goto L13;
    L19:
        return false;
    L13:
        if (this.A02 != r6.A02) goto L19;
        if (this.A00 != r6.A00) goto L19;
        if (Arrays.equals(this.A03, r6.A03) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        int result = this.A01;
        int r3 = result * 31;
        int result2 = Arrays.hashCode(this.A03);
        int result3 = (((r3 + result2) * 31) + this.A02) * 31;
        int result4 = this.A00;
        return result3 + result4;
    }
}
