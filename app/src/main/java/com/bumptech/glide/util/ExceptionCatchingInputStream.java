package com.bumptech.glide.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ExceptionCatchingInputStream extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue f25579c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f25580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f25581b;

    static {
        f25579c = Util.g(0);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f25580a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f25580a.close();
    }

    @Override // java.io.InputStream
    public void mark(int r3) {
        this.f25580a.mark(r3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f25580a.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) {
        return this.f25580a.read(r3);
    L4:
        e = move-exception;
        this.f25581b = e;
        return -1;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        monitor-enter(this);
        this.f25580a.reset();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public long skip(long r3) {
        return this.f25580a.skip(r3);
    L4:
        e = move-exception;
        this.f25581b = e;
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        return this.f25580a.read(r3, r4, r5);
    L4:
        e = move-exception;
        this.f25581b = e;
        return -1;
    }

    @Override // java.io.InputStream
    public int read() {
        return this.f25580a.read();
    L4:
        e = move-exception;
        this.f25581b = e;
        return -1;
    }
}
