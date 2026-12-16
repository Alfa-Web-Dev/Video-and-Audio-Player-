package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TrimPathContent implements Content, BaseKeyframeAnimation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f22675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ShapeTrimPath.Type f22676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BaseKeyframeAnimation f22677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BaseKeyframeAnimation f22678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BaseKeyframeAnimation f22679g;

    public TrimPathContent(BaseLayer r3, ShapeTrimPath r4) {
        this.f22675c = new ArrayList();
        this.f22673a = r4.c();
        this.f22674b = r4.g();
        this.f22676d = r4.f();
        FloatKeyframeAnimation r5 = r4.e().a();
        this.f22677e = r5;
        FloatKeyframeAnimation r6 = r4.b().a();
        this.f22678f = r6;
        FloatKeyframeAnimation r7 = r4.d().a();
        this.f22679g = r7;
        r3.j(r5);
        r3.j(r6);
        r3.j(r7);
        r5.a(this);
        r6.a(this);
        r7.a(this);
    }

    void c(BaseKeyframeAnimation.AnimationListener r3) {
        this.f22675c.add(r3);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void d() {
        int r3 = 0;
    L4:
        if (r3 >= this.f22675c.size()) goto L6;
        ((BaseKeyframeAnimation.AnimationListener) this.f22675c.get(r3)).d();
        r3 = r3 + 1;
        goto L4
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void e(List r3, List r4) {
    }

    public BaseKeyframeAnimation g() {
        return this.f22678f;
    }

    public BaseKeyframeAnimation h() {
        return this.f22679g;
    }

    public BaseKeyframeAnimation j() {
        return this.f22677e;
    }

    ShapeTrimPath.Type k() {
        return this.f22676d;
    }

    public boolean l() {
        return this.f22674b;
    }
}
