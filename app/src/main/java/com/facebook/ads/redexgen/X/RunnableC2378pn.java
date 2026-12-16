package com.facebook.ads.redexgen.X;

import android.os.SystemClock;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class RunnableC2378pn implements Runnable {
    public final /* synthetic */ C2379po A00;

    public RunnableC2378pn(C2379po r3) {
        this.A00 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L17;
        return;
    L17:
    L14:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (this.A00.A0I() == true) goto L9;
        return;
    L9:
        long r5 = SystemClock.elapsedRealtime() - C2379po.A01(this.A00);     // Catch: Throwable -> L14
        long r3 = (C2379po.A02(this.A00) - C2379po.A00(this.A00)) + r5;     // Catch: Throwable -> L14
        InterfaceC2376pl r4 = C2379po.A05(this.A00);     // Catch: Throwable -> L14
        if (r4 == null) goto L12;
        r4.AGd(r3);     // Catch: Throwable -> L14
    L12:
        C2379po.A03(this.A00).postDelayed(this, 250);     // Catch: Throwable -> L14
    }
}
