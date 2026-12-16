package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1862hH {
    public static boolean A00(MotionEvent r3, int r4) {
        if ((r3.getSource() & r4) != r4) goto L6;
        return true;
    L6:
        return false;
    }
}
