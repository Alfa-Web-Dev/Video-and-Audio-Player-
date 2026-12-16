package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PathKeyframeAnimation extends KeyframeAnimation<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f22710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f22711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f22712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PathMeasure f22713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private PathKeyframe f22714m;

    public PathKeyframeAnimation(List r3) {
        super(r3);
        this.f22710i = new PointF();
        this.f22711j = new float[2];
        this.f22712k = new float[2];
        this.f22713l = new PathMeasure();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return r(r3, r4);
    }

    public PointF r(Keyframe r11, float r12) {
        PathKeyframe r3 = (PathKeyframe) r11;
        Path r4 = r3.k();
        LottieValueCallback r5 = this.f22684e;
        if (r5 != null) goto L5;
    L9:
        float r8 = r12;
    L10:
        if (r4 != null) goto L14;
        return (PointF) r11.f23309b;
    L14:
        if (this.f22714m == r3) goto L16;
        this.f22713l.setPath(r4, false);
        this.f22714m = r3;
    L16:
        float r13 = this.f22713l.getLength();
        float r6 = r8 * r13;
        this.f22713l.getPosTan(r6, this.f22711j, this.f22712k);
        PointF r7 = this.f22710i;
        float[] r9 = this.f22711j;
        r7.set(r9[0], r9[1]);
        if (r6 >= 0.0f) goto L20;
        PointF r14 = this.f22710i;
        float[] r10 = this.f22712k;
        r14.offset(r10[0] * r6, r10[1] * r6);
    L23:
        return this.f22710i;
    L20:
        if (r6 <= r13) goto L23;
        PointF r15 = this.f22710i;
        float[] r16 = this.f22712k;
        float r17 = r6 - r13;
        r15.offset(r16[0] * r17, r16[1] * r17);
        goto L23
    L5:
        if (r11.f23315h == null) goto L9;
        r8 = r12;
        PointF r18 = (PointF) r5.b(r3.f23314g, r3.f23315h.floatValue(), (PointF) r3.f23309b, (PointF) r3.f23310c, e(), r8, f());
        if (r18 == null) goto L10;
        return r18;
    }
}
