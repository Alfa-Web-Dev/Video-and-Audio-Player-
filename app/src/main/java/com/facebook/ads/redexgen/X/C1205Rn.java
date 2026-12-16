package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1205Rn extends AbstractRunnableFutureC1087Mn<Void, IOException> {
    public final /* synthetic */ C1204Rm A00;

    public C1205Rn(C1204Rm r3) {
        this.A00 = r3;
    }

    private final Void A00() throws IOException {
        C1204Rm.A00(this.A00).A05();
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableFutureC1087Mn
    public final /* bridge */ /* synthetic */ Void A01() throws Exception {
        return A00();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableFutureC1087Mn
    public final void A03() {
        C1204Rm.A00(this.A00).A06();
    }
}
