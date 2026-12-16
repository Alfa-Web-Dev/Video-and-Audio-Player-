package com.mbridge.msdk.interstitial.request;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends c {
    public b() {
    }

    public abstract void a(CampaignUnit r3);

    @Override // com.mbridge.msdk.interstitial.request.c
    public void a(List<Frame> r3) {
    }

    public abstract void b(int r3, String r4);

    @Override // com.mbridge.msdk.interstitial.request.c
    public void a(List<g> r3, CampaignUnit r4) {
        a(r4);
    }

    @Override // com.mbridge.msdk.interstitial.request.c
    public void a(int r3, String r4) {
        b(r3, r4);
    }
}
