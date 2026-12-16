package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public interface IDownloadListener {
    void onEnd(int r3, int r4, String r5);

    void onProgressUpdate(int r3);

    void onStart();

    void onStatus(int r3);
}
