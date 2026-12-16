package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.SplitDimensionPathKeyframeAnimation;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AnimatableSplitDimensionPathValue implements AnimatableValue<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AnimatableFloatValue f22832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AnimatableFloatValue f22833b;

    public AnimatableSplitDimensionPathValue(AnimatableFloatValue r3, AnimatableFloatValue r4) {
        this.f22832a = r3;
        this.f22833b = r4;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean e() {
        if (this.f22832a.e() == true) goto L5;
        return false;
    L5:
        if (this.f22833b.e() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public BaseKeyframeAnimation f() {
        return new SplitDimensionPathKeyframeAnimation(this.f22832a.a(), this.f22833b.a());
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List g() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
