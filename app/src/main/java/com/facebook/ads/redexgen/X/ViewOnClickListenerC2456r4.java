package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2456r4 implements View.OnClickListener {
    public final /* synthetic */ C0916Fs A00;

    public ViewOnClickListenerC2456r4(C0916Fs r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.A0G();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
