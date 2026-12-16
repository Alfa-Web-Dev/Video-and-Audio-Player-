package com.mbridge.msdk.foundation.download;

/* JADX INFO: loaded from: classes5.dex */
public interface OnDownloadStateListener<T> {
    void onCancelDownload(DownloadMessage<T> r3);

    void onDownloadComplete(DownloadMessage<T> r3);

    void onDownloadError(DownloadMessage<T> r3, DownloadError r4);

    void onDownloadStart(DownloadMessage<T> r3);

    void onResponseStart(DownloadMessage<T> r3);
}
