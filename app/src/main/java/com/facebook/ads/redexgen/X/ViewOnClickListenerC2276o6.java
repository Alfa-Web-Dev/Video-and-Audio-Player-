package com.facebook.ads.redexgen.X;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.o6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class ViewOnClickListenerC2276o6 implements View.OnClickListener {
    public final /* synthetic */ InterfaceC05620n<AnonymousClass21> A00;

    public ViewOnClickListenerC2276o6(InterfaceC05620n<AnonymousClass21> r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.AB0();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
