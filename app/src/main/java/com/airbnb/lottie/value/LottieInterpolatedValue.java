package com.airbnb.lottie.value;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes2.dex */
abstract class LottieInterpolatedValue<T> extends LottieValueCallback<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f23332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f23333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Interpolator f23334f;

    @Override // com.airbnb.lottie.value.LottieValueCallback
    public Object a(LottieFrameInfo r3) {
        float r4 = this.f23334f.getInterpolation(r3.e());
        return d(this.f23332d, this.f23333e, r4);
    }

    abstract Object d(Object r3, Object r4, float r5);
}
