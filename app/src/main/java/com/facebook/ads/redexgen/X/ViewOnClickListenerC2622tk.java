package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2622tk implements View.OnClickListener {
    public float A00;
    public float A01;
    public View.OnClickListener A02;

    public ViewOnClickListenerC2622tk(View.OnClickListener r3) {
        this.A02 = r3;
    }

    public final void A00(float r3, float r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (AbstractC2313oi.A02(this) == false) goto L23;
        return;
    L23:
        int r5 = view.getWidth();     // Catch: Throwable -> L20
        int r4 = view.getHeight();     // Catch: Throwable -> L20
        int diff = Math.abs(r5 - r4) / 2;     // Catch: Throwable -> L20
        if (r5 == r4) goto L18;
        if (r5 > r4) goto L10;
    L13:
        if (r4 > r5) goto L15;
        return;
    L15:
        if (this.A01 >= diff) goto L17;
        return;
    L17:
        if (this.A01 <= (r4 - diff)) goto L18;
        return;
    L10:
        if (this.A00 < diff) goto L13;
        if (this.A00 > (r5 - diff)) goto L13;
    L18:
        this.A02.onClick(view);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
