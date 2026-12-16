package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.s7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2521s7 implements View.OnClickListener {
    public final /* synthetic */ C2524sA A00;

    public ViewOnClickListenerC2521s7(C2524sA r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (AbstractC2313oi.A02(this) == false) goto L14;
        return;
    L14:
    L11:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (C2524sA.A03(this.A00) == false) goto L9;
        C2524sA.A02(this.A00).A5c();     // Catch: Throwable -> L11
        return;
    L9:
        C2524sA.A02(this.A00).A5d();     // Catch: Throwable -> L11
    }
}
