package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
public final class ScaleProvider implements VisibilityAnimatorProvider {
    private boolean growing;
    private float incomingEndScale;
    private float incomingStartScale;
    private float outgoingEndScale;
    private float outgoingStartScale;
    private boolean scaleOnDisappear;

    public ScaleProvider() {
        this(true);
    }

    private static Animator createScaleAnimator(final View r8, float r9, float r10) {
        final float r3 = r8.getScaleX();
        final float r4 = r8.getScaleY();
        ObjectAnimator r11 = ObjectAnimator.ofPropertyValuesHolder(r8, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{r3 * r9, r3 * r10}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{r9 * r4, r10 * r4})});
        r11.addListener(new AnonymousClass1(r8, r3, r4));
        return r11;
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    @Nullable
    public Animator createAppear(@NonNull ViewGroup r3, @NonNull View r4) {
        if (this.growing == false) goto L7;
        return createScaleAnimator(r4, this.incomingStartScale, this.incomingEndScale);
    L7:
        return createScaleAnimator(r4, this.outgoingEndScale, this.outgoingStartScale);
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    @Nullable
    public Animator createDisappear(@NonNull ViewGroup r3, @NonNull View r4) {
        if (this.scaleOnDisappear == true) goto L7;
        return null;
    L7:
        if (this.growing == false) goto L11;
        return createScaleAnimator(r4, this.outgoingStartScale, this.outgoingEndScale);
    L11:
        return createScaleAnimator(r4, this.incomingEndScale, this.incomingStartScale);
    }

    public float getIncomingEndScale() {
        return this.incomingEndScale;
    }

    public float getIncomingStartScale() {
        return this.incomingStartScale;
    }

    public float getOutgoingEndScale() {
        return this.outgoingEndScale;
    }

    public float getOutgoingStartScale() {
        return this.outgoingStartScale;
    }

    public boolean isGrowing() {
        return this.growing;
    }

    public boolean isScaleOnDisappear() {
        return this.scaleOnDisappear;
    }

    public void setGrowing(boolean r3) {
        this.growing = r3;
    }

    public void setIncomingEndScale(float r3) {
        this.incomingEndScale = r3;
    }

    public void setIncomingStartScale(float r3) {
        this.incomingStartScale = r3;
    }

    public void setOutgoingEndScale(float r3) {
        this.outgoingEndScale = r3;
    }

    public void setOutgoingStartScale(float r3) {
        this.outgoingStartScale = r3;
    }

    public void setScaleOnDisappear(boolean r3) {
        this.scaleOnDisappear = r3;
    }

    public ScaleProvider(boolean r3) {
        this.outgoingStartScale = 1.0f;
        this.outgoingEndScale = 1.1f;
        this.incomingStartScale = 0.8f;
        this.incomingEndScale = 1.0f;
        this.scaleOnDisappear = true;
        this.growing = r3;
    }
}
