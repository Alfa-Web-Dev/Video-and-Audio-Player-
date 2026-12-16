package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class WG {
    public final long A00;
    public final long A01;

    public WG(long r3, long r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof WG) == true) goto L8;
        return false;
    L8:
        WG r8 = (WG) r7;
        if (this.A01 == r8.A01) goto L11;
    L13:
        return false;
    L11:
        if (this.A00 != r8.A00) goto L13;
        return true;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
