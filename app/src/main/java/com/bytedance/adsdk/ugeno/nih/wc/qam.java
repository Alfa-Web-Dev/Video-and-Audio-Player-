package com.bytedance.adsdk.ugeno.nih.wc;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Log;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.jdl;
import com.bytedance.adsdk.ugeno.qam.no;
import com.bytedance.adsdk.ugeno.qam.qgq;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends TextView implements IAnimation, no {
    private float jdl;
    private qgq lej;
    private float nf;
    private float no;
    private jdl qam;
    private float sh;
    private float wc;

    public qam(Context r3) {
        super(r3);
        this.sh = -1.0f;
        this.wc = 1.0f;
        this.no = 0.0f;
        this.lej = new qgq(this);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas r3) {
        super.dispatchDraw(r3);
        jdl r4 = this.qam;
        if (r4 == null) goto L6;
        r4.nf(r3);
        return;
    }

    public float getBorderRadius() {
        return this.lej.qam();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation, com.bytedance.adsdk.ugeno.qam.no
    public float getRipple() {
        return this.nf;
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getRubIn() {
        return this.lej.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getShine() {
        return this.lej.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.qam.no
    public float getStretch() {
        return this.lej.getStretch();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        jdl r3 = this.qam;
        if (r3 == null) goto L6;
        r3.no();
        return;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jdl r3 = this.qam;
        if (r3 == null) goto L6;
        r3.qgq();
        return;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        jdl r4 = this.qam;
        if (r4 == null) goto L6;
        r4.qam(r3, this);
        this.qam.qam(r3);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
        jdl r3 = this.qam;
        if (r3 == null) goto L5;
        r3.qam(r5, r6, r7, r8);
    L5:
        if (r4 == true) goto L7;
    L9:
        super.onLayout(r4, r5, r6, r7, r8);
        return;
    L7:
        if (this.sh <= 0.0f) goto L9;
        qam(((r7 - r5) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), ((r8 - r6) - getCompoundPaddingBottom()) - getCompoundPaddingTop());
        goto L9
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int r3, int r4) {
        jdl r5 = this.qam;
        if (r5 == null) goto L6;
        int[] r6 = r5.qam(r3, r4);
        super.onMeasure(r6[0], r6[1]);
        return;
    L6:
        super.onMeasure(r3, r4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        jdl r7 = this.qam;
        if (r7 == null) goto L6;
        r7.nf(r3, r4, r5, r5);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        jdl r4 = this.qam;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    public void qam(jdl r3) {
        this.qam = r3;
    }

    @Override // android.view.View
    public void setBackgroundColor(int r3) {
        this.lej.qam(r3);
    }

    public void setBorderRadius(float r3) {
        qgq r4 = this.lej;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float r3, float r4) {
        super.setLineSpacing(r3, r4);
        this.wc = r4;
        this.no = r3;
    }

    public void setMinTextSize(float r3) {
        this.sh = r3;
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float r3) {
        this.nf = r3;
        qgq r4 = this.lej;
        if (r4 == null) goto L5;
        r4.nf(r3);
    L5:
        postInvalidate();
    }

    public void setRubIn(float r3) {
        qgq r4 = this.lej;
        if (r4 == null) goto L6;
        r4.jdl(r3);
        return;
    }

    public void setShine(float r3) {
        qgq r4 = this.lej;
        if (r4 == null) goto L6;
        r4.lej(r3);
        return;
    }

    public void setStretch(float r3) {
        qgq r4 = this.lej;
        if (r4 == null) goto L6;
        r4.sh(r3);
        return;
    }

    @Override // android.widget.TextView
    public void setTextSize(float r3) {
        super.setTextSize(r3);
        this.jdl = getTextSize();
    }

    private void qam(int r7, int r8) {
        CharSequence r3 = getText();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.length() == 0) goto L22;
        if (r8 <= 0) goto L23;
        if (r7 > 0) goto L9;
        return;
    L9:
        if (this.jdl == 0.0f) goto L25;
        TextPaint r4 = getPaint();
        float r5 = this.jdl;
        int r6 = qam(r3, r4, r7, r5);
    L13:
        if (r6 <= r8) goto L17;
        if (r5 <= this.sh) goto L17;
        Log.d("UGTextView", "resizeText: targetSize=" + r5 + "; mMinTextSize=" + this.sh);
        r5 = Math.max(r5 - 1.0f, this.sh);
        r6 = qam(r3, r4, r7, r5);
    L17:
        Log.d("UGTextView", "resizeText: targetSize: ".concat(String.valueOf(r5)));
        setTextSize(0, r5);
        setLineSpacing(this.no, this.wc);
        return;
    L25:
        return;
    L23:
        return;
    }

    @Override // android.widget.TextView
    public void setTextSize(int r3, float r4) {
        super.setTextSize(r3, r4);
        this.jdl = getTextSize();
    }

    private int qam(CharSequence r9, TextPaint r10, int r11, float r12) {
        TextPaint r3 = new TextPaint(r10);
        r3.setTextSize(r12);
        return new StaticLayout(r9, r3, r11, Layout.Alignment.ALIGN_NORMAL, this.wc, this.no, true).getHeight();
    }
}
