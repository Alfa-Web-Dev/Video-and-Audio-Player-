package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1584cj implements Animator.AnimatorListener {
    public final /* synthetic */ C0776Ah A00;

    public C1584cj(C0776Ah r3) {
        this.A00 = r3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
        C0776Ah.A05(this.A00, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        C0776Ah.A02(this.A00, null);
        C0776Ah.A04(this.A00, EnumC1602d1.A03);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r3) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r3) {
    }
}
