package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MaskKeyframeAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f22706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f22707c;

    public MaskKeyframeAnimation(List r4) {
        this.f22707c = r4;
        this.f22705a = new ArrayList(r4.size());
        this.f22706b = new ArrayList(r4.size());
        int r3 = 0;
    L4:
        if (r3 >= r4.size()) goto L6;
        this.f22705a.add(((Mask) r4.get(r3)).b().a());
        AnimatableIntegerValue r5 = ((Mask) r4.get(r3)).c();
        this.f22706b.add(r5.f());
        r3 = r3 + 1;
        goto L4
    }

    public List a() {
        return this.f22705a;
    }

    public List b() {
        return this.f22707c;
    }

    public List c() {
        return this.f22706b;
    }
}
