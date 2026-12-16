package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.buffer.a f25730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f25731b;

    public a(com.bykv.vk.openvk.preload.geckox.buffer.a r3) {
        this.f25730a = r3;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long r3 = this.f25730a.b() - this.f25730a.c();
        if (r3 <= 2147483647L) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return (int) r3;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int r3) {
        monitor-enter(this);
        this.f25731b = r3;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] r3) throws IOException {
        return this.f25730a.b(r3);
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        monitor-enter(this);
        this.f25730a.b(this.f25731b);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public final long skip(long r3) throws IOException {
        return this.f25730a.a(r3);
    }

    @Override // java.io.InputStream
    public final int read(byte[] r3, int r4, int r5) throws IOException {
        return this.f25730a.b(r3, r4, r5);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        return this.f25730a.d();
    }
}
