package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class FadeThroughUpdateListener implements ValueAnimator.AnimatorUpdateListener {
    private final float[] alphas;

    @Nullable
    private final View fadeInView;

    @Nullable
    private final View fadeOutView;

    public FadeThroughUpdateListener(@Nullable View r3, @Nullable View r4) {
        this.fadeOutView = r3;
        this.fadeInView = r4;
        this.alphas = new float[2];
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NonNull ValueAnimator r3) {
        FadeThroughUtils.calculateFadeOutAndInAlphas(((Float) r3.getAnimatedValue()).floatValue(), this.alphas);
        View r4 = this.fadeOutView;
        if (r4 == null) goto L5;
        r4.setAlpha(this.alphas[0]);
    L5:
        View r5 = this.fadeInView;
        if (r5 == null) goto L9;
        r5.setAlpha(this.alphas[1]);
        return;
    }
}
