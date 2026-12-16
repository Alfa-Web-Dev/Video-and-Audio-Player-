package com.facebook.ads.redexgen.X;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ty, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class RunnableC2636ty implements Runnable {
    public final /* synthetic */ C2637tz A00;

    public RunnableC2636ty(C2637tz r3) {
        this.A00 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (C2637tz.A01(this.A00).getVisibility() != 0) goto L15;
        C2637tz.A09(this.A00, 8);     // Catch: Throwable -> L10
        return;
    }
}
