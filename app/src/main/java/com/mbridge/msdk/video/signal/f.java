package com.mbridge.msdk.video.signal;

/* JADX INFO: loaded from: classes5.dex */
public interface f {
    void configurationChanged(int r3, int r4, int r5);

    boolean endCardShowing();

    void hideAlertWebview();

    void ivRewardAdsWithoutVideo(String r3);

    boolean miniCardShowing();

    void readyStatus(int r3);

    void resizeMiniCard(int r3, int r4, int r5);

    boolean showAlertWebView();

    void showEndcard(int r3);

    void showMiniCard(int r3, int r4, int r5, int r6, int r7);

    void showVideoClickView(int r3);

    void showVideoEndCover();
}
