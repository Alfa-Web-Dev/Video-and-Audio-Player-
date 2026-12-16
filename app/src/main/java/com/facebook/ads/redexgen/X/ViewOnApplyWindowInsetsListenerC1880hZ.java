package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnApplyWindowInsetsListenerC1880hZ implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ InterfaceC1866hL A00;
    public final /* synthetic */ C3M A01;

    public ViewOnApplyWindowInsetsListenerC1880hZ(C3M r3, InterfaceC1866hL r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View r3, WindowInsets r4) {
        C1898hs r5 = C1898hs.A00(r4);
        C1898hs compatInsets = this.A00.ADs(r3, r5);
        return (WindowInsets) C1898hs.A01(compatInsets);
    }
}
