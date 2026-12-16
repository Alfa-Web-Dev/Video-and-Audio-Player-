package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JD extends AbstractC1860hF {
    public static String[] A01;
    public final /* synthetic */ C1895hp A00;

    static {
        A01 = new String[]{"qdMAGnvFuVn0ea0M3RnyzUUMgxm0S2Dt", "2PeyHnmE0bX58Ffgk0gx7OXrgxltyZLW", "2int", "nVrienaBQfkWnV6qIsNJmuY2fGTgVaBy", "EIAfoPo9YRxYx4hqHxVbjlkHHJjThpFm", "", "SPMlRY4DBSEQqdOiv1Q7wDslDeTbAa0F", "kfFOHzhabps7JVIWzUifit9US33gkwJk"};
    }

    public JD(C1895hp r3) {
        this.A00 = r3;
    }

    private boolean A00() {
        if (this.A00.A01 != null) goto L5;
    L7:
        return false;
    L5:
        if (this.A00.A01.A01() <= 1) goto L7;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1860hF
    public final void A07(View r3, AccessibilityEvent r4) {
        super.A07(r3, r4);
        r4.setClassName(C1895hp.class.getName());
        r4.setScrollable(A00());
        if (r4.getEventType() == 4096) goto L5;
        return;
    L5:
        if (this.A00.A01 == null) goto L9;
        r4.setItemCount(this.A00.A01.A01());
        r4.setFromIndex(this.A00.A00);
        r4.setToIndex(this.A00.A00);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1860hF
    public final void A08(View r3, C1906i0 r4) {
        super.A08(r3, r4);
        r4.A0O(C1895hp.class.getName());
        r4.A0R(A00());
        if (this.A00.canScrollHorizontally(1) == false) goto L6;
        r4.A0N(4096);
    L6:
        if (this.A00.canScrollHorizontally(-1) == false) goto L9;
        r4.A0N(8192);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1860hF
    public final boolean A09(View r7, int r8, Bundle r9) {
        if (super.A09(r7, r8, r9) == false) goto L6;
        return true;
    L6:
        switch(r8) {
            case 4096: goto L14;
            case 8192: goto L9;
            default: goto L7;
        };
    L7:
        return false;
    L9:
        if (this.A00.canScrollHorizontally(-1) == false) goto L12;
        this.A00.setCurrentItem(this.A00.A00 - 1);
        return true;
    L12:
        return false;
    L14:
        if (this.A00.canScrollHorizontally(1) == false) goto L21;
        C1895hp r5 = this.A00;
        C1895hp r3 = this.A00;
        String[] r4 = A01;
        String r6 = r4[3];
        String r10 = r4[7];
        if (r6.charAt(13) != r10.charAt(13)) goto L18;
        A01[4] = "Vr8sNFSEZwclN9wLDYuYxTMloU2ohTqa";
        r5.setCurrentItem(r3.A00 + 1);
        return true;
    L18:
        throw new RuntimeException();
    L21:
        return false;
    }
}
