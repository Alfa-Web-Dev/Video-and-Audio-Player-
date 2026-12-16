package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0921Fx extends AnimationAnimationListenerC2427qb {
    public final /* synthetic */ View A00;
    public final /* synthetic */ ScaleAnimation A01;

    public C0921Fx(View r3, ScaleAnimation r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.AnimationAnimationListenerC2427qb, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation r3) {
        this.A00.startAnimation(this.A01);
    }
}
