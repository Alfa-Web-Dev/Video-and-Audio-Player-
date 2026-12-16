package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class FadeThroughDrawable extends Drawable {
    private final float[] alphas;
    private final Drawable fadeInDrawable;
    private final Drawable fadeOutDrawable;
    private float progress;

    public FadeThroughDrawable(@NonNull Drawable r3, @NonNull Drawable r4) {
        this.fadeOutDrawable = r3.getConstantState().newDrawable().mutate();
        Drawable r5 = r4.getConstantState().newDrawable().mutate();
        this.fadeInDrawable = r5;
        r5.setAlpha(0);
        this.alphas = new float[2];
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r3) {
        this.fadeOutDrawable.draw(r3);
        this.fadeInDrawable.draw(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.fadeOutDrawable.getIntrinsicHeight(), this.fadeInDrawable.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.fadeOutDrawable.getIntrinsicWidth(), this.fadeInDrawable.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.fadeOutDrawable.getMinimumHeight(), this.fadeInDrawable.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.fadeOutDrawable.getMinimumWidth(), this.fadeInDrawable.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (this.fadeOutDrawable.isStateful() == false) goto L5;
        return true;
    L5:
        if (this.fadeInDrawable.isStateful() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        if (this.progress > 0.5f) goto L5;
        this.fadeOutDrawable.setAlpha(r3);
        this.fadeInDrawable.setAlpha(0);
    L6:
        invalidateSelf();
        return;
    L5:
        this.fadeOutDrawable.setAlpha(0);
        this.fadeInDrawable.setAlpha(r3);
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int r3, int r4, int r5, int r6) {
        super.setBounds(r3, r4, r5, r6);
        this.fadeOutDrawable.setBounds(r3, r4, r5, r6);
        this.fadeInDrawable.setBounds(r3, r4, r5, r6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter r3) {
        this.fadeOutDrawable.setColorFilter(r3);
        this.fadeInDrawable.setColorFilter(r3);
        invalidateSelf();
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float r4) {
        if (this.progress == r4) goto L6;
        this.progress = r4;
        FadeThroughUtils.calculateFadeOutAndInAlphas(r4, this.alphas);
        this.fadeOutDrawable.setAlpha((int) (this.alphas[0] * 255.0f));
        this.fadeInDrawable.setAlpha((int) (this.alphas[1] * 255.0f));
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] r3) {
        boolean r4 = this.fadeOutDrawable.setState(r3);
        boolean r5 = this.fadeInDrawable.setState(r3);
        if (r4 == true) goto L8;
        if (r5 == true) goto L10;
        return false;
    L10:
        return true;
    L8:
        return true;
    }
}
