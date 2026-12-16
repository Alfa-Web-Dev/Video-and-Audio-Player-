package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2623tl {
    public static void A00(View r3, boolean r4, View.OnClickListener r5) {
        if (r4 == true) goto L5;
        r3.setOnClickListener(r5);
        return;
    L5:
        if (r4 == false) goto L7;
        ViewOnClickListenerC2622tk r6 = new ViewOnClickListenerC2622tk(r5);
        r3.setOnClickListener(r6);
        r3.setOnTouchListener(new ViewOnTouchListenerC2621tj(r6));
        return;
    }
}
