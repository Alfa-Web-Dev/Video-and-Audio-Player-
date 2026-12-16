package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class OR extends Handler {
    public final /* synthetic */ AnonymousClass94 A00;

    public OR(AnonymousClass94 r3, Looper r4) {
        this.A00 = r3;
        super(r4);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.A0N(msg);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
