package com.google.android.material.sidesheet;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
final class SheetUtils {
    private SheetUtils() {
    }

    static boolean isSwipeMostlyHorizontal(float r3, float r4) {
        if (Math.abs(r3) <= Math.abs(r4)) goto L6;
        return true;
    L6:
        return false;
    }
}
