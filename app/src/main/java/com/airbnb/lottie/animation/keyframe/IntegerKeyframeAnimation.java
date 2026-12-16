package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class IntegerKeyframeAnimation extends KeyframeAnimation<Integer> {
    public IntegerKeyframeAnimation(List r3) {
        super(r3);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return s(r3, r4);
    }

    int r(Keyframe r10, float r11) {
        if (r10.f23309b == null) goto L18;
        if (r10.f23310c != null) goto L7;
        int r3 = r10.h();
    L8:
        LottieValueCallback r4 = this.f22684e;
        if (r4 == null) goto L14;
        float r6 = r11;
        Integer r12 = (Integer) r4.b(r10.f23314g, r10.f23315h.floatValue(), (Integer) r10.f23309b, Integer.valueOf(r3), r6, e(), f());
        if (r12 == null) goto L16;
        return r12.intValue();
    L16:
        return MiscUtils.j(r10.h(), r3, r6);
    L14:
        r6 = r11;
        goto L16
    L7:
        r3 = r10.e();
        goto L8
    L18:
        throw new IllegalStateException("Missing values for keyframe.");
    }

    Integer s(Keyframe r3, float r4) {
        return Integer.valueOf(r(r3, r4));
    }
}
