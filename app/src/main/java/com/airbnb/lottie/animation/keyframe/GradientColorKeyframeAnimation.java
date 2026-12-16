package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GradientColorKeyframeAnimation extends KeyframeAnimation<GradientColor> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final GradientColor f22704i;

    public GradientColorKeyframeAnimation(List r4) {
        super(r4);
        int r3 = 0;
        int r5 = 0;
    L4:
        if (r3 >= r4.size()) goto L9;
        GradientColor r6 = (GradientColor) ((Keyframe) r4.get(r3)).f23309b;
        if (r6 == null) goto L8;
        r5 = Math.max(r5, r6.f());
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        this.f22704i = new GradientColor(new float[r5], new int[r5]);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return r(r3, r4);
    }

    GradientColor r(Keyframe r3, float r4) {
        this.f22704i.g((GradientColor) r3.f23309b, (GradientColor) r3.f23310c, r4);
        return this.f22704i;
    }
}
