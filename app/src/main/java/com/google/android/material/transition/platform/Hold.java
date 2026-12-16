package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
public final class Hold extends Visibility {
    public Hold() {
    }

    @Override // android.transition.Visibility
    @NonNull
    public Animator onAppear(@NonNull ViewGroup r3, @NonNull View r4, @Nullable TransitionValues r5, @Nullable TransitionValues r6) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }

    @Override // android.transition.Visibility
    @NonNull
    public Animator onDisappear(@NonNull ViewGroup r3, @NonNull View r4, @Nullable TransitionValues r5, @Nullable TransitionValues r6) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }
}
