package com.bytedance.sdk.component.adexpress.wc;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class xp extends View {
    private Paint jdl;
    private ValueAnimator lej;
    private float nf;
    private int nih;
    private float no;
    private float qam;
    private float qgq;
    private ValueAnimator sh;
    private long wc;
    private Animator.AnimatorListener xi;

    public xp(Context r3, int r4) {
        super(r3);
        this.wc = 300;
        this.no = 0.0f;
        this.nih = r4;
        qam();
    }

    static /* synthetic */ float qam(xp r3, float r4) {
        r3.no = r4;
        return r4;
    }

    public void lej() {
        ValueAnimator r3 = ValueAnimator.ofFloat(new float[]{this.qgq, 0.0f});
        this.sh = r3;
        r3.setDuration(this.wc);
        this.sh.setInterpolator(new LinearInterpolator());
        this.sh.addUpdateListener(new AnonymousClass2(this));
        Animator.AnimatorListener r4 = this.xi;
        if (r4 == null) goto L5;
        this.sh.addListener(r4);
    L5:
        this.sh.start();
    }

    public void nf() {
        ValueAnimator r3 = ValueAnimator.ofFloat(new float[]{0.0f, this.qgq});
        this.lej = r3;
        r3.setDuration(this.wc);
        this.lej.setInterpolator(new LinearInterpolator());
        this.lej.addUpdateListener(new AnonymousClass1(this));
        this.lej.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r5) {
        super.onDraw(r5);
        r5.drawCircle(this.qam, this.nf, this.no, this.jdl);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.qam = r3 / 2.0f;
        this.nf = r4 / 2.0f;
        this.qgq = (float) (Math.hypot(r3, r4) / 2.0d);
    }

    public void setAnimationListener(Animator.AnimatorListener r3) {
        this.xi = r3;
    }

    public void qam() {
        Paint r3 = new Paint(1);
        this.jdl = r3;
        r3.setStyle(Paint.Style.FILL);
        this.jdl.setColor(this.nih);
    }
}
