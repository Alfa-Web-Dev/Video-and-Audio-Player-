package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
interface FitModeEvaluator {
    void applyMask(RectF r3, float r4, FitModeResult r5);

    FitModeResult evaluate(float r3, float r4, float r5, float r6, float r7, float r8, float r9);

    boolean shouldMaskStartBounds(FitModeResult r3);
}
