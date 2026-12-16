package com.bumptech.glide.load;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class HttpException extends IOException {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24549a;

    public HttpException(int r3) {
        this("Http request failed", r3);
    }

    public HttpException(String r3, int r4) {
        this(r3, r4, null);
    }

    public HttpException(String r3, int r4, Throwable r5) {
        super(r3 + ", status code: " + r4, r5);
        this.f24549a = r4;
    }
}
