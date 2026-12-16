package com.facebook.ads.redexgen.X;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0837Cq extends AbstractRunnableC2321oq {
    public final /* synthetic */ InterfaceC2411qL A00;
    public final /* synthetic */ C2396q6 A01;

    public C0837Cq(C2396q6 r3, InterfaceC2411qL r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        AlphaAnimation r3 = new AlphaAnimation(1.0f, 0.0f);
        r3.setDuration(300);
        r3.setInterpolator(new AccelerateInterpolator());
        r3.setAnimationListener(new C0838Cr(this));
        this.A01.startAnimation(r3);
    }
}
