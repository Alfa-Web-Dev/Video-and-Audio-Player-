package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC0982Ig implements Runnable {
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ BinderC0989In A01;

    public RunnableC0982Ig(BinderC0989In r3, Bundle r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A01.A01.A03(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
