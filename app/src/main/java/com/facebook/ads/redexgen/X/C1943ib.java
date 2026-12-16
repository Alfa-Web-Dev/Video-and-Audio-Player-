package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1943ib {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public List<AbstractC1980jE> A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public C1943ib() {
        this.A0B = true;
        this.A02 = 0;
        this.A0A = false;
        this.A08 = null;
    }

    private View A00() {
        int r5 = this.A08.size();
        int r4 = 0;
    L3:
        if (r4 >= r5) goto L11;
        View r3 = this.A08.get(r4).A0H;
        C1963ix r6 = (C1963ix) r3.getLayoutParams();
        if (r6.A02() == true) goto L6;
        int i3 = this.A01;
        int size = r6.A00();
        if (i3 != size) goto L6;
        A02(r3);
        return r3;
    L6:
        r4 = r4 + 1;
        goto L3
    L11:
        return null;
    }

    private final View A01(View r8) {
        int r6 = this.A08.size();
        View r5 = null;
        int r4 = Integer.MAX_VALUE;
        int i3 = 0;
    L3:
        if (i3 >= r6) goto L15;
        View r3 = this.A08.get(i3).A0H;
        C1963ix r7 = (C1963ix) r3.getLayoutParams();
        if (r3 == r8) goto L8;
        if (r7.A02() == true) goto L8;
        int r9 = r7.A00();
        int size = this.A01;
        int r10 = r9 - size;
        int size2 = this.A03;
        int r11 = r10 * size2;
        if (r11 < 0) goto L8;
        if (r11 >= r4) goto L8;
        r5 = r3;
        r4 = r11;
        if (r11 == 0) goto L15;
    L8:
        i3 = i3 + 1;
    L15:
        return r5;
    }

    private final void A02(View r3) {
        View closest = A01(r3);
        if (closest != null) goto L6;
        this.A01 = -1;
        return;
    L6:
        this.A01 = ((C1963ix) closest.getLayoutParams()).A00();
    }

    public final View A03(C1970j4 r4) {
        if (this.A08 != null) goto L5;
        View r3 = r4.A0H(this.A01);
        this.A01 += this.A03;
        return r3;
    L5:
        return A00();
    }

    public final void A04() {
        A02(null);
    }

    public final boolean A05(C1977jB r3) {
        if (this.A01 >= 0) goto L5;
    L8:
        return false;
    L5:
        if (this.A01 >= r3.A03()) goto L8;
        return true;
    }
}
