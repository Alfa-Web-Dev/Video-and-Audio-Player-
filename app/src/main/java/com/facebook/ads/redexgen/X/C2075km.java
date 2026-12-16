package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.km, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2075km extends Thread {
    public final long A00;

    public C2075km(long r3) {
        this.A00 = r3;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L12;
        return;
    L12:
        Thread.sleep(this.A00);     // Catch: InterruptedException -> L11 Throwable -> L8
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        C2073kk.A01();     // Catch: Throwable -> L8
        goto L12
    }
}
