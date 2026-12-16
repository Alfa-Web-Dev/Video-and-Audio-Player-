package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Et, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0892Et extends AbstractC1528bp {
    public final /* synthetic */ C0888Ep A00;

    public C0892Et(C0888Ep r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1528bp
    public final void A03() {
        if (C0888Ep.A06(this.A00) == false) goto L5;
    L6:
        C0888Ep.A00(this.A00).A05();
    L8:
        if (C0888Ep.A03(this.A00).get() == null) goto L11;
        ((InterfaceC2612ta) C0888Ep.A03(this.A00).get()).AFD();
        return;
    L11:
        return;
    L5:
        if (C0888Ep.A00(this.A00).A07() == true) goto L8;
        goto L6
    }
}
