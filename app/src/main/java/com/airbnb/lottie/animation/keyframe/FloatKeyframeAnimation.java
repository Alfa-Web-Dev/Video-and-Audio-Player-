package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FloatKeyframeAnimation extends KeyframeAnimation<Float> {
    public FloatKeyframeAnimation(List r3) {
        super(r3);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return t(r3, r4);
    }

    public float r() {
        return s(b(), d());
    }

    float s(Keyframe r10, float r11) {
        if (r10.f23309b == null) goto L16;
        if (r10.f23310c == null) goto L16;
        LottieValueCallback r3 = this.f22684e;
        if (r3 == null) goto L12;
        float r6 = r11;
        Float r12 = (Float) r3.b(r10.f23314g, r10.f23315h.floatValue(), (Float) r10.f23309b, (Float) r10.f23310c, r6, e(), f());
        if (r12 == null) goto L14;
        return r12.floatValue();
    L14:
        return MiscUtils.i(r10.g(), r10.d(), r6);
    L12:
        r6 = r11;
    L16:
        throw new IllegalStateException("Missing values for keyframe.");
    }

    Float t(Keyframe r3, float r4) {
        return Float.valueOf(s(r3, r4));
    }
}
