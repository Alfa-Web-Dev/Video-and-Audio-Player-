package com.facebook.ads.redexgen.X;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class QL implements XN {
    public final /* synthetic */ InterfaceC1072Ly A00;
    public final /* synthetic */ Executor A01;

    public QL(Executor r3, InterfaceC1072Ly r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.XN
    public final void AIq() {
        this.A00.A3V(this.A01);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r3) {
        this.A01.execute(r3);
    }
}
