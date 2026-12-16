package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C5P extends B4 {
    public final /* synthetic */ C0792Ax A00;

    public C5P(C0792Ax r3) {
        this.A00 = r3;
    }

    private final void A00(B5 r5) {
        if (C0792Ax.A02(this.A00) != null) goto L5;
        return;
    L5:
        if (C0792Ax.A07(this.A00) == false) goto L8;
        return;
    L8:
        if (r5.A00().getAction() != 0) goto L17;
        C0792Ax.A01(this.A00).removeCallbacksAndMessages(null);
        if (C0792Ax.A0C(this.A00, EnumC1602d1.A05) == false) goto L13;
        C0792Ax.A04(this.A00);
        C0792Ax.A05(this.A00, true, false);
    L13:
        if (C0792Ax.A0A(this.A00) == false) goto L18;
        C0792Ax.A01(this.A00).postDelayed(new C0793Ay(this), C0792Ax.A00(this.A00));
        return;
    L18:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2174mQ
    public final /* bridge */ /* synthetic */ void A03(C2172mO r3) {
        A00((B5) r3);
    }
}
