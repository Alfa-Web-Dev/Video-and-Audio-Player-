package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class G4 extends AbstractRunnableC2321oq {
    public final /* synthetic */ C2373pi A00;

    public G4(C2373pi r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        if (this.A00.A05() == false) goto L6;
        C2373pi.A03(this.A00);
        C2373pi.A01(this.A00).postDelayed(this, C2373pi.A00(this.A00));
        return;
    }
}
