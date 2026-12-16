package com.facebook.ads.redexgen.X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2426qa extends ViewOutlineProvider {
    public final /* synthetic */ float A00;

    public C2426qa(float r3) {
        this.A00 = r3;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View r7, Outline r8) {
        r8.setRoundRect(AbstractC2386pv.A00, AbstractC2386pv.A00, r7.getWidth(), r7.getHeight(), this.A00);
    }
}
