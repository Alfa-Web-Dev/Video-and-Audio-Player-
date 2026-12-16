package com.vungle.ads.internal.network;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ResponseBody f81007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BufferedSource f81008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f81009c;

    public j(ResponseBody r3) {
        Intrinsics.h(r3, "delegate");
        this.f81007a = r3;
        this.f81008b = Okio.d(new i(this, r3.source()));
    }

    public final void a(IOException r3) {
        this.f81009c = r3;
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f81007a.close();
    }

    @Override // okhttp3.ResponseBody
    public final long contentLength() {
        return this.f81007a.contentLength();
    }

    @Override // okhttp3.ResponseBody
    public final MediaType contentType() {
        return this.f81007a.contentType();
    }

    @Override // okhttp3.ResponseBody
    public final BufferedSource source() {
        return this.f81008b;
    }

    public final void a() {
        IOException r3 = this.f81009c;
        if (r3 != null) goto L5;
        return;
    L5:
        throw r3;
    }
}
