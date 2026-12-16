package com.mbridge.msdk.advanced.request;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51551d;

    public b(int r3) {
        this.f51551d = r3;
    }

    public abstract void a(CampaignUnit r3, int r4);

    @Override // com.mbridge.msdk.advanced.request.d
    public void a(List<Frame> r3) {
    }

    public abstract void b(int r3, String r4);

    @Override // com.mbridge.msdk.advanced.request.d
    public void a(List<g> r3, CampaignUnit r4) {
        a(r4, this.f51551d);
    }

    @Override // com.mbridge.msdk.advanced.request.d
    public void a(int r3, String r4) {
        b(r3, r4);
    }
}
