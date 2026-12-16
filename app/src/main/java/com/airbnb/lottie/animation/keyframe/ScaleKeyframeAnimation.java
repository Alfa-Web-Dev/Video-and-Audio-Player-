package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleKeyframeAnimation extends KeyframeAnimation<ScaleXY> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ScaleXY f22716i;

    public ScaleKeyframeAnimation(List r3) {
        super(r3);
        this.f22716i = new ScaleXY();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return r(r3, r4);
    }

    public ScaleXY r(Keyframe r11, float r12) {
        Object r3 = r11.f23309b;
        if (r3 == null) goto L15;
        Object r4 = r11.f23310c;
        if (r4 == null) goto L15;
        ScaleXY r5 = (ScaleXY) r3;
        ScaleXY r6 = (ScaleXY) r4;
        LottieValueCallback r7 = this.f22684e;
        if (r7 == null) goto L11;
        float r8 = r12;
        ScaleXY r13 = (ScaleXY) r7.b(r11.f23314g, r11.f23315h.floatValue(), r5, r6, r8, e(), f());
        if (r13 == null) goto L12;
        return r13;
    L12:
        this.f22716i.d(MiscUtils.i(r5.b(), r6.b(), r8), MiscUtils.i(r5.c(), r6.c(), r8));
        return this.f22716i;
    L11:
        r8 = r12;
    L15:
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
