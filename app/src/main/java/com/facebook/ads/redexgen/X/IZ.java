package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class IZ implements InterfaceC1983jH {
    public final /* synthetic */ AbstractC1962iw A00;

    public IZ(AbstractC1962iw r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final View A7s(int r3) {
        return this.A00.A20(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final int A7u(View r4) {
        C1963ix r3 = (C1963ix) r4.getLayoutParams();
        return this.A00.A1i(r4) + r3.bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final int A7v(View r4) {
        C1963ix r3 = (C1963ix) r4.getLayoutParams();
        return this.A00.A1n(r4) - r3.topMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final int A9J() {
        return this.A00.A1U() - this.A00.A1a();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final int A9K() {
        return this.A00.A1d();
    }
}
