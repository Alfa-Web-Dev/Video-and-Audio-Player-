package com.bytedance.adsdk.ugeno.qam;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class qgq implements no {
    private float jdl;
    private float lej;
    private float nf;
    private View qam;
    private float sh;
    private float wc;

    public qgq(View r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getRipple() {
        return this.lej;
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getRubIn() {
        return this.wc;
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getShine() {
        return this.sh;
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getStretch() {
        return this.jdl;
    }

    public void jdl(float r3) {
        this.wc = r3;
        this.qam.postInvalidate();
    }

    public void lej(float r3) {
        View r4 = this.qam;
        if (r4 != null) goto L5;
        return;
    L5:
        this.sh = r3;
        r4.postInvalidate();
    }

    public void nf(float r3) {
        View r4 = this.qam;
        if (r4 != null) goto L5;
        return;
    L5:
        this.lej = r3;
        r4.postInvalidate();
    }

    public void qam(float r3) {
        View r4 = this.qam;
        if (r4 == null) goto L10;
        this.nf = r3;
        Drawable r5 = r4.getBackground();
        if ((r5 instanceof GradientDrawable) == false) goto L9;
        ((GradientDrawable) r5).setCornerRadius(r3);
        return;
    L9:
        return;
    }

    public void sh(float r3) {
        this.jdl = r3;
        this.qam.postInvalidate();
    }

    public float qam() {
        return this.nf;
    }

    public void qam(int r3) {
        View r4 = this.qam;
        if (r4 == null) goto L14;
        Drawable r5 = r4.getBackground();
        if ((r5 instanceof GradientDrawable) == false) goto L10;
        ((GradientDrawable) r5).setColor(r3);
        return;
    L10:
        if ((r5 instanceof ColorDrawable) == false) goto L13;
        ((ColorDrawable) r5.mutate()).setColor(r3);
        return;
    L13:
        return;
    }
}
