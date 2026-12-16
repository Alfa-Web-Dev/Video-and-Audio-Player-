package com.bytedance.sdk.component.adexpress.wc;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public class as extends FrameLayout {
    private static final int nih = 0;
    private static final int xi = 0;
    private Drawable jdl;
    private float lej;
    LinearLayout nf;
    private double no;
    LinearLayout qam;
    private float qgq;
    private float sh;
    private Drawable wc;

    static {
        xi = (com.bytedance.sdk.component.adexpress.dynamic.jdl.dvi.nf("", 0.0f, true)[1] / 2) + 1;
        nih = (com.bytedance.sdk.component.adexpress.dynamic.jdl.dvi.nf("", 0.0f, true)[1] / 2) + 3;
    }

    public as(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.qam = new LinearLayout(getContext());
        this.nf = new LinearLayout(getContext());
        this.qam.setOrientation(0);
        this.qam.setGravity(8388611);
        this.nf.setOrientation(0);
        this.nf.setGravity(8388611);
        this.jdl = com.bytedance.sdk.component.utils.ev.lej(r3, "tt_star_thick");
        this.wc = com.bytedance.sdk.component.utils.ev.lej(r3, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView r3 = new ImageView(getContext());
        r3.setLayoutParams(new ViewGroup.LayoutParams((int) this.lej, (int) this.sh));
        r3.setPadding(1, xi, 1, nih);
        return r3;
    }

    public Drawable getStarEmptyDrawable() {
        return this.jdl;
    }

    public Drawable getStarFillDrawable() {
        return this.wc;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r7, int r8) {
        super.onMeasure(r7, r8);
        this.qam.measure(r7, r8);
        double r9 = this.no;
        float r3 = this.lej;
        this.nf.measure(View.MeasureSpec.makeMeasureSpec((int) (((double) ((((int) r9) * r3) + 1.0f)) + (((double) (r3 - 2.0f)) * (r9 - ((double) ((int) r9))))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.qam.getMeasuredHeight(), 1073741824));
        if (this.qgq <= 0.0f) goto L6;
        LinearLayout r10 = this.qam;
        r10.setPadding(0, ((int) (r10.getMeasuredHeight() - this.qgq)) / 2, 0, 0);
        this.nf.setPadding(0, ((int) (this.qam.getMeasuredHeight() - this.qgq)) / 2, 0, 0);
        return;
    }

    public void qam(double r3, int r4, int r5, int r6) {
        float r7 = r5;
        this.lej = (int) com.bytedance.sdk.component.adexpress.sh.no.lej(getContext(), r7);
        this.sh = (int) com.bytedance.sdk.component.adexpress.sh.no.lej(getContext(), r7);
        this.no = r3;
        this.qgq = r6;
        removeAllViews();
        int r8 = 0;
        int r9 = 0;
    L4:
        if (r9 >= 5) goto L6;
        ImageView r10 = getStarImageView();
        r10.setScaleType(ImageView.ScaleType.FIT_XY);
        r10.setColorFilter(r4, PorterDuff.Mode.SRC_IN);
        r10.setImageDrawable(getStarFillDrawable());
        this.nf.addView(r10);
        r9 = r9 + 1;
    L6:
        if (r8 >= 5) goto L8;
        ImageView r11 = getStarImageView();
        r11.setScaleType(ImageView.ScaleType.FIT_XY);
        r11.setImageDrawable(getStarEmptyDrawable());
        this.qam.addView(r11);
        r8 = r8 + 1;
        goto L6
    L8:
        addView(this.qam);
        addView(this.nf);
        requestLayout();
    }
}
