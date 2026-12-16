package com.facebook.ads.redexgen.X;

import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class CallableC1629dS implements Callable<Void> {
    public final File A00;
    public final /* synthetic */ N5 A01;

    public CallableC1629dS(N5 r3, File r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    private final Void A00() throws Exception {
        N5.A05(this.A01, this.A00);
        return null;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Void call() throws Exception {
        return A00();
    }
}
