package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.GradientColorKeyframeAnimation;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.value.Keyframe;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AnimatableGradientColorValue extends BaseAnimatableValue<GradientColor, GradientColor> {
    public AnimatableGradientColorValue(List r3) {
        super(b(r3));
    }

    private static Keyframe a(Keyframe r4) {
        GradientColor r3 = (GradientColor) r4.f23309b;
        GradientColor r5 = (GradientColor) r4.f23310c;
        if (r3 == null) goto L10;
        if (r5 != null) goto L6;
        return r4;
    L6:
        if (r3.e().length == r5.e().length) goto L12;
        float[] r6 = c(r3.e(), r5.e());
        return r4.b(r3.b(r6), r5.b(r6));
    L12:
        return r4;
    L10:
        return r4;
    }

    private static List b(List r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.size()) goto L6;
        r3.set(r4, a((Keyframe) r3.get(r4)));
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    static float[] c(float[] r6, float[] r7) {
        int r3 = r6.length + r7.length;
        float[] r4 = new float[r3];
        System.arraycopy(r6, 0, r4, 0, r6.length);
        System.arraycopy(r7, 0, r4, r6.length, r7.length);
        Arrays.sort(r4);
        float r8 = Float.NaN;
        int r9 = 0;
        int r5 = 0;
    L3:
        if (r9 >= r3) goto L9;
        float r10 = r4[r9];
        if (r10 == r8) goto L7;
        r4[r5] = r10;
        r5 = r5 + 1;
        r8 = r4[r9];
    L7:
        r9 = r9 + 1;
        goto L3
    L9:
        return Arrays.copyOfRange(r4, 0, r5);
    }

    @Override // com.airbnb.lottie.model.animatable.BaseAnimatableValue, com.airbnb.lottie.model.animatable.AnimatableValue
    public /* bridge */ /* synthetic */ boolean e() {
        return super.e();
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public BaseKeyframeAnimation f() {
        return new GradientColorKeyframeAnimation(this.f22855a);
    }

    @Override // com.airbnb.lottie.model.animatable.BaseAnimatableValue, com.airbnb.lottie.model.animatable.AnimatableValue
    public /* bridge */ /* synthetic */ List g() {
        return super.g();
    }

    @Override // com.airbnb.lottie.model.animatable.BaseAnimatableValue
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
