package com.mbridge.msdk.dycreator.baseview.videoview.listener;

/* JADX INFO: loaded from: classes5.dex */
public interface VideoViewEventListener {
    void onBufferingEnd();

    void onBufferingFail(String r3);

    void onBufferingStart();

    void onPlayCompleted();

    void onPlayProgress(int r3, int r4);

    void onPlayStart(String r3);

    void onPlayerError(int r3, String r4);
}
