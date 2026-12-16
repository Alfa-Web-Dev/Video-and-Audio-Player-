package com.facebook.ads.redexgen.X;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AD implements YP {
    public final EnumC1374Yk A00;
    public final AbstractC06484s A01;

    public AD(AbstractC06484s r3, EnumC1374Yk r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.YP
    public void A4e(Map<InterfaceC1394Ze, YL> r3, Map<SyncModifiableBundle, EnumC1374Yk> r4) {
        r4.put(null, this.A00);
    }
}
