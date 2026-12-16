package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnTouchListenerC2587tB implements View.OnTouchListener {
    public ViewOnTouchListenerC2587tB() {
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r3, MotionEvent r4) {
        switch(r4.getAction()) {
            case 0: goto L6;
            case 1: goto L5;
            default: goto L4;
        };
    L4:
        return false;
    L5:
        AbstractC2428qc.A0O(r3, 0);
        goto L4
    L6:
        AbstractC2428qc.A0O(r3, F0.A00());
        goto L4
    }
}
