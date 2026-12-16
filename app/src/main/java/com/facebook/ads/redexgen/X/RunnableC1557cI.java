package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC1557cI implements Runnable {
    public final /* synthetic */ C1553cE A00;

    public RunnableC1557cI(C1553cE r3) {
        this.A00 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        C1553cE.A0F(this.A00);     // Catch: Throwable -> L8
        C1553cE.A00(this.A00).removeCallbacks(this);     // Catch: Throwable -> L8
        C1553cE.A00(this.A00).postDelayed(this, 250);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
