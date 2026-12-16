package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ii, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC0984Ii implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ Bundle A02;
    public final /* synthetic */ BinderC0989In A03;
    public final /* synthetic */ boolean A04;

    public RunnableC0984Ii(BinderC0989In r3, int r4, Uri r5, boolean r6, Bundle r7) {
        this.A03 = r3;
        this.A00 = r4;
        this.A01 = r5;
        this.A04 = r6;
        this.A02 = r7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A03.A01.A02(this.A00, this.A01, this.A04, this.A02);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
