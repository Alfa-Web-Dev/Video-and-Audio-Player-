package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.te, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2616te extends FrameLayout {
    public int A00;
    public int A01;
    public final ImageView A02;
    public final ImageView A03;

    public C2616te(C0952Hc r3) {
        super(r3);
        this.A03 = new ImageView(r3);
        this.A02 = new ImageView(r3);
        A00();
    }

    public C2616te(C0952Hc r3, AttributeSet r4) {
        super(r3, r4);
        this.A03 = new ImageView(r3, r4);
        this.A02 = new ImageView(r3, r4);
        A00();
    }

    public C2616te(C0952Hc r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.A03 = new ImageView(r3, r4, r5);
        this.A02 = new ImageView(r3, r4, r5);
        A00();
    }

    public C2616te(C0952Hc r3, AttributeSet r4, int r5, int r6) {
        super(r3, r4, r5, r6);
        this.A03 = new ImageView(r3, r4, r5, r6);
        this.A02 = new ImageView(r3, r4, r5, r6);
        A00();
    }

    private void A00() {
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
        addView(this.A03, new FrameLayout.LayoutParams(-2, -2));
        EnumC2394q3.A04(this.A03, EnumC2394q3.A0A);
        setId(AbstractC2428qc.A00());
    }

    public ImageView getBodyImageView() {
        return this.A03;
    }

    public int getImageHeight() {
        return this.A00;
    }

    public int getImageWidth() {
        return this.A01;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        if (this.A01 > 0) goto L5;
    L6:
        super.onLayout(r10, r11, r12, r13, r14);
        return;
    L5:
        if (this.A00 <= 0) goto L6;
        int r4 = r13 - r11;
        int r3 = r14 - r12;
        float r5 = Math.min(r4 / this.A01, r3 / this.A00);
        int r6 = (int) (this.A01 * r5);
        int r7 = (int) (this.A00 * r5);
        this.A02.layout(r11, r12, r13, r14);
        int blurBorderViewHeight = (r4 / 2) + r11;
        int blurBorderViewWidth = (r3 / 2) + r12;
        this.A03.layout(blurBorderViewHeight - (r6 / 2), blurBorderViewWidth - (r7 / 2), (r6 / 2) + blurBorderViewHeight, blurBorderViewWidth + (r7 / 2));
        this.A02.setVisibility(0);
    }

    public void setImage(Bitmap r4, Bitmap r5) {
        if (r5 == null) goto L8;
        AbstractC2428qc.A0W(this.A02, new BitmapDrawable(getContext().getResources(), r5));
    L4:
        if (r4 == null) goto L7;
        this.A01 = r4.getWidth();
        this.A00 = r4.getHeight();
        this.A03.setImageBitmap(Bitmap.createBitmap(r4));
        return;
    L7:
        this.A03.setImageDrawable(null);
        return;
    L8:
        AbstractC2428qc.A0O(this.A02, 0);
        goto L4
    }
}
