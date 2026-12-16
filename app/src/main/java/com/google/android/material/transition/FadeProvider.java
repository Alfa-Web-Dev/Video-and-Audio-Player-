package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class FadeProvider implements VisibilityAnimatorProvider {
    private float incomingEndThreshold;

    public FadeProvider() {
        this.incomingEndThreshold = 1.0f;
    }

    private static Animator createFadeAnimator(final View r7, final float r8, final float r9, @FloatRange(from = 0.0d, to = 1.0d) final float r10, @FloatRange(from = 0.0d, to = 1.0d) final float r11, final float r12) {
        ValueAnimator r3 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r3.addUpdateListener(new AnonymousClass1(r7, r8, r9, r10, r11));
        r3.addListener(new AnonymousClass2(r7, r12));
        return r3;
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    @Nullable
    public Animator createAppear(@NonNull ViewGroup r7, @NonNull View r8) {
        if (r8.getAlpha() != 0.0f) goto L6;
        float r9 = 1.0f;
    L5:
        float r3 = r9;
        return createFadeAnimator(r8, 0.0f, r3, 0.0f, this.incomingEndThreshold, r3);
    L6:
        r9 = r8.getAlpha();
        goto L5
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    @Nullable
    public Animator createDisappear(@NonNull ViewGroup r7, @NonNull View r8) {
        if (r8.getAlpha() != 0.0f) goto L6;
        float r9 = 1.0f;
    L5:
        float r3 = r9;
        return createFadeAnimator(r8, r3, 0.0f, 0.0f, 1.0f, r3);
    L6:
        r9 = r8.getAlpha();
        goto L5
    }

    public float getIncomingEndThreshold() {
        return this.incomingEndThreshold;
    }

    public void setIncomingEndThreshold(float r3) {
        this.incomingEndThreshold = r3;
    }
}
