package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1578cd extends AnimatorListenerAdapter {
    public final /* synthetic */ C0775Ag A00;

    public C1578cd(C0775Ag r3) {
        this.A00 = r3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
        if (C0775Ag.A06(this.A00) == false) goto L5;
        AbstractC2428qc.A0M(C0775Ag.A00(this.A00));
    L5:
        C0775Ag.A00(this.A00).setAlpha(1.0f);
        C0775Ag.A03(this.A00, EnumC1602d1.A03);
        if (C0775Ag.A01(this.A00) == null) goto L9;
        C0775Ag.A01(this.A00).setListener(null);
        C0775Ag.A02(this.A00, null);
        return;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        if (C0775Ag.A06(this.A00) == false) goto L5;
        AbstractC2428qc.A0I(C0775Ag.A00(this.A00));
    L5:
        C0775Ag.A03(this.A00, EnumC1602d1.A05);
        if (C0775Ag.A01(this.A00) == null) goto L9;
        C0775Ag.A01(this.A00).setListener(null);
        C0775Ag.A02(this.A00, null);
        return;
    }
}
