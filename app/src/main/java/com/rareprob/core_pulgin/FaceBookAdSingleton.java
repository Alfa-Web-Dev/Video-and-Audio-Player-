package com.rareprob.core_pulgin;

import com.facebook.ads.InterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R$\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\n\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/rareprob/core_pulgin/FaceBookAdSingleton;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", AbstractID3v1Tag.TAG, "Lcom/facebook/ads/InterstitialAd;", "c", "Lcom/facebook/ads/InterstitialAd;", "getMInterstitialAd", "()Lcom/facebook/ads/InterstitialAd;", "(Lcom/facebook/ads/InterstitialAd;)V", "mInterstitialAd", "Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;", "d", "Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;", "a", "()Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;", "setCallback", "(Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;)V", "callback", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FaceBookAdSingleton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FaceBookAdSingleton f58880a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f58881b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static InterstitialAd f58882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static InterstitialAdEventCallback f58883d;

    static {
        f58880a = new FaceBookAdSingleton();
        f58881b = "facebook_ad";
    }

    private FaceBookAdSingleton() {
    }

    public final InterstitialAdEventCallback a() {
        return f58883d;
    }

    public final String b() {
        return f58881b;
    }

    public final void c(InterstitialAd r3) {
        f58882c = r3;
    }
}
