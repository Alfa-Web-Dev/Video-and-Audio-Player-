package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C3M extends C3O {
    public C3M() {
    }

    @Override // com.facebook.ads.redexgen.X.C1881ha
    public final C1898hs A07(View r3, C1898hs r4) {
        WindowInsets result = (WindowInsets) C1898hs.A01(r4);
        WindowInsets unwrapped = r3.dispatchApplyWindowInsets(result);
        if (unwrapped == result) goto L6;
        result = new WindowInsets(unwrapped);
    L6:
        return C1898hs.A00(result);
    }

    @Override // com.facebook.ads.redexgen.X.C1881ha
    public final C1898hs A08(View r3, C1898hs r4) {
        WindowInsets result = (WindowInsets) C1898hs.A01(r4);
        WindowInsets unwrapped = r3.onApplyWindowInsets(result);
        if (unwrapped == result) goto L6;
        result = new WindowInsets(unwrapped);
    L6:
        return C1898hs.A00(result);
    }

    @Override // com.facebook.ads.redexgen.X.C1881ha
    public final void A0A(View r3) {
        r3.stopNestedScroll();
    }

    @Override // com.facebook.ads.redexgen.X.C1881ha
    public final void A0E(View r3, InterfaceC1866hL r4) {
        if (r4 != null) goto L5;
        r3.setOnApplyWindowInsetsListener(null);
        return;
    L5:
        r3.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC1880hZ(this, r4));
    }
}
