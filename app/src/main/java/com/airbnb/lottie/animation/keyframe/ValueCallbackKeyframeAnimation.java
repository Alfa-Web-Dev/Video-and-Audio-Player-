package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class ValueCallbackKeyframeAnimation<K, A> extends BaseKeyframeAnimation<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f22747i;

    public ValueCallbackKeyframeAnimation(LottieValueCallback r3) {
        this(r3, null);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    float c() {
        return 1.0f;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public Object h() {
        LottieValueCallback r3 = this.f22684e;
        Object r4 = this.f22747i;
        return r3.b(0.0f, 0.0f, r4, r4, f(), f(), f());
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    Object i(Keyframe r3, float r4) {
        return h();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public void l() {
        if (this.f22684e == null) goto L6;
        super.l();
        return;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public void n(float r3) {
        this.f22683d = r3;
    }

    public ValueCallbackKeyframeAnimation(LottieValueCallback r3, Object r4) {
        super(Collections.EMPTY_LIST);
        o(r3);
        this.f22747i = r4;
    }
}
