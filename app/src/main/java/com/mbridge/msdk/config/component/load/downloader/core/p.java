package com.mbridge.msdk.config.component.load.downloader.core;

/* JADX INFO: loaded from: classes5.dex */
public interface p<T> {
    p<T> a(com.mbridge.msdk.config.component.load.downloader.c r3);

    p<T> a(com.mbridge.msdk.config.component.load.downloader.h r3);

    d<T> build();

    p<T> withHttpRetryCounter(int r3);

    p<T> withTimeout(long r3);
}
