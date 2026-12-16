package com.facebook.ads.redexgen.X;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AC implements YP {
    public final AJ A00;
    public final YL A01;

    public AC(AJ r3, YL r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.YP
    public void A4e(Map<InterfaceC1394Ze, YL> r3, Map<SyncModifiableBundle, EnumC1374Yk> r4) {
        r3.put(this.A00, this.A01);
    }
}
