package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ij, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC0985Ij implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Bundle A02;
    public final /* synthetic */ BinderC0989In A03;

    public RunnableC0985Ij(BinderC0989In r3, int r4, int r5, Bundle r6) {
        this.A03 = r3;
        this.A00 = r4;
        this.A01 = r5;
        this.A02 = r6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A03.A01.A01(this.A00, this.A01, this.A02);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
