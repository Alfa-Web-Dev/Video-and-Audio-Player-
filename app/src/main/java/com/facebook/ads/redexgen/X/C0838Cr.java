package com.facebook.ads.redexgen.X;

import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0838Cr extends AnimationAnimationListenerC2427qb {
    public final /* synthetic */ C0837Cq A00;

    public C0838Cr(C0837Cq r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AnimationAnimationListenerC2427qb, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation r3) {
        AbstractC2428qc.A0I(this.A00.A01);
        this.A00.A00.AFO();
    }
}
