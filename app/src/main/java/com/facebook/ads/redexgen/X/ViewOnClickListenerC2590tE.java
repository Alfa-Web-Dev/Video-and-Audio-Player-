package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2590tE implements View.OnClickListener {
    public final /* synthetic */ F0 A00;

    public ViewOnClickListenerC2590tE(F0 r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (AbstractC2313oi.A02(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (F0.A01(this.A00).canGoForward() == false) goto L15;
        F0.A01(this.A00).goForward();     // Catch: Throwable -> L10
        return;
    }
}
