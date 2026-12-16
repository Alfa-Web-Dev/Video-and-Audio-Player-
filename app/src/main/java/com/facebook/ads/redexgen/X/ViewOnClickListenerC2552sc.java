package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2552sc implements View.OnClickListener {
    public final /* synthetic */ C2553sd A00;

    public ViewOnClickListenerC2552sc(C2553sd r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r6) {
        if (AbstractC2313oi.A02(this) == false) goto L14;
        return;
    L14:
    L11:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (C2553sd.A02(this.A00).getVisibility() != 8) goto L9;
        this.A00.A07(0);     // Catch: Throwable -> L11
        C2553sd.A00(this.A00).postDelayed(C2553sd.A03(this.A00), 1500);     // Catch: Throwable -> L11
        return;
    L9:
        this.A00.A06();     // Catch: Throwable -> L11
        C2553sd.A00(this.A00).removeCallbacks(C2553sd.A03(this.A00));     // Catch: Throwable -> L11
        this.A00.A07(8);     // Catch: Throwable -> L11
    }
}
