package com.mbridge.msdk.foundation.download.core;

import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;

/* JADX INFO: loaded from: classes5.dex */
public interface RequestBuilder<T> {
    DownloadRequest<T> build();

    RequestBuilder<T> with(String r3, String r4);

    RequestBuilder<T> withConnectTimeout(long r3);

    RequestBuilder<T> withDirectoryPathExternal(String r3);

    RequestBuilder<T> withDirectoryPathInternal(String r3);

    RequestBuilder<T> withDownloadPriority(DownloadPriority r3);

    RequestBuilder<T> withDownloadStateListener(OnDownloadStateListener r3);

    RequestBuilder<T> withHeader(String r3, String r4);

    RequestBuilder<T> withHttpRetryCounter(int r3);

    RequestBuilder<T> withProgressStateListener(OnProgressStateListener r3);

    RequestBuilder<T> withReadTimeout(long r3);

    RequestBuilder<T> withTimeout(long r3);

    RequestBuilder<T> withUserAgent(String r3);

    RequestBuilder<T> withWriteTimeout(long r3);
}
