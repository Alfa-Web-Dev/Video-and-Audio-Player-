package com.rocks.systemcompat;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public final class LargeScreenCompat {
    private LargeScreenCompat() {
    }

    public static boolean isOrientationRequestIgnored(Context r3) {
        if (r3 != null) goto L5;
    L11:
        return false;
    L5:
        if (Build.VERSION.SDK_INT < 36) goto L11;
        if (r3.getResources().getConfiguration().smallestScreenWidthDp < 600) goto L11;
        return true;
    }
}
