package com.facebook.ads.redexgen.X;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class CallableC2160mC implements Callable<Boolean> {
    public final /* synthetic */ C2332p1 A00;
    public final /* synthetic */ String A01;

    public CallableC2160mC(C2332p1 r3, String r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    private final Boolean A00() throws Exception {
        this.A00.A05();
        Map r3 = C2162mE.A03();
        monitor-enter(r3);
        C2162mE.A03().put(this.A01, 2);     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
        return A00();
    }
}
