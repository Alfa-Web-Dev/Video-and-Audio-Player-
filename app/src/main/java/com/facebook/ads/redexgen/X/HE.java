package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.bridge.gms.AdvertisingId;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class HE implements InterfaceC2101lE {
    public final /* synthetic */ AdvertisingId A00;
    public final /* synthetic */ HD A01;

    public HE(HD r3, AdvertisingId r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2101lE
    public final boolean ABF() {
        return this.A00.isLimitAdTracking();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2101lE
    public final String getId() {
        return this.A00.getId();
    }
}
