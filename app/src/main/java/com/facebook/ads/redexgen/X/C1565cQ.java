package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1565cQ implements Animator.AnimatorListener {
    public final /* synthetic */ C0773Ae A00;

    public C1565cQ(C0773Ae r3) {
        this.A00 = r3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
        C0773Ae.A07(this.A00, false);
        C0773Ae.A05(this.A00);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        C0773Ae.A03(this.A00, EnumC1602d1.A05);
        AbstractC2428qc.A0I(C0773Ae.A02(this.A00));
        C0773Ae.A05(this.A00);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r3) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r3) {
    }
}
