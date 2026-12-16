package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0887Eo extends AbstractRunnableC2321oq {
    public final /* synthetic */ C2617tf A00;

    public C0887Eo(C2617tf r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        C2617tf.A05(this.A00);
        if (C2617tf.A06(this.A00) == false) goto L6;
        C2617tf.A00(this.A00).postDelayed(C2617tf.A01(this.A00), 250);
        return;
    }
}
