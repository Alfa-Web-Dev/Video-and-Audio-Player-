package com.google.android.gms.ads.mediation;

import com.google.android.gms.ads.AdError;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationInterstitialListener;", "", "onAdClicked", "", "adapter", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAdapter;", "onAdClosed", "onAdFailedToLoad", "adError", "Lcom/google/android/gms/ads/AdError;", "error", "", "onAdLeftApplication", "onAdLoaded", "onAdOpened", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface MediationInterstitialListener {
    void onAdClicked(@NotNull MediationInterstitialAdapter r3);

    void onAdClosed(@NotNull MediationInterstitialAdapter r3);

    @Deprecated
    void onAdFailedToLoad(@NotNull MediationInterstitialAdapter r3, int r4);

    void onAdFailedToLoad(@NotNull MediationInterstitialAdapter r3, @NotNull AdError r4);

    void onAdLeftApplication(@NotNull MediationInterstitialAdapter r3);

    void onAdLoaded(@NotNull MediationInterstitialAdapter r3);

    void onAdOpened(@NotNull MediationInterstitialAdapter r3);
}
