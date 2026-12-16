package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;

/* JADX INFO: loaded from: classes2.dex */
public class PathKeyframe extends Keyframe<PointF> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Path f22708q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Keyframe f22709r;

    public PathKeyframe(LottieComposition r11, Keyframe r12) {
        super(r11, (PointF) r12.f23309b, (PointF) r12.f23310c, r12.f23311d, r12.f23312e, r12.f23313f, r12.f23314g, r12.f23315h);
        this.f22709r = r12;
        j();
    }

    public void j() {
        Object r3 = this.f23310c;
        if (r3 == null) goto L9;
        Object r4 = this.f23309b;
        if (r4 == null) goto L9;
        if (((PointF) r4).equals(((PointF) r3).x, ((PointF) r3).y) == false) goto L9;
        boolean r5 = true;
    L10:
        Object r6 = this.f23309b;
        if (r6 == null) goto L17;
        Object r7 = this.f23310c;
        if (r7 == null) goto L18;
        if (r5 == true) goto L19;
        Keyframe r8 = this.f22709r;
        this.f22708q = Utils.d((PointF) r6, (PointF) r7, r8.f23322o, r8.f23323p);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L9:
        r5 = false;
        goto L10
    }

    Path k() {
        return this.f22708q;
    }
}
