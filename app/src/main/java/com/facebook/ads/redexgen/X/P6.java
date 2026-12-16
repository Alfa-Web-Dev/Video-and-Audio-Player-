package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class P6 implements InterfaceC1460aj {
    public int A00;
    public int A01;
    public final int A02;
    public final int A03;
    public final C1084Mk A04;

    public P6(P8 r3) {
        this.A04 = r3.A00;
        this.A04.A0f(12);
        this.A02 = this.A04.A0L() & 255;
        this.A03 = this.A04.A0L();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1460aj
    public final int A8l() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1460aj
    public final int A9Y() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1460aj
    public final int AIg() {
        if (this.A02 != 8) goto L7;
        return this.A04.A0I();
    L7:
        if (this.A02 == 16) goto L9;
        int r3 = this.A01;
        this.A01 = r3 + 1;
        if ((r3 % 2) != 0) goto L15;
        this.A00 = this.A04.A0I();
        return (this.A00 & 240) >> 4;
    L15:
        return this.A00 & 15;
    L9:
        return this.A04.A0M();
    }
}
