package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnLongClickListenerC2007jf implements View.OnLongClickListener {
    public final /* synthetic */ IG A00;
    public final /* synthetic */ C2617tf A01;

    public ViewOnLongClickListenerC2007jf(IG r3, C2617tf r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View r6) {
        if (IG.A00(this.A00) == null) goto L5;
        this.A01.setBounds(0, 0, IG.A00(this.A00).getWidth(), IG.A00(this.A00).getHeight());
        this.A01.A0D(!this.A01.A0E());
    L5:
        return true;
    }
}
