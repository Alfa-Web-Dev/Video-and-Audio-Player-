package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.animation.content.ShapeModifierContent;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ShapeKeyframeAnimation extends BaseKeyframeAnimation<ShapeData, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ShapeData f22717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f22718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Path f22719k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Path f22720l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f22721m;

    public ShapeKeyframeAnimation(List r3) {
        super(r3);
        this.f22717i = new ShapeData();
        this.f22718j = new Path();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public /* bridge */ /* synthetic */ Object i(Keyframe r3, float r4) {
        return r(r3, r4);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    protected boolean p() {
        List r3 = this.f22721m;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public Path r(Keyframe r11, float r12) {
        ShapeData r3 = (ShapeData) r11.f23309b;
        ShapeData r4 = (ShapeData) r11.f23310c;
        ShapeData r5 = this.f22717i;
        if (r4 != null) goto L5;
        ShapeData r6 = r3;
    L6:
        r5.c(r3, r6, r12);
        ShapeData r7 = this.f22717i;
        List r8 = this.f22721m;
        if (r8 == null) goto L11;
        int r9 = r8.size() - 1;
    L9:
        if (r9 < 0) goto L11;
        r7 = ((ShapeModifierContent) this.f22721m.get(r9)).f(r7);
        r9 = r9 - 1;
    L11:
        MiscUtils.h(r7, this.f22718j);
        if (this.f22684e == null) goto L26;
        if (this.f22719k != null) goto L16;
        this.f22719k = new Path();
        this.f22720l = new Path();
    L16:
        MiscUtils.h(r3, this.f22719k);
        if (r4 == null) goto L19;
        MiscUtils.h(r4, this.f22720l);
    L19:
        LottieValueCallback r10 = this.f22684e;
        float r13 = r11.f23314g;
        float r14 = r11.f23315h.floatValue();
        Path r15 = this.f22719k;
        if (r4 != null) goto L22;
        Path r16 = r15;
    L24:
        return (Path) r10.b(r13, r14, r15, r16, r12, e(), f());
    L22:
        r16 = this.f22720l;
        goto L24
    L26:
        return this.f22718j;
    L5:
        r6 = r4;
        goto L6
    }

    public void s(List r3) {
        this.f22721m = r3;
    }
}
