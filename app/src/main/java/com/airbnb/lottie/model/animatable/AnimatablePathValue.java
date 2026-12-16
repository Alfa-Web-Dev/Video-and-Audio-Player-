package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PathKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PointKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AnimatablePathValue implements AnimatableValue<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22831a;

    public AnimatablePathValue(List r3) {
        this.f22831a = r3;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean e() {
        if (this.f22831a.size() == 1) goto L5;
    L7:
        return false;
    L5:
        if (((Keyframe) this.f22831a.get(0)).i() == false) goto L7;
        return true;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public BaseKeyframeAnimation f() {
        if (((Keyframe) this.f22831a.get(0)).i() == false) goto L7;
        return new PointKeyframeAnimation(this.f22831a);
    L7:
        return new PathKeyframeAnimation(this.f22831a);
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List g() {
        return this.f22831a;
    }
}
