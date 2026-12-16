package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class I3 extends C1895hp {
    public static String[] A01;
    public int A00;

    static {
        A01 = new String[]{"OZnJYNnF6iNpWafuL0M1gR4fftLtNKLH", "jp3I09eVvza8VUO8I2V9bgD0uqoo2eoT", "o0dN6TNbDPM1OFHwgByg4fes3ij5f0X", "koNydS70AznyGH22QswPXmmCOWqgW7Lp", "FfQJA5dgq067zFURnAgi95yx0TDwU15M", "ldbJEvhnHaVxGyPD7qN3mcBmJCgMtAqs", "ixVhzklDdFphFwHpdcaKVfByjOKIZSaQ", "Bo7wQ6HJBqNsqngGB"};
    }

    public I3(Context r3) {
        super(r3);
        this.A00 = 0;
    }

    private void A00(int r3) {
        this.A00 = r3;
    }

    public static /* synthetic */ void A01(I3 r3, int r4) {
        r3.A00(r4);
    }

    @Override // com.facebook.ads.redexgen.X.C1895hp, android.view.View
    public final void onMeasure(int r7, int r8) {
        int h3 = this.A00;
        int r4 = 0;
    L3:
        int r5 = getChildCount();
        String[] r3 = A01;
        String r6 = r3[4];
        String r9 = r3[0];
        int i3 = r6.charAt(3);
        int height = r9.charAt(3);
        if (i3 != height) goto L6;
        A01[2] = "oQM5as2Hx349sp";
        if (r4 >= r5) goto L18;
        View r10 = getChildAt(r4);
        int height2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        r10.measure(r7, height2);
        int i4 = A01[3].charAt(2);
        if (i4 == 78) goto L15;
        int height3 = r10.getMeasuredHeight();
        if (height3 <= h3) goto L14;
    L13:
        h3 = height3;
    L14:
        r4 = r4 + 1;
        goto L3
    L15:
        A01[7] = "8uJesuWryF1bocGxs";
        height3 = r10.getMeasuredHeight();
        if (height3 <= h3) goto L14;
    L18:
        int height4 = View.MeasureSpec.makeMeasureSpec(h3, 1073741824);
        super.onMeasure(r7, height4);
        return;
    L6:
        throw new RuntimeException();
    }
}
