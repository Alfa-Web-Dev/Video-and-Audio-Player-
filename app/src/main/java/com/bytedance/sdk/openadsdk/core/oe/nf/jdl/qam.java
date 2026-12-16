package com.bytedance.sdk.openadsdk.core.oe.nf.jdl;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.jdl;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends View {
    private float cd;
    private jdl dvi;
    private int jdl;
    private RectF lej;
    private int mug;
    private Paint nf;
    private String nih;
    private float no;
    private ValueAnimator oe;
    private Paint qam;
    private int qgq;
    private String qi;
    private boolean rmk;
    private int sh;
    private float wc;
    private int xi;
    private long xp;

    public qam(Context r3) {
        super(r3);
        this.sh = com.bytedance.adsdk.ugeno.qgq.qam.qam("#FFD813");
        this.jdl = com.bytedance.adsdk.ugeno.qgq.qam.qam("rgba(0, 0, 0, 0.5)");
        this.wc = 3.0f;
        this.no = 0.0f;
        this.qgq = 0;
        this.xi = 100;
        this.nih = "line";
        this.mug = 1000;
        this.qi = "linear";
        setBackgroundColor(0);
        nf();
    }

    private TimeInterpolator lej() {
        if (TextUtils.equals("ease-out", this.qi) == false) goto L7;
        return new AnonymousClass2(this);
    L7:
        return new LinearInterpolator();
    }

    private void nf() {
        Paint r3 = new Paint(1);
        this.qam = r3;
        r3.setColor(this.jdl);
        Paint r4 = this.qam;
        Paint.Style r5 = Paint.Style.FILL;
        r4.setStyle(r5);
        Paint r6 = new Paint(1);
        this.nf = r6;
        r6.setColor(this.sh);
        this.nf.setStyle(r5);
        this.lej = new RectF();
        this.cd = this.qgq;
        ValueAnimator r7 = ValueAnimator.ofFloat(new float[0]);
        this.oe = r7;
        r7.setDuration(this.mug);
        this.oe.setInterpolator(lej());
        this.oe.addUpdateListener(new AnonymousClass1(this));
    }

    static /* synthetic */ float qam(qam r3, float r4) {
        r3.cd = r4;
        return r4;
    }

    public int getMaxProgress() {
        return this.xi;
    }

    public int getProgress() {
        return this.qgq;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator r3 = this.oe;
        if (r3 == null) goto L6;
        r3.cancel();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        if (TextUtils.equals(this.nih, "ring") == false) goto L5;
    L9:
        qam(r3);
        return;
    L5:
        if (TextUtils.equals(this.nih, "ring_reverse") == true) goto L9;
        nf(r3);
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        jdl r5 = this.dvi;
        if (r5 == null) goto L5;
        int[] r6 = r5.qam(r3, r4);
        super.onMeasure(r6[0], r6[1]);
    L7:
        if (TextUtils.equals(this.nih, "ring") == false) goto L9;
    L12:
        int r7 = Math.min(getMeasuredWidth(), getMeasuredHeight());
        setMeasuredDimension(r7, r7);
    L13:
        jdl r8 = this.dvi;
        if (r8 == null) goto L17;
        r8.jdl();
        return;
    L17:
        return;
    L9:
        if (TextUtils.equals(this.nih, "ring_reverse") == true) goto L12;
        setMeasuredDimension(getMeasuredWidth(), (int) this.wc);
        goto L13
    L5:
        super.onMeasure(r3, r4);
        goto L7
    }

    public void setAnimationDuration(int r4) {
        this.mug = r4;
        this.oe.setDuration(r4);
    }

    public void setMaxProgress(int r3) {
        this.xi = r3;
        invalidate();
    }

    public void setProgress(int r6) {
        int r3 = Math.min(r6, this.xi);
        this.qgq = r3;
        if (r3 >= 0) goto L5;
        this.qgq = 0;
    L5:
        this.rmk = false;
        this.xp = 0;
        ValueAnimator r4 = this.oe;
        if (r4 == null) goto L9;
        r4.cancel();
        this.oe.setDuration(this.mug);
        this.oe.setFloatValues(new float[]{this.cd, this.qgq});
        Log.d("UGenRender", "setProgress: animatedProgress=" + this.cd + " progress=" + r6);
        this.oe.start();
        return;
    }

    private void qam(Canvas r11) {
        float r3 = this.wc / 2.0f;
        this.lej.set(r3, r3, getWidth() - r3, getHeight() - r3);
        Paint r4 = this.qam;
        Paint.Style r5 = Paint.Style.STROKE;
        r4.setStyle(r5);
        this.qam.setStrokeWidth(this.wc);
        r11.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (getWidth() / 2.0f) - r3, this.qam);
        if (TextUtils.equals(this.nih, "ring_reverse") == false) goto L6;
        float r6 = this.cd * (-360.0f);
        int r7 = this.xi;
    L5:
        float r8 = r6 / r7;
        this.nf.setStyle(r5);
        this.nf.setStrokeWidth(this.wc);
        if (this.no > 0.0f) goto L10;
        this.nf.setStrokeCap(Paint.Cap.SQUARE);
    L11:
        r11.drawArc(this.lej, -90.0f, r8, false, this.nf);
        return;
    L10:
        this.nf.setStrokeCap(Paint.Cap.ROUND);
        goto L11
    L6:
        r6 = this.cd * 360.0f;
        r7 = this.xi;
        goto L5
    }

    private void nf(Canvas r20) {
        Paint r3 = this.qam;
        Paint.Style r4 = Paint.Style.FILL;
        r3.setStyle(r4);
        float r6 = getWidth();
        float r7 = this.wc;
        float r8 = this.no;
        r20.drawRoundRect(0.0f, 0.0f, r6, r7, r8, r8, this.qam);
        float r14 = (getWidth() * this.cd) / this.xi;
        this.nf.setStyle(r4);
        if (TextUtils.equals(this.nih, "line_reverse") == false) goto L6;
        float r12 = getWidth() - r14;
        float r15 = getWidth();
        float r16 = this.wc;
        float r5 = this.no;
        r20.drawRoundRect(r12, 0.0f, r15, r16, r5, r5, this.nf);
        return;
    L6:
        float r17 = this.wc;
        float r9 = this.no;
        r20.drawRoundRect(0.0f, 0.0f, r14, r17, r9, r9, this.nf);
    }

    public qam nf(int r3) {
        this.qam.setColor(r3);
        return this;
    }

    public qam nf(float r3) {
        this.no = r3;
        return this;
    }

    public qam qam(int r3) {
        this.nf.setColor(r3);
        return this;
    }

    public qam nf(String r3) {
        String r4 = "ease-out";
        if (TextUtils.equals("ease-out", r3) == true) goto L6;
        r4 = "linear";
    L6:
        this.qi = r4;
        this.oe.setInterpolator(lej());
        return this;
    }

    public qam qam(float r3) {
        this.wc = r3;
        invalidate();
        return this;
    }

    public qam qam(String r3) {
        this.nih = r3;
        return this;
    }

    public void qam(jdl r3) {
        this.dvi = r3;
    }

    public void qam() {
        ValueAnimator r3 = this.oe;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isStarted() == true) goto L7;
        return;
    L7:
        if (this.rmk == true) goto L13;
        this.xp = this.oe.getCurrentPlayTime();
        this.rmk = true;
        this.oe.pause();
        return;
    }
}
