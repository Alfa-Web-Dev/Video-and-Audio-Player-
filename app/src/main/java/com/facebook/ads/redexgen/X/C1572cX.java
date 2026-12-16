package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1572cX implements Animator.AnimatorListener {
    public final /* synthetic */ C0773Ae A00;

    public C1572cX(C0773Ae r3) {
        this.A00 = r3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
        C0773Ae.A06(this.A00, false);
        C0773Ae.A05(this.A00);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        C0773Ae.A01(this.A00, null);
        C0773Ae.A03(this.A00, EnumC1602d1.A03);
        C0773Ae.A05(this.A00);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r3) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r3) {
    }
}
