package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1507bU {
    public static boolean A00(View r3) {
        if (r3.getBackground() != null) goto L5;
    L6:
        return true;
    L5:
        if (r3.getBackground().getAlpha() <= 0) goto L6;
        return false;
    }
}
