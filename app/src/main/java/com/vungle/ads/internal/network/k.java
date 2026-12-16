package com.vungle.ads.internal.network;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaType f81010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f81011b;

    public k(MediaType r3, long r4) {
        this.f81010a = r3;
        this.f81011b = r4;
    }

    @Override // okhttp3.ResponseBody
    public final long contentLength() {
        return this.f81011b;
    }

    @Override // okhttp3.ResponseBody
    public final MediaType contentType() {
        return this.f81010a;
    }

    @Override // okhttp3.ResponseBody
    public final BufferedSource source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
