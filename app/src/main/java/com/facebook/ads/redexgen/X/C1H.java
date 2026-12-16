package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class C1H {
    public static void A00(boolean r3, C05550g r4, View r5, View r6, Runnable r7, Runnable r8) {
        if (r3 == true) goto L4;
        return;
    L4:
        if (r4 != null) goto L6;
    L11:
        r8.run();
        return;
    L6:
        if (r4.A0Y() == false) goto L11;
        if (r4.A0a(r5, r6) == false) goto L13;
        r7.run();
        return;
    }
}
