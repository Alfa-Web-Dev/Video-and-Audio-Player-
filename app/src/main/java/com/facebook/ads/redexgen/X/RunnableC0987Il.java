package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC0987Il implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ Bundle A05;
    public final /* synthetic */ BinderC0989In A06;

    public RunnableC0987Il(BinderC0989In r3, int r4, int r5, int r6, int r7, int r8, Bundle r9) {
        this.A06 = r3;
        this.A01 = r4;
        this.A04 = r5;
        this.A02 = r6;
        this.A00 = r7;
        this.A03 = r8;
        this.A05 = r9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A06.A01.A09(this.A01, this.A04, this.A02, this.A00, this.A03, this.A05);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
