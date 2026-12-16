package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C5H extends B4 {
    public final /* synthetic */ C0787As A00;

    public C5H(C0787As r3) {
        this.A00 = r3;
    }

    private final void A00(B5 r3) {
        if (C0787As.A02(this.A00) != null) goto L6;
        return;
    L6:
        if (r3.A00().getAction() != 0) goto L9;
        C0787As.A00(this.A00).removeCallbacksAndMessages(null);
        C0787As.A0B(this.A00, new C1650dn(this));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2174mQ
    public final /* bridge */ /* synthetic */ void A03(C2172mO r3) {
        A00((B5) r3);
    }
}
