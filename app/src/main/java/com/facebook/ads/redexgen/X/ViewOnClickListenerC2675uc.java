package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2675uc implements View.OnClickListener {
    public final /* synthetic */ ViewOnClickListenerC0878Ef A00;
    public final /* synthetic */ String A01;

    public ViewOnClickListenerC2675uc(ViewOnClickListenerC0878Ef r3, String r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.A0E(this.A01);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
