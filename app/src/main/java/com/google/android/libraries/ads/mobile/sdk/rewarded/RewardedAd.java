package com.google.android.libraries.ads.mobile.sdk.rewarded;

import ads_mobile_sdk.b53;
import ads_mobile_sdk.d21;
import ads_mobile_sdk.dp1;
import ads_mobile_sdk.e21;
import ads_mobile_sdk.ma3;
import ads_mobile_sdk.mk0;
import ads_mobile_sdk.sb3;
import ads_mobile_sdk.vh0;
import ads_mobile_sdk.xb3;
import android.app.Activity;
import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardedAd;", "Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "Landroid/app/Activity;", "activity", "Lcom/google/android/libraries/ads/mobile/sdk/rewarded/OnUserEarnedRewardListener;", "onUserEarnedRewardListener", "", "show", "(Landroid/app/Activity;Lcom/google/android/libraries/ads/mobile/sdk/rewarded/OnUserEarnedRewardListener;)V", "Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardedAdEventCallback;", "getAdEventCallback", "()Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardedAdEventCallback;", "setAdEventCallback", "(Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardedAdEventCallback;)V", "adEventCallback", "u", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface RewardedAd extends Ad {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Companion f33983u = null;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardedAd$Companion;", "", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;", "adRequest", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadCallback;", "Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardedAd;", "adLoadCallback", "", "a", "(Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadCallback;)V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f33984a = null;

        static {
            f33984a = new Companion();
        }

        private Companion() {
        }

        public final void a(AdRequest r10, AdLoadCallback r11) {
            Intrinsics.h(r10, "adRequest");
            Intrinsics.h(r11, "adLoadCallback");
            xb3.f18228d.getClass();
            Intrinsics.h(r10, "adRequest");
            Intrinsics.h(r11, "adLoadCallback");
            e21.f3361a.getClass();
            dp1 r3 = (dp1) ((vh0) d21.a()).D3.get();
            vh0 r4 = ((vh0) d21.a()).f16696c;
            r10.getClass();
            ma3 r6 = ma3.f10168j;
            Boolean r7 = Boolean.FALSE;
            r3.a(new sb3((b53) new mk0(r4, r10, r10, r6, r7, r7).f10353j.get(), r11, null));
        }
    }

    static {
        f33983u = Companion.f33984a;
    }

    static void a(AdRequest r3, AdLoadCallback r4) {
        f33983u.a(r3, r4);
    }

    void setAdEventCallback(RewardedAdEventCallback r3);

    void show(Activity r3, OnUserEarnedRewardListener r4);
}
