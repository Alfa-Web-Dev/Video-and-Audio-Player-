package com.bytedance.sdk.openadsdk.core.jdl;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class wc extends FrameLayout {
    private Drawable jdl;
    private Drawable lej;
    private int nf;
    private boolean no;
    private int qam;
    private ValueAnimator qgq;
    private Drawable sh;
    private boolean wc;
    private long xi;

    public wc(Context r3) {
        super(r3);
        this.qam = 100;
    }

    private boolean lej() {
        return com.bytedance.sdk.openadsdk.utils.nf.no();
    }

    private void nf() {
        ValueAnimator r3 = this.qgq;
        if (r3 == null) goto L5;
        r3.cancel();
        this.qgq.removeAllUpdateListeners();
        this.qgq = null;
    L5:
        this.xi = 0;
    }

    private void qam() {
        if (this.qgq == null) goto L5;
        return;
    L5:
        ValueAnimator r3 = ValueAnimator.ofInt(new int[]{0, 10000});
        this.qgq = r3;
        r3.setDuration(2000);
        this.qgq.setRepeatCount(-1);
        this.qgq.setInterpolator(new LinearInterpolator());
        this.qgq.setRepeatMode(1);
        this.qgq.addUpdateListener(new AnonymousClass1(this));
        this.qgq.start();
        setMax(10000);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.wc = true;
        if (this.jdl == null) goto L6;
        qam();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.wc = false;
        this.no = false;
        nf();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r3, int r4) {
        super.onVisibilityChanged(r3, r4);
        if (r4 == 0) goto L5;
        ValueAnimator r5 = this.qgq;
        if (r5 != null) goto L15;
        return;
    L15:
        if (this.no == true) goto L20;
        this.no = true;
        r5.pause();
        return;
    L20:
        return;
    L5:
        if (this.no == false) goto L18;
        this.no = false;
        ValueAnimator r6 = this.qgq;
        if (r6 == null) goto L10;
        r6.resume();
        return;
    L10:
        qam();
        return;
    }

    public void setIndeterminateDrawable(Drawable r3) {
        this.jdl = r3;
        setProgressDrawable(r3);
        if (this.wc == true) goto L5;
        return;
    L5:
        if (this.qgq != null) goto L9;
        qam();
        return;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        super.setLayoutParams(xi.qam(this, r3));
    }

    public void setMax(int r3) {
        this.qam = r3;
    }

    @Override // android.view.View
    public void setPadding(int r3, int r4, int r5, int r6) {
        super.setPaddingRelative(r3, r4, r5, r6);
    }

    public void setProgress(int r3) {
        if (qam(r3) == true) goto L6;
        return;
    L6:
        if (this.nf == r3) goto L14;
        this.nf = r3;
        Drawable r4 = this.lej;
        if (r4 == null) goto L12;
        r4.setLevel((int) ((r3 * 10000.0f) / this.qam));
        return;
    L12:
        return;
    }

    public void setProgressDrawable(Drawable r4) {
        this.sh = r4;
        setBackground(r4);
        this.lej = null;
        this.xi = 0;
        this.nf = -1;
        Drawable r5 = this.sh;
        if ((r5 instanceof LayerDrawable) == false) goto L12;
        int r6 = ((LayerDrawable) r5).getNumberOfLayers();
        int r3 = 0;
    L5:
        if (r3 >= r6) goto L12;
        Drawable r7 = ((LayerDrawable) this.sh).getDrawable(r3);
        if ((r7 instanceof ScaleDrawable) == false) goto L9;
    L10:
        this.lej = r7;
    L11:
        r3 = r3 + 1;
        goto L5
    L9:
        if ((r7 instanceof ClipDrawable) == false) goto L11;
    L12:
        Drawable r8 = this.sh;
        if ((r8 instanceof RotateDrawable) == false) goto L19;
        this.lej = r8;
        return;
    }

    public wc(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.qam = 100;
    }

    private boolean qam(int r9) {
        if (lej() == true) goto L6;
        return true;
    L6:
        if ((this.lej instanceof RotateDrawable) == true) goto L8;
        return true;
    L8:
        if (r9 != 0) goto L10;
    L17:
        return true;
    L10:
        if (r9 >= this.qam) goto L17;
        long r3 = SystemClock.uptimeMillis();
        if ((r3 - this.xi) >= 48) goto L16;
        return false;
    L16:
        this.xi = r3;
        goto L17
    }
}
