package com.facebook.ads.redexgen.X;

import android.os.Handler;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0802Bh extends AbstractRunnableC2321oq {
    public final /* synthetic */ C0798Bd A00;

    public C0802Bh(C0798Bd r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        if (C0798Bd.A0V(this.A00) == true) goto L6;
        final int r3 = this.A00.getCurrentPositionInMillis();
        C0798Bd.A0A(this.A00).A02(new C5U(r3));
        C0798Bd.A0B(this.A00).A01(r3, this.A00.getDuration(), C0798Bd.A09(this.A00).A0F());
        Handler r4 = C0798Bd.A08(this.A00);
        int currentPositionMs = C0798Bd.A07(this.A00);
        r4.postDelayed(this, currentPositionMs);
        return;
    }
}
