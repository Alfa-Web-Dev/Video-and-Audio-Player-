package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C06986q extends C0822Cb {
    public static String[] A00;

    static {
        A00 = new String[]{"4DJOkXe9rib7uWc4nLa4kcuSPdxs7gf4", "Dyxr4XzeXsq4jjw5BU630cyoQdL32ISv", "MScpZjpz", "3XC0FNsyX3k6WX9dbHhU9IwCEOagJZ1X", "JEKgPGdFYfe9RoD8dW0t8x0Mvi1GtEmi", "N5tdloXdcly7PUtxD1ZshZXdUDk2Lr2A", "5elKCHWntj6O1Wqi1faAvLWvEV4yzp2T", "JBMx9492vmjOwkRP6"};
    }

    public C06986q(C06233t r8, int r9, List<C2282oC> r10, C1518bf r11, Bundle r12) {
        if (r10 == null) goto L6;
        int r3 = r10.size();
    L4:
        super(r8, r9, r3, r11, r12, false);
        A0k(r10);
        r8.A1o(this);
        this.A0A = new C0896Ex(this);
        return;
    L6:
        r3 = 0;
        goto L4
    }

    private void A00() {
        int r3 = this.A0M.A38();
        if (this.A0C != null) goto L5;
        return;
    L5:
        if (r3 == (-1)) goto L11;
        int curPos = this.A0C.size();
        if (r3 >= (curPos - 1)) goto L12;
        int curPos2 = r3 + 1;
        A0c(curPos2);
        return;
    L12:
        return;
    }

    private void A01(int r4) {
        int visibleItem = this.A0M.A39();
        int lastVisibleItem = this.A0M.A3A();
        int firstVisibleItem = this.A0M.A38();
        if (firstVisibleItem == visibleItem) goto L5;
        A0a(visibleItem);
    L5:
        if (firstVisibleItem == lastVisibleItem) goto L7;
        A0a(lastVisibleItem);
    L7:
        A0b(firstVisibleItem);
        A0d(visibleItem, lastVisibleItem, r4);
    }

    public static /* synthetic */ void A02(C06986q r3) {
        r3.A00();
    }

    @Override // com.facebook.ads.redexgen.X.C0822Cb, com.facebook.ads.redexgen.X.AbstractC1967j1
    public final void A0P(C7N r3, int r4) {
    }

    @Override // com.facebook.ads.redexgen.X.C0822Cb, com.facebook.ads.redexgen.X.AbstractC1967j1
    public final void A0Q(C7N r5, int r6, int r7) {
        if (this.A0M.A38() == (-1)) goto L17;
        int r3 = this.A0M.A38();
        E7 r4 = (E7) this.A0M.A1z(r3);
        if (A00[2].length() == 4) goto L16;
        String[] r8 = A00;
        r8[3] = "IxYVUA16uQkbjXwNztolao4gyOA0tKzF";
        r8[6] = "jcO9EzcXxFOxyF2BSjZiD0vteRj0mA5y";
        if (r4 != null) goto L9;
    L13:
        A01(r6);
        return;
    L9:
        if (r4.A1t() == false) goto L13;
        if (r4.A1s() == true) goto L13;
        r4.A1q();
        goto L13
    L16:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C0822Cb
    public final void A0g(View r3, boolean r4) {
        if (r4 == false) goto L6;
        float r5 = 1.0f;
    L4:
        r3.setAlpha(r5);
        return;
    L6:
        r5 = 0.8f;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.C0822Cb
    public final void A0j(E7 r3, boolean r4) {
        A0g(r3, r4);
        if (r4 == false) goto L5;
        return;
    L5:
        if (r3.A1s() == false) goto L9;
        r3.A1p();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C0822Cb
    public final void A0k(List<C2282oC> r3) {
        this.A0C = r3;
    }

    @Override // com.facebook.ads.redexgen.X.C0822Cb
    public final boolean A0m(View r3) {
        Rect rect = new Rect();
        r3.getGlobalVisibleRect(rect);
        if ((rect.width() / r3.getWidth()) < 0.75f) goto L6;
        return true;
    L6:
        return false;
    }

    public final C1518bf A0n() {
        return this.A0B;
    }

    public final void A0o(C1518bf r3) {
        this.A0B = r3;
    }
}
