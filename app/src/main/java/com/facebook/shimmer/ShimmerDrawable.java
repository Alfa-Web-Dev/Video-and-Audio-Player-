package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ShimmerDrawable extends Drawable {
    private final Rect mDrawRect;
    private final Matrix mShaderMatrix;

    @Nullable
    private Shimmer mShimmer;
    private final Paint mShimmerPaint;
    private final ValueAnimator.AnimatorUpdateListener mUpdateListener;

    @Nullable
    private ValueAnimator mValueAnimator;

    public ShimmerDrawable() {
        this.mUpdateListener = new AnonymousClass1(this);
        Paint r3 = new Paint();
        this.mShimmerPaint = r3;
        this.mDrawRect = new Rect();
        this.mShaderMatrix = new Matrix();
        r3.setAntiAlias(true);
    }

    private float offset(float r3, float r4, float r5) {
        return r3 + ((r4 - r3) * r5);
    }

    private void updateShader() {
        Rect r3 = getBounds();
        int r4 = r3.width();
        int r5 = r3.height();
        if (r4 == 0) goto L25;
        if (r5 == 0) goto L26;
        Shimmer r6 = this.mShimmer;
        if (r6 == null) goto L27;
        int r7 = r6.width(r4);
        int r8 = this.mShimmer.height(r5);
        Shimmer r9 = this.mShimmer;
        boolean r10 = true;
        if (r9.shape == 1) goto L22;
        int r11 = r9.direction;
        if (r11 != 1) goto L13;
    L16:
        if (r10 == false) goto L18;
        r7 = 0;
    L18:
        if (r10 == true) goto L21;
        r8 = 0;
    L21:
        float r12 = r8;
        Shimmer r13 = this.mShimmer;
        Shader r14 = new LinearGradient(0.0f, 0.0f, r7, r12, r13.colors, r13.positions, Shader.TileMode.CLAMP);
    L23:
        this.mShimmerPaint.setShader(r14);
        return;
    L13:
        if (r11 == 3) goto L16;
        r10 = false;
        goto L16
    L22:
        float r15 = r8 / 2.0f;
        float r16 = (float) (((double) Math.max(r7, r8)) / Math.sqrt(2.0d));
        Shimmer r17 = this.mShimmer;
        r14 = new RadialGradient(r7 / 2.0f, r15, r16, r17.colors, r17.positions, Shader.TileMode.CLAMP);
        goto L23
    L27:
        return;
    L26:
        return;
    }

    private void updateValueAnimator() {
        if (this.mShimmer == null) goto L14;
        ValueAnimator r3 = this.mValueAnimator;
        if (r3 == null) goto L8;
        boolean r4 = r3.isStarted();
        this.mValueAnimator.cancel();
        this.mValueAnimator.removeAllUpdateListeners();
    L9:
        Shimmer r5 = this.mShimmer;
        ValueAnimator r6 = ValueAnimator.ofFloat(new float[]{0.0f, (r5.repeatDelay / r5.animationDuration) + 1.0f});
        this.mValueAnimator = r6;
        r6.setRepeatMode(this.mShimmer.repeatMode);
        this.mValueAnimator.setRepeatCount(this.mShimmer.repeatCount);
        ValueAnimator r7 = this.mValueAnimator;
        Shimmer r8 = this.mShimmer;
        r7.setDuration(r8.animationDuration + r8.repeatDelay);
        this.mValueAnimator.addUpdateListener(this.mUpdateListener);
        if (r4 == false) goto L13;
        this.mValueAnimator.start();
        return;
    L13:
        return;
    L8:
        r4 = false;
        goto L9
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r9) {
        if (this.mShimmer != null) goto L5;
        return;
    L5:
        if (this.mShimmerPaint.getShader() == null) goto L25;
        float r3 = (float) Math.tan(Math.toRadians(this.mShimmer.tilt));
        float r4 = this.mDrawRect.height() + (this.mDrawRect.width() * r3);
        float r5 = this.mDrawRect.width() + (r3 * this.mDrawRect.height());
        ValueAnimator r6 = this.mValueAnimator;
        float r7 = 0.0f;
        if (r6 == null) goto L10;
        float r8 = r6.getAnimatedFraction();
    L11:
        int r10 = this.mShimmer.direction;
        if (r10 != 1) goto L14;
        float r11 = offset(-r4, r4, r8);
    L22:
        this.mShaderMatrix.reset();
        this.mShaderMatrix.setRotate(this.mShimmer.tilt, this.mDrawRect.width() / 2.0f, this.mDrawRect.height() / 2.0f);
        this.mShaderMatrix.postTranslate(r7, r11);
        this.mShimmerPaint.getShader().setLocalMatrix(this.mShaderMatrix);
        r9.drawRect(this.mDrawRect, this.mShimmerPaint);
        return;
    L14:
        if (r10 != 2) goto L16;
        float r12 = offset(r5, -r5, r8);
    L18:
        r7 = r12;
        r11 = 0.0f;
        goto L22
    L16:
        if (r10 == 3) goto L19;
        r12 = offset(-r5, r5, r8);
        goto L18
    L19:
        r11 = offset(r4, -r4, r8);
        goto L22
    L10:
        r8 = 0.0f;
        goto L11
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Shimmer r3 = this.mShimmer;
        if (r3 != null) goto L5;
        return -1;
    L5:
        if (r3.clipToChildren == false) goto L7;
        return -3;
    L7:
        if (r3.alphaShimmer == false) goto L13;
        return -3;
    L13:
        return -1;
    }

    public boolean isShimmerStarted() {
        ValueAnimator r3 = this.mValueAnimator;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isStarted() == false) goto L10;
        return true;
    L10:
        return false;
    }

    void maybeStartShimmer() {
        ValueAnimator r3 = this.mValueAnimator;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isStarted() == true) goto L15;
        Shimmer r4 = this.mShimmer;
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.autoStart == true) goto L11;
        return;
    L11:
        if (getCallback() == null) goto L18;
        this.mValueAnimator.start();
        return;
    L18:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect r4) {
        super.onBoundsChange(r4);
        int r3 = r4.width();
        int r5 = r4.height();
        this.mDrawRect.set(0, 0, r3, r5);
        updateShader();
        maybeStartShimmer();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter r3) {
    }

    public void setShimmer(@Nullable Shimmer r3) {
        this.mShimmer = r3;
        if (r3 == null) goto L9;
        Paint r4 = this.mShimmerPaint;
        if (this.mShimmer.alphaShimmer == false) goto L7;
        PorterDuff.Mode r5 = PorterDuff.Mode.DST_IN;
    L8:
        r4.setXfermode(new PorterDuffXfermode(r5));
        goto L9
    L7:
        r5 = PorterDuff.Mode.SRC_IN;
    L9:
        updateShader();
        updateValueAnimator();
        invalidateSelf();
    }

    public void startShimmer() {
        if (this.mValueAnimator != null) goto L5;
        return;
    L5:
        if (isShimmerStarted() == false) goto L7;
        return;
    L7:
        if (getCallback() == null) goto L12;
        this.mValueAnimator.start();
        return;
    }

    public void stopShimmer() {
        if (this.mValueAnimator != null) goto L5;
        return;
    L5:
        if (isShimmerStarted() == false) goto L9;
        this.mValueAnimator.cancel();
        return;
    }
}
