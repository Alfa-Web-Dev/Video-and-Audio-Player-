package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.t9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2585t9 implements View.OnClickListener {
    public final /* synthetic */ F2 A00;

    public ViewOnClickListenerC2585t9(F2 r3) {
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
        if (F2.A01(this.A00).canGoForward() == false) goto L15;
        F2.A01(this.A00).goForward();     // Catch: Throwable -> L10
        return;
    }
}
