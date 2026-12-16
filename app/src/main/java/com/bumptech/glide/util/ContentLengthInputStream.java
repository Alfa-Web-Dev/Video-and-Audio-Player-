package com.bumptech.glide.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ContentLengthInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f25577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25578b;

    private ContentLengthInputStream(InputStream r3, long r4) {
        super(r3);
        this.f25577a = r4;
    }

    private int a(int r5) {
        if (r5 < 0) goto L6;
        this.f25578b += r5;
        return r5;
    L6:
        if ((this.f25577a - ((long) this.f25578b)) > 0) goto L9;
        return r5;
    L9:
        throw new IOException("Failed to read all expected data, expected: " + this.f25577a + ", but read: " + this.f25578b);
    }

    public static InputStream b(InputStream r3, long r4) {
        return new ContentLengthInputStream(r3, r4);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        monitor-enter(this);
        int r3 = (int) Math.max(this.f25577a - ((long) this.f25578b), ((FilterInputStream) this).in.available());
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        monitor-enter(this);
        int r3 = super.read();     // Catch: Throwable -> L10
        if (r3 < 0) goto L6;
        int r4 = 1;
    L7:
        a(r4);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r3;
    L6:
        r4 = -1;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3) {
        return read(r3, 0, r3.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] r3, int r4, int r5) {
        monitor-enter(this);
        int r6 = a(super.read(r3, r4, r5));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r6;
    L6:
        th = move-exception;
        throw th;
    }
}
