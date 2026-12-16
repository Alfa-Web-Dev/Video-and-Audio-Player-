package com.facebook.ads.redexgen.X;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class InterpolatorC2350pL implements Interpolator {
    public final float A00;

    public InterpolatorC2350pL(float r3) {
        this.A00 = r3;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r5) {
        return (float) Math.pow(r5, this.A00);
    }
}
