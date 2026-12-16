package ads_mobile_sdk;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes.dex */
public final class je1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f7704a;

    public je1(n03 r3) {
        this.f7704a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        n03 r3 = this.f7704a;
        return md1.a(r3, CampaignEx.KEY_OMID, r3, false);
    }
}
