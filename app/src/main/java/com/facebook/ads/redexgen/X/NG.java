package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class NG implements ZK {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C1610d9 A04;

    public NG(C1610d9 r3, int r4, long r5, long r7) {
        this.A04 = r3;
        this.A00 = r4;
        this.A03 = r5;
        this.A01 = (r7 - r5) / ((long) r3.A02);
        this.A02 = A00(this.A01);
    }

    private long A00(long r9) {
        return N1.A0U(r9 * ((long) this.A00), 1000000, this.A04.A04);
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r14) {
        long r4 = N1.A0T((((long) this.A04.A04) * r14) / (((long) this.A00) * 1000000), 0, this.A01 - 1);
        long r3 = this.A03 + (((long) this.A04.A02) * r4);
        long r7 = A00(r4);
        ZL r9 = new ZL(r7, r3);
        if (r7 >= r14) goto L7;
        if (r4 == (this.A01 - 1)) goto L7;
        long r5 = 1 + r4;
        long r6 = this.A03 + (((long) this.A04.A02) * r5);
        return new ZJ(r9, new ZL(A00(r5), r6));
    L7:
        return new ZJ(r9);
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        return true;
    }
}
