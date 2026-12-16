package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.t4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnAttachStateChangeListenerC2580t4 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ C2581t5 A00;

    public ViewOnAttachStateChangeListenerC2580t4(C2581t5 r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r3) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r3) {
        this.A00.A09();
        C2581t5.A01(this.A00).setOnClickListener(null);
    }
}
