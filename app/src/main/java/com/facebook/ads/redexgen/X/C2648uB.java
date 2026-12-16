package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2648uB implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C2649uC A00;

    public C2648uB(C2649uC r3) {
        this.A00 = r3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator r3) {
        C2649uC.A02(this.A00, ((Float) r3.getAnimatedValue()).floatValue());
        this.A00.invalidate();
    }
}
