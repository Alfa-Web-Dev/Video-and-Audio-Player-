package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C4 implements InterfaceC1911i5 {
    public final int A00;
    public final List<C1915i9> A01;

    public C4(List<C1915i9> r3, int r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1911i5
    public final List<C1915i9> A7q() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1911i5
    public final int A8p() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1911i5
    public final int A97() {
        return 1;
    }
}
