package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1650dn extends AnimatorListenerAdapter {
    public final /* synthetic */ C5H A00;

    public C1650dn(C5H r3) {
        this.A00 = r3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r5) {
        C0787As.A00(this.A00.A00).postDelayed(new C0788At(this), 2000);
    }
}
