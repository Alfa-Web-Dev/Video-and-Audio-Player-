package com.facebook.ads.redexgen.X;

import android.widget.TextView;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class RunnableC2369pe implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ TextView A01;
    public final /* synthetic */ C2370pf A02;

    public RunnableC2369pe(C2370pf r3, TextView r4, int r5) {
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L11;
        return;
    L11:
        this.A02.A08(this.A01, this.A00);     // Catch: Throwable -> L8
        C2370pf.A04(this.A02, null);     // Catch: Throwable -> L8
        C2370pf.A03(this.A02, null);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
