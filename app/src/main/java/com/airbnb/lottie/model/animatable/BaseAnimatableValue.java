package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.value.Keyframe;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class BaseAnimatableValue<V, O> implements AnimatableValue<V, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f22855a;

    BaseAnimatableValue(List r3) {
        this.f22855a = r3;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean e() {
        if (this.f22855a.isEmpty() == false) goto L5;
    L10:
        return true;
    L5:
        if (this.f22855a.size() == 1) goto L7;
    L9:
        return false;
    L7:
        if (((Keyframe) this.f22855a.get(0)).i() == false) goto L9;
        goto L9
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List g() {
        return this.f22855a;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        if (this.f22855a.isEmpty() == true) goto L6;
        r3.append("values=");
        r3.append(Arrays.toString(this.f22855a.toArray()));
    L6:
        return r3.toString();
    }
}
