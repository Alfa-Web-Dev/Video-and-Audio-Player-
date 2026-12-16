package com.mbridge.msdk.config.dynamic.baseview.video;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    void a(long r3);

    void a(long r3, long r4);

    void onBufferingEnd();

    void onBufferingStart();

    void onBufferingTimeOut(String r3);

    void onPlayCompleted();

    void onPlayError(String r3);
}
