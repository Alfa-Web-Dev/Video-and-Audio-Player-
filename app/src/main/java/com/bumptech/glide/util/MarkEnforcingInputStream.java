package com.bumptech.glide.util;

import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class MarkEnforcingInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25597a;

    public MarkEnforcingInputStream(InputStream r3) {
        super(r3);
        this.f25597a = Integer.MIN_VALUE;
    }

    private long g(long r4) {
        int r3 = this.f25597a;
        if (r3 != 0) goto L7;
        return -1;
    L7:
        if (r3 != Integer.MIN_VALUE) goto L9;
        return r4;
    L9:
        if (r4 > r3) goto L11;
        return r4;
    L11:
        return r3;
    }

    private void h(long r4) {
        int r3 = this.f25597a;
        if (r3 != Integer.MIN_VALUE) goto L5;
        return;
    L5:
        if (r4 == (-1)) goto L9;
        this.f25597a = (int) (((long) r3) - r4);
        return;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int r3 = this.f25597a;
        if (r3 != Integer.MIN_VALUE) goto L7;
        return super.available();
    L7:
        return Math.min(r3, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int r3) {
        monitor-enter(this);
        super.mark(r3);     // Catch: Throwable -> L6
        this.f25597a = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (g(1) != (-1)) goto L6;
        return -1;
    L6:
        int r3 = super.read();
        h(1);
        return r3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        monitor-enter(this);
        super.reset();     // Catch: Throwable -> L6
        this.f25597a = Integer.MIN_VALUE;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r3) {
        long r4 = g(r3);
        if (r4 != (-1)) goto L6;
        return 0;
    L6:
        long r5 = super.skip(r4);
        h(r5);
        return r5;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        int r6 = (int) g(r5);
        if (r6 != (-1)) goto L5;
        return -1;
    L5:
        int r7 = super.read(r3, r4, r6);
        h(r7);
        return r7;
    }
}
