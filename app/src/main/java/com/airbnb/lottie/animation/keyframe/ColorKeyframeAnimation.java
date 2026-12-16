package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ColorKeyframeAnimation extends KeyframeAnimation<Integer> {
    public ColorKeyframeAnimation(List r3) {
        super(r3);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return t(r3, r4);
    }

    public int r() {
        return s(b(), d());
    }

    public int s(Keyframe r10, float r11) {
        if (r10.f23309b == null) goto L18;
        if (r10.f23310c == null) goto L18;
        LottieValueCallback r3 = this.f22684e;
        if (r3 == null) goto L14;
        Float r4 = r10.f23315h;
        if (r4 == null) goto L14;
        float r6 = r11;
        Integer r12 = (Integer) r3.b(r10.f23314g, r4.floatValue(), (Integer) r10.f23309b, (Integer) r10.f23310c, r6, e(), f());
        if (r12 == null) goto L16;
        return r12.intValue();
    L16:
        return GammaEvaluator.c(MiscUtils.b(r6, 0.0f, 1.0f), ((Integer) r10.f23309b).intValue(), ((Integer) r10.f23310c).intValue());
    L14:
        r6 = r11;
    L18:
        throw new IllegalStateException("Missing values for keyframe.");
    }

    Integer t(Keyframe r3, float r4) {
        return Integer.valueOf(s(r3, r4));
    }
}
