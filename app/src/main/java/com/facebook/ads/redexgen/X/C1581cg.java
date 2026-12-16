package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1581cg implements Animator.AnimatorListener {
    public final /* synthetic */ C0776Ah A00;

    public C1581cg(C0776Ah r3) {
        this.A00 = r3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
        C0776Ah.A06(this.A00, false);
        if (C0776Ah.A01(this.A00) == null) goto L6;
        C0776Ah.A01(this.A00).removeAllListeners();
        C0776Ah.A02(this.A00, null);
        return;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        C0776Ah.A04(this.A00, EnumC1602d1.A05);
        AbstractC2428qc.A0I(C0776Ah.A03(this.A00));
        if (C0776Ah.A01(this.A00) == null) goto L6;
        C0776Ah.A01(this.A00).removeAllListeners();
        C0776Ah.A02(this.A00, null);
        return;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r3) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r3) {
    }
}
