package com.bumptech.glide.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public final class ExceptionPassthroughInputStream extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue f25582c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f25583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f25584b;

    static {
        f25582c = Util.g(0);
    }

    ExceptionPassthroughInputStream() {
    }

    public static ExceptionPassthroughInputStream e(InputStream r3) {
        Queue r4 = f25582c;
        monitor-enter(r4);
        ExceptionPassthroughInputStream r5 = (ExceptionPassthroughInputStream) r4.poll();     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        if (r5 != null) goto L8;
        r5 = new ExceptionPassthroughInputStream();
    L8:
        r5.g(r3);
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f25583a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f25583a.close();
    }

    public IOException d() {
        return this.f25584b;
    }

    void g(InputStream r3) {
        this.f25583a = r3;
    }

    @Override // java.io.InputStream
    public void mark(int r3) {
        this.f25583a.mark(r3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f25583a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        return this.f25583a.read();
    L4:
        e = move-exception;
        this.f25584b = e;
        throw e;
    }

    public void release() {
        this.f25584b = null;
        this.f25583a = null;
        Queue r3 = f25582c;
        monitor-enter(r3);
        r3.offer(this);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        monitor-enter(this);
        this.f25583a.reset();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public long skip(long r3) {
        return this.f25583a.skip(r3);
    L4:
        e = move-exception;
        this.f25584b = e;
        throw e;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) {
        return this.f25583a.read(r3);
    L4:
        e = move-exception;
        this.f25584b = e;
        throw e;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        return this.f25583a.read(r3, r4, r5);
    L4:
        e = move-exception;
        this.f25584b = e;
        throw e;
    }
}
