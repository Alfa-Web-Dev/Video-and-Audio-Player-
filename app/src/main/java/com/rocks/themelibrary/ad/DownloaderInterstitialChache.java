package com.rocks.themelibrary.ad;

import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;

/* JADX INFO: loaded from: classes6.dex */
public class DownloaderInterstitialChache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static InterstitialAd f75284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DownloaderInterstitialChache f75285b;

    static {
        f75285b = new DownloaderInterstitialChache();
    }

    private DownloaderInterstitialChache() {
    }

    public static DownloaderInterstitialChache a() {
        DownloaderInterstitialChache r3 = f75285b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        DownloaderInterstitialChache r4 = new DownloaderInterstitialChache();
        f75285b = r4;
        return r4;
    }

    public void b(InterstitialAd r3) {
        f75284a = r3;
    }
}
