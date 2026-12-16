package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JE implements InterfaceC1866hL {
    public final Rect A00;
    public final /* synthetic */ C1895hp A01;

    public JE(C1895hp r3) {
        this.A01 = r3;
        this.A00 = new Rect();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1866hL
    public final C1898hs ADs(View r8, C1898hs r9) {
        C1898hs r4 = AbstractC1882hb.A06(r8, r9);
        if (r4.A07() == false) goto L5;
        return r4;
    L5:
        Rect r5 = this.A00;
        r5.left = r4.A03();
        r5.top = r4.A05();
        r5.right = r4.A04();
        r5.bottom = r4.A02();
        int count = 0;
        int i3 = this.A01.getChildCount();
    L6:
        if (count >= i3) goto L8;
        C1898hs r6 = AbstractC1882hb.A05(this.A01.getChildAt(count), r4);
        r5.left = Math.min(r6.A03(), r5.left);
        r5.top = Math.min(r6.A05(), r5.top);
        r5.right = Math.min(r6.A04(), r5.right);
        r5.bottom = Math.min(r6.A02(), r5.bottom);
        count = count + 1;
        goto L6
    L8:
        int count2 = r5.left;
        C1898hs applied = r4.A06(count2, r5.top, r5.right, r5.bottom);
        return applied;
    }
}
