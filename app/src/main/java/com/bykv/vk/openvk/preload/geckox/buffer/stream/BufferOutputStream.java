package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class BufferOutputStream extends b {
    private com.bykv.vk.openvk.preload.geckox.buffer.a mBuffer;

    public BufferOutputStream(com.bykv.vk.openvk.preload.geckox.buffer.a r3) {
        this.mBuffer = r3;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // java.io.OutputStream
    public void write(int r3) throws IOException {
        this.mBuffer.a(r3);
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3) throws IOException {
        this.mBuffer.a(r3);
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) throws IOException {
        this.mBuffer.a(r3, r4, r5);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.stream.b
    public void write(long r3, int r4) throws IOException {
        monitor-enter(this);
        this.mBuffer.b(r3);     // Catch: Throwable -> L6
        this.mBuffer.a(r4);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.stream.b
    public void write(long r3, byte[] r4) throws IOException {
        monitor-enter(this);
        this.mBuffer.b(r3);     // Catch: Throwable -> L6
        this.mBuffer.a(r4);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.stream.b
    public void write(long r3, byte[] r4, int r5, int r6) throws IOException {
        monitor-enter(this);
        this.mBuffer.b(r3);     // Catch: Throwable -> L6
        this.mBuffer.a(r4, r5, r6);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
