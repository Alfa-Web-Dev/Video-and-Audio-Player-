package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class M4 extends AbstractRunnableC2321oq {
    public final /* synthetic */ C1717eu A00;

    public M4(C1717eu r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        C1717eu.A0B(this.A00);
        C1717eu.A00(this.A00).A06();
        C1717eu.A05(this.A00).countDown();
    }
}
