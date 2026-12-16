package com.facebook.ads.redexgen.X;

import java.util.Collection;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class MD implements InterfaceC1706ei {
    public final /* synthetic */ C0952Hc A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public MD(JSONObject r3, C0952Hc r4, String r5) {
        this.A02 = r3;
        this.A00 = r4;
        this.A01 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1706ei
    public final String A7z() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1706ei
    public final Collection<String> A8Q() {
        return AbstractC1707ej.A03(this.A00, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1706ei
    public final EnumC1705eh A8w() {
        return AbstractC1707ej.A00(this.A02);
    }
}
