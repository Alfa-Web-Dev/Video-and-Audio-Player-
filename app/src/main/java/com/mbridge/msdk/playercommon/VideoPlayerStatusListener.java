package com.mbridge.msdk.playercommon;

/* JADX INFO: loaded from: classes5.dex */
public interface VideoPlayerStatusListener {
    void onBufferingEnd();

    void onBufferingStart(String r3);

    void onBufferingTimeOut(String r3);

    void onPlayCompleted();

    void onPlayError(String r3);

    void onPlayProgress(int r3, int r4);

    void onPlayProgressMS(int r3, int r4);

    void onPlaySetDataSourceError(String r3);

    void onPlayStarted(int r3);
}
