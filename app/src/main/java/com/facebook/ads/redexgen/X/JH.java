package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JH extends C1859hE {
    public JH() {
    }

    @Override // com.facebook.ads.redexgen.X.C1859hE
    public final View.AccessibilityDelegate A00(AbstractC1860hF r3) {
        return new C1857hC(this, r3);
    }

    @Override // com.facebook.ads.redexgen.X.C1859hE
    public final C1908i2 A01(View.AccessibilityDelegate r3, View r4) {
        AccessibilityNodeProvider r5 = r3.getAccessibilityNodeProvider(r4);
        if (r5 != null) goto L5;
        return null;
    L5:
        return new C1908i2(r5);
    }

    @Override // com.facebook.ads.redexgen.X.C1859hE
    public final boolean A02(View.AccessibilityDelegate r3, View r4, int r5, Bundle r6) {
        return r3.performAccessibilityAction(r4, r5, r6);
    }
}
