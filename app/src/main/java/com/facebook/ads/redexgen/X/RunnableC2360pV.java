package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2360pV implements Runnable {
    public final /* synthetic */ C0951Hb A00;
    public final /* synthetic */ InterfaceC2398q8 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ int[] A03;

    public RunnableC2360pV(int[] r3, String r4, C0951Hb r5, InterfaceC2398q8 r6) {
        this.A03 = r3;
        this.A02 = r4;
        this.A00 = r5;
        this.A01 = r6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L18;
        return;
    L18:
        int[] r3 = this.A03;     // Catch: Throwable -> L15
        r3[0] = r3[0] + 1000;     // Catch: Throwable -> L15
        if (this.A03[0] <= 600000) goto L11;
        AbstractC2361pW.A00().removeCallbacks(this);     // Catch: Throwable -> L15
        AbstractC2361pW.A02().remove(this.A02);     // Catch: Throwable -> L15
        return;
    L11:
        if (AbstractC2361pW.A09(this.A00.getPackageManager(), this.A02) == false) goto L13;
        AbstractC2361pW.A00().removeCallbacks(this);     // Catch: Throwable -> L15
        AbstractC2361pW.A02().remove(this.A02);     // Catch: Throwable -> L15
        this.A01.AGC(this.A02);     // Catch: Throwable -> L15
        return;
    L13:
        AbstractC2361pW.A00().postDelayed(this, 1000);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
