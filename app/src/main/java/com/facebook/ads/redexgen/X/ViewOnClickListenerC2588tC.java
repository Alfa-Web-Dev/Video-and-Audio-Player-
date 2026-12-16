package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2588tC implements View.OnClickListener {
    public final /* synthetic */ F0 A00;

    public ViewOnClickListenerC2588tC(F0 r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (AbstractC2313oi.A02(this) == false) goto L13;
        return;
    L13:
        F0.A04(this.A00).A0F().AAa();     // Catch: Throwable -> L10
        if (F0.A05(this.A00) == null) goto L15;
        F0.A05(this.A00).AEP();     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L10:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
