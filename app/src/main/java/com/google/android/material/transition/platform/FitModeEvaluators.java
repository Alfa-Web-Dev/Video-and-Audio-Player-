package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
class FitModeEvaluators {
    private static final FitModeEvaluator HEIGHT = null;
    private static final FitModeEvaluator WIDTH = null;

    static {
        WIDTH = new AnonymousClass1();
        HEIGHT = new AnonymousClass2();
    }

    private FitModeEvaluators() {
    }

    static FitModeEvaluator get(int r3, boolean r4, RectF r5, RectF r6) {
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L12;
        if (r3 != 2) goto L10;
        return HEIGHT;
    L10:
        throw new IllegalArgumentException("Invalid fit mode: " + r3);
    L12:
        return WIDTH;
    L14:
        if (shouldAutoFitToWidth(r4, r5, r6) == false) goto L18;
        return WIDTH;
    L18:
        return HEIGHT;
    }

    private static boolean shouldAutoFitToWidth(boolean r4, RectF r5, RectF r6) {
        float r3 = r5.width();
        float r7 = r5.height();
        float r8 = r6.width();
        float r9 = r6.height();
        float r10 = (r9 * r3) / r8;
        float r11 = (r8 * r7) / r3;
        if (r4 == false) goto L9;
        if (r10 < r7) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (r11 < r9) goto L11;
        return true;
    L11:
        return false;
    }
}
