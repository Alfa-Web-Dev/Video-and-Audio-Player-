package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JZ extends AbstractRunnableC2321oq {
    public final /* synthetic */ HandlerC1802gI A00;

    public JZ(HandlerC1802gI r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        HandlerC1802gI.A06(this.A00).AJa(HandlerC1802gI.A00(this.A00));
        if (AbstractC2208my.A0I(HandlerC1802gI.A07(this.A00)) == false) goto L5;
        this.A00.A0J();
    L5:
        boolean retryScheduled = HandlerC1802gI.A0H(this.A00, AbstractC2208my.A0C(HandlerC1802gI.A07(this.A00)));
        if (retryScheduled == true) goto L11;
        boolean retryScheduled2 = AbstractC2208my.A0E(HandlerC1802gI.A07(this.A00));
        if (retryScheduled2 == true) goto L12;
        AbstractC2155m7.A05(HandlerC1802gI.A07(this.A00));
        return;
    L12:
        return;
    }
}
