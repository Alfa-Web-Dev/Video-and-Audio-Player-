package com.google.android.gms.ads.mediation;

import com.google.android.gms.ads.AdError;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationBannerListener;", "", "onAdClicked", "", "adapter", "Lcom/google/android/gms/ads/mediation/MediationBannerAdapter;", "onAdClosed", "onAdFailedToLoad", "adError", "Lcom/google/android/gms/ads/AdError;", "error", "", "onAdLeftApplication", "onAdLoaded", "onAdOpened", "onAppEvent", "name", "", "data", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface MediationBannerListener {
    void onAdClicked(@NotNull MediationBannerAdapter r3);

    void onAdClosed(@NotNull MediationBannerAdapter r3);

    @Deprecated
    void onAdFailedToLoad(@NotNull MediationBannerAdapter r3, int r4);

    void onAdFailedToLoad(@NotNull MediationBannerAdapter r3, @NotNull AdError r4);

    void onAdLeftApplication(@NotNull MediationBannerAdapter r3);

    void onAdLoaded(@NotNull MediationBannerAdapter r3);

    void onAdOpened(@NotNull MediationBannerAdapter r3);

    void onAppEvent(@NotNull MediationBannerAdapter r3, @NotNull String r4, @NotNull String r5);
}
