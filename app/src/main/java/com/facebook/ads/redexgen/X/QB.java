package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class QB implements ZK {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final InterfaceC1373Yj A06;

    public QB(InterfaceC1373Yj r3, long r4, long r5, long r6, long r8, long r10, long r12) {
        this.A06 = r3;
        this.A03 = r4;
        this.A05 = r5;
        this.A02 = r6;
        this.A04 = r8;
        this.A01 = r10;
        this.A00 = r12;
    }

    public static /* synthetic */ long A00(QB r3) {
        return r3.A05;
    }

    public static /* synthetic */ long A01(QB r3) {
        return r3.A02;
    }

    public static /* synthetic */ long A02(QB r3) {
        return r3.A04;
    }

    public static /* synthetic */ long A03(QB r3) {
        return r3.A01;
    }

    public static /* synthetic */ long A04(QB r3) {
        return r3.A00;
    }

    public final long A05(long r3) {
        return this.A06.ALl(r3);
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r13) {
        return new ZJ(new ZL(r13, C1372Yi.A05(this.A06.ALl(r13), this.A05, this.A02, this.A04, this.A01, this.A00)));
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        return true;
    }
}
