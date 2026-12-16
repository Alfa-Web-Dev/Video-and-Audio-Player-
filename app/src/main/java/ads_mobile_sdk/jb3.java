package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;

/* JADX INFO: loaded from: classes.dex */
public final class jb3 implements RewardItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7660b;

    public jb3(int r3, String r4) {
        this.f7659a = r3;
        this.f7660b = r4;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem
    public final int getAmount() {
        return this.f7659a;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem
    public final String getType() {
        return this.f7660b;
    }
}
