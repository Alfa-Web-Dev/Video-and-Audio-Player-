package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1577cc implements Animator.AnimatorListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C0774Af A02;

    public C1577cc(C0774Af r3, int r4, int r5) {
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = r5;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r5) {
        C0774Af.A08(this.A02, this.A00, this.A01, false);
        if (C0774Af.A01(this.A02) == null) goto L6;
        C0774Af.A01(this.A02).removeAllListeners();
        C0774Af.A02(this.A02, null);
        return;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r4) {
        C0774Af r3 = this.A02;
        if (this.A01 != C0774Af.A00(this.A02)) goto L9;
        EnumC1602d1 r5 = EnumC1602d1.A03;
    L5:
        C0774Af.A03(r3, r5);
        if (C0774Af.A01(this.A02) == null) goto L10;
        C0774Af.A01(this.A02).removeAllListeners();
        C0774Af.A02(this.A02, null);
        return;
    L10:
        return;
    L9:
        r5 = EnumC1602d1.A05;
        goto L5
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r3) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r3) {
    }
}
