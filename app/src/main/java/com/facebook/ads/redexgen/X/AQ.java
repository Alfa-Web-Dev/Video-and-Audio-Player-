package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class AQ implements InterfaceC1365Yb {
    public AQ() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1365Yb
    public final long A6L() {
        return System.nanoTime();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1365Yb
    public final void ALN(Object r3, long r4) throws InterruptedException {
        r3.wait(r4);
    }
}
