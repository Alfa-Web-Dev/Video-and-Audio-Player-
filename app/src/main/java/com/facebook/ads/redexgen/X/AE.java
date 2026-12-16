package com.facebook.ads.redexgen.X;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class AE implements InterfaceC1502bP {
    public final /* synthetic */ C06434n A00;
    public final /* synthetic */ CountDownLatch A01;
    public final /* synthetic */ AtomicReference A02;
    public final /* synthetic */ AtomicReference A03;

    public AE(C06434n r3, AtomicReference r4, AtomicReference r5, CountDownLatch r6) {
        this.A00 = r3;
        this.A03 = r4;
        this.A02 = r5;
        this.A01 = r6;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1502bP
    public final void AES(InterfaceC1504bR r4) {
        C06434n.A07(r4.A7d(), this.A03, this.A02);
        this.A01.countDown();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1502bP
    public final void AEs(Exception r3) {
        this.A02.set(r3);
        this.A01.countDown();
    }
}
