package com.facebook.ads.redexgen.X;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1637da extends BufferedInputStream {
    public int A00;
    public int A01;
    public boolean A02;

    public C1637da(InputStream r3) {
        super(r3);
        this.A00 = Integer.MAX_VALUE;
    }

    public final boolean A00() {
        return this.A02;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int r3) {
        monitor-enter(this);
        this.A00 = r3;     // Catch: Throwable -> L6
        super.mark(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if ((this.A01 + 1) <= this.A00) goto L6;
        this.A02 = true;
        return -1;
    L6:
        this.A01++;
        return super.read();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r3) throws IOException {
        if ((this.A01 + r3.length) <= this.A00) goto L7;
        this.A02 = true;
        return -1;
    L7:
        return super.read(r3);
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] r3, int r4, int r5) throws IOException {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if ((this.A01 + r5) <= this.A00) goto L9;
        this.A02 = true;     // Catch: Throwable -> L12
        monitor-exit(this);
        return -1;
    L9:
        int r6 = super.read(r3, r4, r5);     // Catch: Throwable -> L12
        int read = this.A01;     // Catch: Throwable -> L12
        this.A01 = read + r6;     // Catch: Throwable -> L12
        monitor-exit(this);
        return r6;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
        monitor-enter(this);
        this.A00 = Integer.MAX_VALUE;     // Catch: Throwable -> L7
        super.reset();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long r6) throws IOException {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if ((((long) this.A01) + r6) <= this.A00) goto L9;
        this.A02 = true;     // Catch: Throwable -> L12
        monitor-exit(this);
        return 0;
    L9:
        this.A01 += (int) r6;     // Catch: Throwable -> L12
        long r3 = super.skip(r6);     // Catch: Throwable -> L12
        monitor-exit(this);
        return r3;
    }
}
