package com.facebook.ads.redexgen.X;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ij, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class InterpolatorC1949ij implements Interpolator {
    public InterpolatorC1949ij() {
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r3) {
        float r4 = r3 - 1.0f;
        return ((((r4 * r4) * r4) * r4) * r4) + 1.0f;
    }
}
