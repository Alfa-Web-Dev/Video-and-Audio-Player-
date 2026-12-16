package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0976Ia implements InterfaceC1983jH {
    public final /* synthetic */ AbstractC1962iw A00;

    public C0976Ia(AbstractC1962iw r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final View A7s(int r3) {
        return this.A00.A20(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final int A7u(View r4) {
        C1963ix r3 = (C1963ix) r4.getLayoutParams();
        return this.A00.A1m(r4) + r3.rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final int A7v(View r4) {
        C1963ix r3 = (C1963ix) r4.getLayoutParams();
        return this.A00.A1j(r4) - r3.leftMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final int A9J() {
        return this.A00.A1e() - this.A00.A1c();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1983jH
    public final int A9K() {
        return this.A00.A1b();
    }
}
