package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1857hC extends View.AccessibilityDelegate {
    public static String[] A02;
    public final /* synthetic */ JH A00;
    public final /* synthetic */ AbstractC1860hF A01;

    static {
        A02 = new String[]{"5TXwkxGOky4JO26BdMoLZorZ75Qh7TJ1", "TGpCIVKfg9q9VkptB3w2PfFUtUXuMPxH", "XWnogg3sW", "LoblWG2nky8IldTW7marNA4rqywTihhk", "", "za5KD6H2U", "Ka0OyPk3mlOgfUpq6xId3QQILfS23GTN", "DN7QTk2L5QCC7wBdOwuQ1Nom6iZb"};
    }

    public C1857hC(JH r3, AbstractC1860hF r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean dispatchPopulateAccessibilityEvent(View r3, AccessibilityEvent r4) {
        return this.A01.A05(r3, r4);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View r5) {
        C1908i2 provider = this.A01.A01(r5);
        if (provider == null) goto L8;
        Object r3 = provider.A02();
        String[] r4 = A02;
        String r6 = r4[0];
        String r7 = r4[6];
        if (r6.charAt(14) == r7.charAt(14)) goto L10;
        A02[1] = "uCvPJ7NUfrK1Xmg35VTgFJzpSrozRbu2";
        return (AccessibilityNodeProvider) r3;
    L10:
        throw new RuntimeException();
    L8:
        return null;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(View r3, AccessibilityEvent r4) {
        this.A01.A07(r3, r4);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View r3, AccessibilityNodeInfo r4) {
        this.A01.A08(r3, C1906i0.A01(r4));
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View r3, AccessibilityEvent r4) {
        this.A01.A03(r3, r4);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean onRequestSendAccessibilityEvent(ViewGroup r3, View r4, AccessibilityEvent r5) {
        return this.A01.A06(r3, r4, r5);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View r3, int r4, Bundle r5) {
        return this.A01.A09(r3, r4, r5);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(View r3, int r4) {
        this.A01.A02(r3, r4);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEventUnchecked(View r3, AccessibilityEvent r4) {
        this.A01.A04(r3, r4);
    }
}
