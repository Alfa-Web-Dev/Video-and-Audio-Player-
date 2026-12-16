package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ViewOnTouchListenerC2436qk implements View.OnTouchListener {
    public final GestureDetector A00;

    public ViewOnTouchListenerC2436qk(int r3, int r4, Context r5, InterfaceC2435qj r6) {
        this.A00 = new GestureDetector(r5, new C2434qi(this, r6, r3, r4));
    }

    public final void A00(View r3) {
        if (r3 == null) goto L5;
        r3.setOnTouchListener(this);
        return;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r3, MotionEvent r4) {
        return this.A00.onTouchEvent(r4);
    }
}
