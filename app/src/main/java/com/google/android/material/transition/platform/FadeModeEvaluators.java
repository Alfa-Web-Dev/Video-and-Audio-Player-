package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(21)
class FadeModeEvaluators {
    private static final FadeModeEvaluator CROSS = null;
    private static final FadeModeEvaluator IN = null;
    private static final FadeModeEvaluator OUT = null;
    private static final FadeModeEvaluator THROUGH = null;

    static {
        IN = new AnonymousClass1();
        OUT = new AnonymousClass2();
        CROSS = new AnonymousClass3();
        THROUGH = new AnonymousClass4();
    }

    private FadeModeEvaluators() {
    }

    static FadeModeEvaluator get(int r3, boolean r4) {
        if (r3 != 0) goto L4;
        if (r4 == false) goto L24;
        return IN;
    L24:
        return OUT;
    L4:
        if (r3 != 1) goto L6;
        if (r4 == false) goto L19;
        return OUT;
    L19:
        return IN;
    L6:
        if (r3 == 2) goto L14;
        if (r3 != 3) goto L12;
        return THROUGH;
    L12:
        throw new IllegalArgumentException("Invalid fade mode: " + r3);
    L14:
        return CROSS;
    }
}
