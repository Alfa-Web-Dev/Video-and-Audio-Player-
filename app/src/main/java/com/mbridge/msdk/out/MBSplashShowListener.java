package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public interface MBSplashShowListener {
    void onAdClicked(MBridgeIds r3);

    void onAdTick(MBridgeIds r3, long r4);

    void onDismiss(MBridgeIds r3, int r4);

    void onShowFailed(MBridgeIds r3, String r4);

    void onShowSuccessed(MBridgeIds r3);

    void onZoomOutPlayFinish(MBridgeIds r3);

    void onZoomOutPlayStart(MBridgeIds r3);
}
