package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class L0 implements InterfaceC2080kr {
    public final /* synthetic */ AbstractC1048Kz A00;
    public final /* synthetic */ InterfaceC1729f6 A01;
    public final /* synthetic */ AtomicBoolean A02;

    public L0(AtomicBoolean r3, InterfaceC1729f6 r4, AbstractC1048Kz r5) {
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2080kr
    public final void AEJ() {
        this.A01.AGx(this.A00, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2080kr
    public final void AEU() {
        this.A02.set(true);
        this.A01.AGu(this.A00);
    }
}
