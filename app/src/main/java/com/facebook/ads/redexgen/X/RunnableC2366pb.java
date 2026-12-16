package com.facebook.ads.redexgen.X;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class RunnableC2366pb implements Runnable {
    public final /* synthetic */ C2367pc A00;

    public RunnableC2366pb(C2367pc r3) {
        this.A00 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        C2367pc.A07(this.A00, true);     // Catch: Throwable -> L8
        C2367pc.A05(this.A00);     // Catch: Throwable -> L8
        C2367pc.A06(this.A00, C2367pc.A00(this.A00));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
