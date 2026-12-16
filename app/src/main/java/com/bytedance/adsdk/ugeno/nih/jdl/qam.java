package com.bytedance.adsdk.ugeno.nih.jdl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.jdl;
import com.bytedance.adsdk.ugeno.qgq.qgq;
import com.bytedance.adsdk.ugeno.qgq.sh;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends FrameLayout {
    private LinearLayout jdl;
    private double lej;
    private float nf;
    private Context no;
    private float qam;
    private jdl qgq;
    private float sh;
    private LinearLayout wc;

    public qam(Context r3) {
        super(r3);
        this.no = r3;
        this.jdl = new LinearLayout(r3);
        this.wc = new LinearLayout(r3);
        this.jdl.setOrientation(0);
        this.jdl.setGravity(8388611);
        this.wc.setOrientation(0);
        this.wc.setGravity(8388611);
    }

    private ImageView getStarImageView() {
        ImageView r3 = new ImageView(getContext());
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams((int) this.qam, (int) this.nf);
        float r5 = this.sh;
        r4.leftMargin = (int) r5;
        r4.topMargin = 0;
        r4.rightMargin = (int) r5;
        r4.bottomMargin = 1;
        r3.setLayoutParams(r4);
        return r3;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        jdl r3 = this.qgq;
        if (r3 == null) goto L6;
        r3.no();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jdl r3 = this.qgq;
        if (r3 == null) goto L6;
        r3.qgq();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        jdl r8 = this.qgq;
        if (r8 == null) goto L5;
        r8.qam(r4, r5, r6, r7);
    L5:
        super.onLayout(r3, r4, r5, r6, r7);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r6, int r7) {
        jdl r3 = this.qgq;
        if (r3 == null) goto L5;
        r3.qam(r6, r7);
    L5:
        super.onMeasure(r6, r7);
        this.jdl.measure(r6, r7);
        double r8 = Math.floor(this.lej);
        float r4 = this.sh;
        float r5 = this.qam;
        double r9 = ((((double) ((r4 + r4) + r5)) * r8) + ((double) r4)) + ((this.lej - r8) * ((double) r5));
        this.wc.measure(View.MeasureSpec.makeMeasureSpec((int) r9, 1073741824), View.MeasureSpec.makeMeasureSpec(this.jdl.getMeasuredHeight(), 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        jdl r7 = this.qgq;
        if (r7 == null) goto L6;
        r7.nf(r3, r4, r5, r6);
        return;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        jdl r4 = this.qgq;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    public void qam(double r3, int r4, int r5, float r6, int r7) {
        removeAllViews();
        this.jdl.removeAllViews();
        this.wc.removeAllViews();
        this.qam = (int) qgq.qam(this.no, r6);
        this.nf = (int) qgq.qam(this.no, r6);
        this.lej = r3;
        this.sh = r7;
        int r8 = 0;
        int r9 = 0;
    L4:
        if (r9 >= 5) goto L6;
        ImageView r10 = getStarImageView();
        r10.setScaleType(ImageView.ScaleType.FIT_XY);
        qam(r10, "tt_ugen_rating_star");
        r10.setColorFilter(r4, PorterDuff.Mode.SRC_IN);
        this.wc.addView(r10);
        r9 = r9 + 1;
    L6:
        if (r8 >= 5) goto L8;
        ImageView r11 = getStarImageView();
        r11.setScaleType(ImageView.ScaleType.FIT_XY);
        qam(r11, "tt_ugen_rating_star");
        r11.setColorFilter(r5);
        this.jdl.addView(r11);
        r8 = r8 + 1;
        goto L6
    L8:
        addView(this.jdl);
        addView(this.wc);
        requestLayout();
    }

    public void qam(ImageView r3, String r4) {
        r3.setImageResource(sh.nf(this.no, r4));
    }

    public void qam(jdl r3) {
        this.qgq = r3;
    }
}
