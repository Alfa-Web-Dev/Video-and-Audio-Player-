package com.airbnb.lottie.value;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;

/* JADX INFO: loaded from: classes2.dex */
public class LottieValueCallback<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LottieFrameInfo f23336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BaseKeyframeAnimation f23337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Object f23338c;

    public LottieValueCallback() {
        this.f23336a = new LottieFrameInfo();
        this.f23338c = null;
    }

    public Object a(LottieFrameInfo r3) {
        return this.f23338c;
    }

    public final Object b(float r9, float r10, Object r11, Object r12, float r13, float r14, float r15) {
        return a(this.f23336a.h(r9, r10, r11, r12, r13, r14, r15));
    }

    public final void c(BaseKeyframeAnimation r3) {
        this.f23337b = r3;
    }

    public LottieValueCallback(Object r3) {
        this.f23336a = new LottieFrameInfo();
        this.f23338c = r3;
    }
}
