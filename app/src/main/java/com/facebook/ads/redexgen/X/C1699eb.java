package com.facebook.ads.redexgen.X;

import android.os.ConditionVariable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1699eb extends Thread {
    public final /* synthetic */ ConditionVariable A00;
    public final /* synthetic */ MF A01;

    public C1699eb(MF r3, String r4, ConditionVariable r5) {
        this.A01 = r3;
        this.A00 = r5;
        super(r4);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L24;
        return;
    L24:
        MF r3 = this.A01;     // Catch: Throwable -> L17
        monitor-enter(r3);     // Catch: Throwable -> L17
        this.A00.open();     // Catch: Throwable -> L11
        MF.A0B(this.A01);     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L11:
        th = th;
    L22:
        throw th;     // Catch: Throwable -> L17
    L14:
        th = th;
    L17:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
