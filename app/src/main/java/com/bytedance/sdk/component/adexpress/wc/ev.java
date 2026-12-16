package com.bytedance.sdk.component.adexpress.wc;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class ev extends View {
    private static int lej = 50;
    private int nf;
    private Paint qam;
    private ObjectAnimator sh;

    static {
    }

    public ev(Context r3) {
        this(r3, null);
    }

    private void lej() {
        Paint r3 = new Paint();
        this.qam = r3;
        r3.setAntiAlias(true);
        this.qam.setColor(Color.parseColor("#FFFFFFFF"));
        this.qam.setStyle(Paint.Style.STROKE);
        this.qam.setStrokeWidth(18.0f);
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this, "alpha", new float[]{1.0f, 0.0f});
        this.sh = r4;
        r4.setDuration(200);
    }

    static /* synthetic */ int qam(ev r3, int r4) {
        r3.nf = r4;
        return r4;
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus() == false) goto L6;
        super.invalidate();
        return;
    }

    public void nf() {
        clearAnimation();
    }

    @Override // android.view.View
    public void onDraw(Canvas r10) {
        this.qam.setShader(new LinearGradient(getMeasuredWidth() / 2, 0.0f, getMeasuredWidth() / 2, getMeasuredHeight(), -1, ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
        r10.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, this.nf, this.qam);
    }

    public ev(Context r3, AttributeSet r4) {
        this(r3, r4, -1);
    }

    static /* synthetic */ ObjectAnimator qam(ev r3) {
        return r3.sh;
    }

    public ev(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.nf = 10;
        lej();
    }

    public void qam() {
        int r3 = ((int) Math.min(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f)) - 18;
        lej = r3;
        ValueAnimator r4 = ValueAnimator.ofInt(new int[]{10, r3});
        r4.setInterpolator(new PathInterpolator(0.0f, 0.2f, 0.3f, 1.0f));
        r4.setDuration(800);
        r4.addUpdateListener(new AnonymousClass1(this));
        r4.addListener(new AnonymousClass2(this));
        r4.start();
    }
}
