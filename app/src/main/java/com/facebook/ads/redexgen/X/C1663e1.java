package com.facebook.ads.redexgen.X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1663e1 extends ViewOutlineProvider {
    public final /* synthetic */ float A00;
    public final /* synthetic */ C1661dz A01;

    public C1663e1(C1661dz r3, float r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View r7, Outline r8) {
        r8.setRoundRect(0, 0, r7.getWidth(), r7.getHeight(), this.A00);
    }
}
