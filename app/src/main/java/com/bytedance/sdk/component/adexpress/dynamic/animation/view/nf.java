package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.sh.no;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends ImageView implements IAnimation {
    private float jdl;
    private float lej;
    private float nf;
    lej qam;
    private float sh;
    private no wc;

    public nf(Context r3) {
        super(r3);
        this.qam = new lej();
    }

    public no getBrickNativeValue() {
        return this.wc;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.sh;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.lej;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.jdl;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        this.qam.qam(r3, this, this);
        if (getRippleValue() == 0.0f) goto L10;
        no r4 = this.wc;
        if (r4 != null) goto L7;
        return;
    L7:
        if (r4.nf() <= 0) goto L12;
        ((ViewGroup) getParent()).setClipChildren(false);
        ((ViewGroup) getParent().getParent()).setClipChildren(false);
        return;
    L12:
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.qam.qam(this, r3, r4);
    }

    public void setBrickNativeValue(no r3) {
        this.wc = r3;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float r3) {
        this.sh = r3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float r3) {
        this.nf = r3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float r3) {
        this.lej = r3;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float r3) {
        this.jdl = r3;
        this.qam.qam(this, r3);
    }
}
