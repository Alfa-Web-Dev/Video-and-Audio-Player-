package com.facebook.ads.redexgen.X;

import java.io.File;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class N9 implements InterfaceC1617dG<String> {
    public N9() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1617dG
    public final C1616dF<String> A4N(File r4, InterfaceC1635dY r5) {
        String r3 = AbstractC1636dZ.A05(r4);
        if (r3 == null) goto L7;
        boolean r6 = true;
    L6:
        return new C1616dF(r6, r3);
    L7:
        r6 = false;
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1617dG
    public final void A5m(File r3, InterfaceC1635dY r4) {
    }
}
