package com.facebook.ads.redexgen.X;

import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2664uR extends LinearLayout {
    public static final int A06 = 0;
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final C0952Hc A04;
    public final C2665uS[] A05;

    static {
        A06 = (int) (AbstractC2388px.A02 * 4.0f);
    }

    public C2664uR(C0952Hc r4, int r5, int r6, int r7, int r8) {
        super(r4);
        this.A00 = A06;
        this.A04 = r4;
        setOrientation(0);
        this.A03 = r5;
        this.A01 = r7;
        this.A02 = r8;
        this.A05 = new C2665uS[r6];
        int r3 = 0;
    L3:
        if (r3 >= r6) goto L5;
        this.A05[r3] = A00();
        addView(this.A05[r3]);
        r3 = r3 + 1;
        goto L3
    L5:
        A01();
    }

    private C2665uS A00() {
        C2665uS r3 = new C2665uS(this.A04, this.A01, this.A02);
        LinearLayout.LayoutParams starRatingViewParams = new LinearLayout.LayoutParams(this.A03, this.A03);
        starRatingViewParams.gravity = 16;
        r3.setLayoutParams(starRatingViewParams);
        return r3;
    }

    private void A01() {
        int r3 = 0;
    L3:
        int i3 = this.A05.length;
        if (r3 >= i3) goto L10;
        LinearLayout.LayoutParams r4 = (LinearLayout.LayoutParams) this.A05[r3].getLayoutParams();
        if (r3 != 0) goto L9;
        int i4 = 0;
    L8:
        r4.leftMargin = i4;
        r3 = r3 + 1;
        goto L3
    L9:
        i4 = this.A00;
        goto L8
    L10:
        requestLayout();
    }

    private void A02(float r4) {
        int r3 = 0;
    L3:
        int i3 = this.A05.length;
        if (r3 >= i3) goto L9;
        float fillRatio = Math.min(1.0f, r4 - r3);
        if (fillRatio >= 0.0f) goto L8;
        fillRatio = 0.0f;
    L8:
        this.A05[r3].setFillRatio(fillRatio);
        r3 = r3 + 1;
        goto L3
    }

    public void setItemSpacing(int r3) {
        this.A00 = r3;
        A01();
    }

    public void setRating(float r3) {
        A02(r3);
    }
}
