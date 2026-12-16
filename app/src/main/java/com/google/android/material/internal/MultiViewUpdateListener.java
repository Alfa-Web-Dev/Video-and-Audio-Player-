package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class MultiViewUpdateListener implements ValueAnimator.AnimatorUpdateListener {
    private final Listener listener;
    private final View[] views;

    interface Listener {
        void onAnimationUpdate(@NonNull ValueAnimator r3, @NonNull View r4);
    }

    @SuppressLint({"LambdaLast"})
    public MultiViewUpdateListener(@NonNull Listener r3, @NonNull View... r4) {
        this.listener = r3;
        this.views = r4;
    }

    public static /* synthetic */ void a(ValueAnimator r3, View r4) {
        setScale(r3, r4);
    }

    @NonNull
    public static MultiViewUpdateListener alphaListener(@NonNull View... r3) {
        return new MultiViewUpdateListener(new e(), r3);
    }

    public static /* synthetic */ void b(ValueAnimator r3, View r4) {
        setTranslationY(r3, r4);
    }

    public static /* synthetic */ void c(ValueAnimator r3, View r4) {
        setAlpha(r3, r4);
    }

    public static /* synthetic */ void d(ValueAnimator r3, View r4) {
        setTranslationX(r3, r4);
    }

    @NonNull
    public static MultiViewUpdateListener scaleListener(@NonNull View... r3) {
        return new MultiViewUpdateListener(new c(), r3);
    }

    private static void setAlpha(@NonNull ValueAnimator r3, @NonNull View r4) {
        r4.setAlpha(((Float) r3.getAnimatedValue()).floatValue());
    }

    private static void setScale(@NonNull ValueAnimator r3, @NonNull View r4) {
        Float r5 = (Float) r3.getAnimatedValue();
        r4.setScaleX(r5.floatValue());
        r4.setScaleY(r5.floatValue());
    }

    private static void setTranslationX(@NonNull ValueAnimator r3, @NonNull View r4) {
        r4.setTranslationX(((Float) r3.getAnimatedValue()).floatValue());
    }

    private static void setTranslationY(@NonNull ValueAnimator r3, @NonNull View r4) {
        r4.setTranslationY(((Float) r3.getAnimatedValue()).floatValue());
    }

    @NonNull
    public static MultiViewUpdateListener translationXListener(@NonNull View... r3) {
        return new MultiViewUpdateListener(new b(), r3);
    }

    @NonNull
    public static MultiViewUpdateListener translationYListener(@NonNull View... r3) {
        return new MultiViewUpdateListener(new d(), r3);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NonNull ValueAnimator r6) {
        View[] r3 = this.views;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        View r7 = r3[r5];
        this.listener.onAnimationUpdate(r6, r7);
        r5 = r5 + 1;
        goto L3
    }

    @NonNull
    public static MultiViewUpdateListener alphaListener(@NonNull Collection<View> r3) {
        return new MultiViewUpdateListener(new e(), r3);
    }

    @NonNull
    public static MultiViewUpdateListener scaleListener(@NonNull Collection<View> r3) {
        return new MultiViewUpdateListener(new c(), r3);
    }

    @NonNull
    public static MultiViewUpdateListener translationXListener(@NonNull Collection<View> r3) {
        return new MultiViewUpdateListener(new b(), r3);
    }

    @NonNull
    public static MultiViewUpdateListener translationYListener(@NonNull Collection<View> r3) {
        return new MultiViewUpdateListener(new d(), r3);
    }

    @SuppressLint({"LambdaLast"})
    public MultiViewUpdateListener(@NonNull Listener r3, @NonNull Collection<View> r4) {
        this.listener = r3;
        this.views = (View[]) r4.toArray(new View[0]);
    }
}
