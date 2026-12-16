package com.facebook.ads.redexgen.X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1664e2 extends ViewOutlineProvider {
    public final /* synthetic */ C1661dz A00;

    public C1664e2(C1661dz r3) {
        this.A00 = r3;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View r7, Outline r8) {
        r8.setRoundRect(0, 0, r7.getWidth(), r7.getHeight(), 8.0f);
    }
}
