package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;

/* JADX INFO: loaded from: classes2.dex */
public class DropShadowEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AnimatableColorValue f23110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AnimatableFloatValue f23111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AnimatableFloatValue f23112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AnimatableFloatValue f23113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AnimatableFloatValue f23114e;

    DropShadowEffect(AnimatableColorValue r3, AnimatableFloatValue r4, AnimatableFloatValue r5, AnimatableFloatValue r6, AnimatableFloatValue r7) {
        this.f23110a = r3;
        this.f23111b = r4;
        this.f23112c = r5;
        this.f23113d = r6;
        this.f23114e = r7;
    }

    public AnimatableColorValue a() {
        return this.f23110a;
    }

    public AnimatableFloatValue b() {
        return this.f23112c;
    }

    public AnimatableFloatValue c() {
        return this.f23113d;
    }

    public AnimatableFloatValue d() {
        return this.f23111b;
    }

    public AnimatableFloatValue e() {
        return this.f23114e;
    }
}
