package com.google.android.material.internal;

import androidx.annotation.FloatRange;

/* JADX INFO: loaded from: classes4.dex */
final class FadeThroughUtils {
    static final float THRESHOLD_ALPHA = 0.5f;

    private FadeThroughUtils() {
    }

    static void calculateFadeOutAndInAlphas(@FloatRange(from = 0.0d, to = 1.0d) float r6, float[] r7) {
        if (r6 > 0.5f) goto L6;
        r7[0] = 1.0f - (r6 * 2.0f);
        r7[1] = 0.0f;
        return;
    L6:
        r7[0] = 0.0f;
        r7[1] = (r6 * 2.0f) - 1.0f;
    }
}
