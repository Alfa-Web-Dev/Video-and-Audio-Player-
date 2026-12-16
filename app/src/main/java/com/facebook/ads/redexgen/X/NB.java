package com.facebook.ads.redexgen.X;

import java.io.File;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class NB implements InterfaceC1617dG<File> {
    public NB() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1617dG
    public final C1616dF<File> A4N(File r4, InterfaceC1635dY r5) {
        if (r4.exists() == false) goto L7;
        return new C1616dF(true, r4);
    L7:
        return new C1616dF(false, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1617dG
    public final void A5m(File r3, InterfaceC1635dY r4) {
    }
}
