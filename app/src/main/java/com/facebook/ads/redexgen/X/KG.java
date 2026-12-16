package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class KG implements InterfaceC2080kr {
    public final boolean A00;

    public abstract void A00();

    public abstract void A01(boolean r3);

    public KG(boolean r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2080kr
    public final void AEJ() {
        if (this.A00 == false) goto L6;
        A00();
        return;
    L6:
        A01(false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2080kr
    public final void AEU() {
        A01(true);
    }
}
