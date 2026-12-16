package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1077Md extends BroadcastReceiver {
    public final /* synthetic */ C1078Me A00;

    public C1077Md(C1078Me r3) {
        this.A00 = r3;
    }

    public /* synthetic */ C1077Md(C1078Me r3, MZ r4) {
        this(r3);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r4, Intent r5) {
        int r3 = C1078Me.A01(r4);
        if (N1.A02 >= 31) goto L5;
    L8:
        C1078Me.A08(this.A00, r3);
        return;
    L5:
        if (r3 != 5) goto L8;
        C1075Mb.A02(r4, this.A00);
    }
}
