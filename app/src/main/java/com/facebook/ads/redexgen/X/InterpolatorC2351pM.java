package com.facebook.ads.redexgen.X;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class InterpolatorC2351pM implements Interpolator {
    public final float A00;

    public InterpolatorC2351pM(float r3) {
        this.A00 = r3;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r6) {
        return (float) (1.0d - Math.pow(1.0f - r6, this.A00));
    }
}
