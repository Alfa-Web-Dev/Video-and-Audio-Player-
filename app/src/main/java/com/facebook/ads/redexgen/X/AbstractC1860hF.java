package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1860hF {
    public static final View.AccessibilityDelegate A01 = null;
    public static final C1859hE A02 = null;
    public final View.AccessibilityDelegate A00;

    static {
        A02 = new JH();
        A01 = new View.AccessibilityDelegate();
    }

    public AbstractC1860hF() {
        this.A00 = A02.A00(this);
    }

    public final View.AccessibilityDelegate A00() {
        return this.A00;
    }

    public final C1908i2 A01(View r3) {
        return A02.A01(A01, r3);
    }

    public final void A02(View r3, int r4) {
        A01.sendAccessibilityEvent(r3, r4);
    }

    public final void A03(View r3, AccessibilityEvent r4) {
        A01.onPopulateAccessibilityEvent(r3, r4);
    }

    public final void A04(View r3, AccessibilityEvent r4) {
        A01.sendAccessibilityEventUnchecked(r3, r4);
    }

    public final boolean A05(View r3, AccessibilityEvent r4) {
        return A01.dispatchPopulateAccessibilityEvent(r3, r4);
    }

    public final boolean A06(ViewGroup r3, View r4, AccessibilityEvent r5) {
        return A01.onRequestSendAccessibilityEvent(r3, r4, r5);
    }

    public void A07(View r3, AccessibilityEvent r4) {
        A01.onInitializeAccessibilityEvent(r3, r4);
    }

    public void A08(View r3, C1906i0 r4) {
        A01.onInitializeAccessibilityNodeInfo(r3, r4.A0M());
    }

    public boolean A09(View r3, int r4, Bundle r5) {
        return A02.A02(A01, r3, r4, r5);
    }
}
