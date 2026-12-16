package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2543sT implements View.OnClickListener {
    public final /* synthetic */ C1824ge A00;
    public final /* synthetic */ C2530sG A01;
    public final /* synthetic */ C2544sU A02;

    public ViewOnClickListenerC2543sT(C2544sU r3, C2530sG r4, C1824ge r5) {
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = r5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A01.A01();     // Catch: Throwable -> L8
        C2544sU.A02(this.A02).AGA(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
