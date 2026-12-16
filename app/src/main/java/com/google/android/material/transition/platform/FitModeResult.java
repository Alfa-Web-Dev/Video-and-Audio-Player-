package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
class FitModeResult {
    final float currentEndHeight;
    final float currentEndWidth;
    final float currentStartHeight;
    final float currentStartWidth;
    final float endScale;
    final float startScale;

    FitModeResult(float r3, float r4, float r5, float r6, float r7, float r8) {
        this.startScale = r3;
        this.endScale = r4;
        this.currentStartWidth = r5;
        this.currentStartHeight = r6;
        this.currentEndWidth = r7;
        this.currentEndHeight = r8;
    }
}
