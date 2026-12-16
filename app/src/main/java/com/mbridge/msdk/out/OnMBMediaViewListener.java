package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public interface OnMBMediaViewListener {
    void onEnterFullscreen();

    void onExitFullscreen();

    void onFinishRedirection(Campaign r3, String r4);

    void onRedirectionFailed(Campaign r3, String r4);

    void onStartRedirection(Campaign r3, String r4);

    void onVideoAdClicked(Campaign r3);

    void onVideoStart();
}
