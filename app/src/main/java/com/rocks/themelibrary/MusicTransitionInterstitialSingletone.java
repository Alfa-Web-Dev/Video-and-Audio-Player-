package com.rocks.themelibrary;

import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;

/* JADX INFO: loaded from: classes6.dex */
public class MusicTransitionInterstitialSingletone {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static MusicTransitionInterstitialSingletone f74765b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterstitialAd f74766a;

    static {
        f74765b = new MusicTransitionInterstitialSingletone();
    }

    private MusicTransitionInterstitialSingletone() {
        this.f74766a = null;
    }

    public static MusicTransitionInterstitialSingletone a() {
        if (f74765b != null) goto L6;
        f74765b = new MusicTransitionInterstitialSingletone();
    L6:
        return f74765b;
    }

    public InterstitialAd b() {
        return this.f74766a;
    }

    public void c(InterstitialAd r3) {
        this.f74766a = r3;
    }
}
