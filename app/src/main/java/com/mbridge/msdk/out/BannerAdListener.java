package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public interface BannerAdListener {
    void closeFullScreen(MBridgeIds r3);

    void onClick(MBridgeIds r3);

    void onCloseBanner(MBridgeIds r3);

    void onLeaveApp(MBridgeIds r3);

    void onLoadFailed(MBridgeIds r3, String r4);

    void onLoadSuccessed(MBridgeIds r3);

    void onLogImpression(MBridgeIds r3);

    void showFullScreen(MBridgeIds r3);
}
