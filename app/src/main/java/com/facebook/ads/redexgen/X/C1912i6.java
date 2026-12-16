package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.i6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1912i6 extends AccessibilityNodeProvider {
    public final /* synthetic */ InterfaceC1913i7 A00;

    public C1912i6(InterfaceC1913i7 r3) {
        this.A00 = r3;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int r3) {
        return (AccessibilityNodeInfo) this.A00.A5p(r3);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String r3, int r4) {
        return this.A00.A77(r3, r4);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int r3) {
        return (AccessibilityNodeInfo) this.A00.A78(r3);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int r3, int r4, Bundle r5) {
        return this.A00.AI9(r3, r4, r5);
    }
}
