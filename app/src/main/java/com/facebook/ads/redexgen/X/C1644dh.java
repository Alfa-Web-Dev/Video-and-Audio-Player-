package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1644dh extends AnimatorListenerAdapter {
    public final /* synthetic */ C0787As A00;

    public C1644dh(C0787As r3) {
        this.A00 = r3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        C0787As.A01(this.A00).setVisibility(8);
    }
}
