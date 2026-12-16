package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public interface InterstitialListener {
    void onInterstitialAdClick(MBridgeIds r3);

    void onInterstitialClosed(MBridgeIds r3);

    void onInterstitialLoadFail(MBridgeIds r3, String r4);

    void onInterstitialLoadSuccess(MBridgeIds r3);

    void onInterstitialShowFail(MBridgeIds r3, String r4);

    void onInterstitialShowSuccess(MBridgeIds r3);
}
