package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2610tY implements Runnable {
    public final /* synthetic */ C2611tZ A00;
    public final /* synthetic */ InterfaceC2612ta A01;

    public RunnableC2610tY(C2611tZ r3, InterfaceC2612ta r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A01.ADv();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
