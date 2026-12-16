package com.rocks.customthemelib.themepreferences.utils;

import com.google.android.libraries.ads.mobile.sdk.rewarded.OnUserEarnedRewardListener;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/rocks/customthemelib/themepreferences/utils/UtilsKt$showRewardedAd$2", "Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardedAdEventCallback;", "Lcom/google/android/libraries/ads/mobile/sdk/rewarded/OnUserEarnedRewardListener;", "Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardItem;", "p0", "", "e", "(Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardItem;)V", "customthemelib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UtilsKt$showRewardedAd$2 implements RewardedAdEventCallback, OnUserEarnedRewardListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicBoolean f60914a;

    UtilsKt$showRewardedAd$2(AtomicBoolean r3) {
        this.f60914a = r3;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.OnUserEarnedRewardListener
    public void e(RewardItem r3) {
        Intrinsics.h(r3, "p0");
        this.f60914a.set(true);
    }
}
