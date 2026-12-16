package com.bytedance.sdk.component.adexpress.wc;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class rmk extends View {
    private ValueAnimator jdl;
    private RectF lej;
    private Paint nf;
    private boolean no;
    private Context qam;
    private float sh;
    private int wc;

    public rmk(Context r3) {
        super(r3);
        this.wc = 1500;
        this.qam = r3;
        Paint r4 = new Paint();
        this.nf = r4;
        r4.setAntiAlias(true);
        this.nf.setStyle(Paint.Style.STROKE);
        this.nf.setStrokeWidth(10.0f);
        this.nf.setColor(Color.parseColor("#80FFFFFF"));
        this.lej = new RectF();
    }

    static /* synthetic */ float qam(rmk r3, float r4) {
        r3.sh = r4;
        return r4;
    }

    public void lej() {
        this.no = true;
        invalidate();
    }

    public void nf() {
        ValueAnimator r3 = this.jdl;
        if (r3 == null) goto L6;
        r3.cancel();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r8) {
        super.onDraw(r8);
        if (this.no == false) goto L5;
        return;
    L5:
        r8.drawArc(this.lej, 270.0f, this.sh, false, this.nf);
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        int r5 = View.MeasureSpec.getSize(r3);
        int r6 = View.MeasureSpec.getSize(r4);
        setMeasuredDimension(Math.min(r5, r6), Math.min(r5, r6));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.lej.set(5.0f, 5.0f, r3 - 5, r4 - 5);
    }

    public void setDuration(int r3) {
        this.wc = r3;
    }

    public void qam() {
        ValueAnimator r3 = ValueAnimator.ofFloat(new float[]{0.0f, 360.0f});
        this.jdl = r3;
        r3.setDuration(this.wc);
        this.jdl.addUpdateListener(new AnonymousClass1(this));
        this.jdl.start();
    }
}
