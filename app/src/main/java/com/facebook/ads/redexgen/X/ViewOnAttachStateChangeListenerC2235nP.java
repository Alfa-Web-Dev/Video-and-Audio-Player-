package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnAttachStateChangeListenerC2235nP implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC2233nN A00;
    public final /* synthetic */ C2234nO A01;

    public ViewOnAttachStateChangeListenerC2235nP(C2234nO r3, EnumC2233nN r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r4) {
        this.A01.A04(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r3) {
    }
}
