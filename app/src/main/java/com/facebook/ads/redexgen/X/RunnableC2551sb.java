package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2551sb implements Runnable {
    public final /* synthetic */ C2553sd A00;

    public RunnableC2551sb(C2553sd r3) {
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
        if (C2553sd.A02(this.A00).getVisibility() != 0) goto L15;
        this.A00.A07(8);     // Catch: Throwable -> L10
        return;
    }
}
