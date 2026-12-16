package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0941Gr extends AbstractRunnableC2321oq {
    public final /* synthetic */ C0940Gq A00;

    public C0941Gr(C0940Gq r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        C0940Gq.A0A(this.A00, false);
        if (C0940Gq.A04(this.A00).getQueue().isEmpty() == false) goto L6;
        C0940Gq.A04(this.A00).execute(C0940Gq.A02(this.A00));
        return;
    }
}
