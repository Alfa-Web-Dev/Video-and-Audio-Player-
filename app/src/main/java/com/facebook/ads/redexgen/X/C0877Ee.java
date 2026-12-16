package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0877Ee extends AbstractRunnableC2321oq {
    public final /* synthetic */ AbstractC2653uG A00;

    public C0877Ee(AbstractC2653uG r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        if (this.A00.isPressed() == false) goto L6;
        this.A00.postDelayed(this, AbstractC2653uG.A06(this.A00));
        return;
    L6:
        this.A00.setPressed(true);
        this.A00.postOnAnimationDelayed(AbstractC2653uG.A07(this.A00), 250);
    }
}
