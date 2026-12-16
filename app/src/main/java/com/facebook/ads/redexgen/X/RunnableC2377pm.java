package com.facebook.ads.redexgen.X;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class RunnableC2377pm implements Runnable {
    public final /* synthetic */ C2379po A00;

    public RunnableC2377pm(C2379po r3) {
        this.A00 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L14;
        return;
    L14:
        C2379po.A03(this.A00).removeCallbacks(C2379po.A06(this.A00));     // Catch: Throwable -> L11
        C2379po.A0A(this.A00, false);     // Catch: Throwable -> L11
        C2379po.A09(this.A00, 0);     // Catch: Throwable -> L11
        InterfaceC2376pl r3 = C2379po.A05(this.A00);     // Catch: Throwable -> L11
        if (r3 == null) goto L9;
        r3.AGd(C2379po.A02(this.A00));     // Catch: Throwable -> L11
    L9:
        C2379po.A04(this.A00).AHK();     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
