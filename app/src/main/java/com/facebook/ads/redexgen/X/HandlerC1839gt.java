package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class HandlerC1839gt extends Handler {
    public final /* synthetic */ C1842gw A00;

    public HandlerC1839gt(C1842gw r3, Looper r4) {
        this.A00 = r3;
        super(r4);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r3) {
        switch(r3.what) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        super.handleMessage(r3);
        return;
    L6:
        C1842gw.A04(this.A00);
    }
}
