package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f22722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final PointF f22723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final BaseKeyframeAnimation f22724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final BaseKeyframeAnimation f22725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected LottieValueCallback f22726m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected LottieValueCallback f22727n;

    public SplitDimensionPathKeyframeAnimation(BaseKeyframeAnimation r3, BaseKeyframeAnimation r4) {
        super(Collections.EMPTY_LIST);
        this.f22722i = new PointF();
        this.f22723j = new PointF();
        this.f22724k = r3;
        this.f22725l = r4;
        n(f());
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public /* bridge */ /* synthetic */ Object h() {
        return r();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return s(r3, r4);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public void n(float r3) {
        this.f22724k.n(r3);
        this.f22725l.n(r3);
        this.f22722i.set(((Float) this.f22724k.h()).floatValue(), ((Float) this.f22725l.h()).floatValue());
        int r4 = 0;
    L4:
        if (r4 >= this.f22680a.size()) goto L6;
        ((BaseKeyframeAnimation.AnimationListener) this.f22680a.get(r4)).d();
        r4 = r4 + 1;
        goto L4
    }

    public PointF r() {
        return s(null, 0.0f);
    }

    PointF s(Keyframe r10, float r11) {
        Float r12 = null;
        if (this.f22726m == null) goto L11;
        Keyframe r13 = this.f22724k.b();
        if (r13 == null) goto L11;
        Float r3 = r13.f23315h;
        LottieValueCallback r4 = this.f22726m;
        float r5 = r13.f23314g;
        if (r3 != null) goto L9;
        float r6 = r5;
    L10:
        Float r14 = (Float) r4.b(r5, r6, (Float) r13.f23309b, (Float) r13.f23310c, this.f22724k.d(), this.f22724k.e(), this.f22724k.f());
    L13:
        if (this.f22727n == null) goto L22;
        Keyframe r7 = this.f22725l.b();
        if (r7 == null) goto L22;
        Float r15 = r7.f23315h;
        LottieValueCallback r8 = this.f22727n;
        float r9 = r7.f23314g;
        if (r15 != null) goto L19;
        float r16 = r9;
    L20:
        r12 = (Float) r8.b(r9, r16, (Float) r7.f23309b, (Float) r7.f23310c, this.f22725l.d(), this.f22725l.e(), this.f22725l.f());
        goto L22
    L19:
        r16 = r15.floatValue();
    L22:
        if (r14 != null) goto L24;
        this.f22723j.set(this.f22722i.x, 0.0f);
    L25:
        if (r12 != null) goto L27;
        PointF r17 = this.f22723j;
        r17.set(r17.x, this.f22722i.y);
    L29:
        return this.f22723j;
    L27:
        PointF r18 = this.f22723j;
        r18.set(r18.x, r12.floatValue());
        goto L29
    L24:
        this.f22723j.set(r14.floatValue(), 0.0f);
        goto L25
    L9:
        r6 = r3.floatValue();
    L11:
        r14 = null;
        goto L13
    }

    public void t(LottieValueCallback r3) {
        LottieValueCallback r4 = this.f22726m;
        if (r4 == null) goto L5;
        r4.c(null);
    L5:
        this.f22726m = r3;
        if (r3 == null) goto L9;
        r3.c(this);
        return;
    }

    public void u(LottieValueCallback r3) {
        LottieValueCallback r4 = this.f22727n;
        if (r4 == null) goto L5;
        r4.c(null);
    L5:
        this.f22727n = r3;
        if (r3 == null) goto L9;
        r3.c(this);
        return;
    }
}
