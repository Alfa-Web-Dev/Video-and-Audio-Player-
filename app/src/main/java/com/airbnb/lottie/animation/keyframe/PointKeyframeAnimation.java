package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PointKeyframeAnimation extends KeyframeAnimation<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f22715i;

    public PointKeyframeAnimation(List r3) {
        super(r3);
        this.f22715i = new PointF();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return r(r3, r4);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    protected /* bridge */ /* synthetic */ Object j(Keyframe r3, float r4, float r5, float r6) {
        return s(r3, r4, r5, r6);
    }

    public PointF r(Keyframe r3, float r4) {
        return s(r3, r4, r4, r4);
    }

    protected PointF s(Keyframe r11, float r12, float r13, float r14) {
        Object r3 = r11.f23309b;
        if (r3 == null) goto L14;
        Object r4 = r11.f23310c;
        if (r4 == null) goto L14;
        PointF r5 = (PointF) r3;
        PointF r6 = (PointF) r4;
        LottieValueCallback r7 = this.f22684e;
        if (r7 == null) goto L11;
        PointF r15 = (PointF) r7.b(r11.f23314g, r11.f23315h.floatValue(), r5, r6, r12, e(), f());
        if (r15 == null) goto L11;
        return r15;
    L11:
        PointF r16 = this.f22715i;
        float r17 = r5.x;
        float r18 = r17 + (r13 * (r6.x - r17));
        float r19 = r5.y;
        r16.set(r18, r19 + (r14 * (r6.y - r19)));
        return this.f22715i;
    L14:
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
