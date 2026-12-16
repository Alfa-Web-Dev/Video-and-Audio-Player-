package com.example.game_lib;

import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\u0005\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/example/game_lib/GameInterstitialSingeleton;", "", "<init>", "()V", "Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAd;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAd;", "a", "()Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAd;", "(Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAd;)V", "interstitialAd", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GameInterstitialSingeleton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GameInterstitialSingeleton f30923a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static InterstitialAd f30924b;

    static {
        f30923a = new GameInterstitialSingeleton();
    }

    private GameInterstitialSingeleton() {
    }

    public final InterstitialAd a() {
        return f30924b;
    }

    public final void b(InterstitialAd r3) {
        f30924b = r3;
    }
}
