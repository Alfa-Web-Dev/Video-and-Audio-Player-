package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
class FadeModeResult {
    final int endAlpha;
    final boolean endOnTop;
    final int startAlpha;

    private FadeModeResult(int r3, int r4, boolean r5) {
        this.startAlpha = r3;
        this.endAlpha = r4;
        this.endOnTop = r5;
    }

    static FadeModeResult endOnTop(int r3, int r4) {
        return new FadeModeResult(r3, r4, true);
    }

    static FadeModeResult startOnTop(int r3, int r4) {
        return new FadeModeResult(r3, r4, false);
    }
}
