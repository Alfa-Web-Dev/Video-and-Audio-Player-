package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ob3 implements RewardItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11534b;

    public ob3(int r3, String r4) {
        Intrinsics.h(r4, "type");
        this.f11533a = r3;
        this.f11534b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ob3) == true) goto L8;
        return false;
    L8:
        ob3 r6 = (ob3) r5;
        if (this.f11533a == r6.f11533a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f11534b, r6.f11534b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem
    public final int getAmount() {
        return this.f11533a;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem
    public final String getType() {
        return this.f11534b;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f11533a) * 31;
        return this.f11534b.hashCode() + r3;
    }

    public final String toString() {
        return "RewardItemImpl(amount=" + this.f11533a + ", type=" + this.f11534b + ")";
    }
}
