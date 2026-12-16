package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;

/* JADX INFO: loaded from: classes.dex */
public final class fz3 implements RewardItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.ads.rewarded.RewardItem f5219a;

    public fz3(com.google.android.gms.ads.rewarded.RewardItem r3) {
        this.f5219a = r3;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem
    public final int getAmount() {
        return this.f5219a.getAmount();
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem
    public final String getType() {
        return this.f5219a.getType();
    }
}
