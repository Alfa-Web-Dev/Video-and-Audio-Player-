package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JN implements InterfaceC1833gn {
    public Drawable A00;
    public final /* synthetic */ C1832gm A01;

    public JN(C1832gm r3) {
        this.A01 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1833gn
    public final Drawable A7o() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1833gn
    public final C1832gm A7p() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1833gn
    public final boolean A9T() {
        return this.A01.getPreventCornerOverlap();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1833gn
    public final boolean AA4() {
        return this.A01.getUseCompatPadding();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1833gn
    public final void AKd(Drawable r3) {
        this.A00 = r3;
        this.A01.setBackgroundDrawable(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1833gn
    public final void AL4(int r6, int r7, int r8, int r9) {
        this.A01.A05.set(r6, r7, r8, r9);
        C1832gm.A04(this.A01, this.A01.A04.left + r6, this.A01.A04.top + r7, this.A01.A04.right + r8, this.A01.A04.bottom + r9);
    }
}
