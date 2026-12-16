package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ReversableAnimatedValueInterpolator implements TimeInterpolator {
    private final TimeInterpolator sourceInterpolator;

    public ReversableAnimatedValueInterpolator(@NonNull TimeInterpolator r3) {
        this.sourceInterpolator = r3;
    }

    @NonNull
    public static TimeInterpolator of(boolean r3, @NonNull TimeInterpolator r4) {
        if (r3 == false) goto L5;
        return r4;
    L5:
        return new ReversableAnimatedValueInterpolator(r4);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float r3) {
        return 1.0f - this.sourceInterpolator.getInterpolation(r3);
    }
}
