package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1120Nu extends Thread {
    public final /* synthetic */ AbstractC1228Sk A00;

    public C1120Nu(AbstractC1228Sk r3, String r4) {
        this.A00 = r3;
        super(r4);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        AbstractC1228Sk.A0V(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
