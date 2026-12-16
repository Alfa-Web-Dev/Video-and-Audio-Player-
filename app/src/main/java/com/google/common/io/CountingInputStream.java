package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class CountingInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f37624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f37625b;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int r3) {
        monitor-enter(this);
        ((FilterInputStream) this).in.mark(r3);     // Catch: Throwable -> L6
        this.f37625b = this.f37624a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int r3 = ((FilterInputStream) this).in.read();
        if (r3 == (-1)) goto L5;
        this.f37624a++;
    L5:
        return r3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (((FilterInputStream) this).in.markSupported() == false) goto L15;
        if (this.f37625b == (-1)) goto L13;
        ((FilterInputStream) this).in.reset();     // Catch: Throwable -> L10
        this.f37624a = this.f37625b;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L13:
        throw new IOException("Mark not set");     // Catch: Throwable -> L10
    L15:
        throw new IOException("Mark not supported");     // Catch: Throwable -> L10
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r3) {
        long r4 = ((FilterInputStream) this).in.skip(r3);
        this.f37624a += r4;
        return r4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        int r6 = ((FilterInputStream) this).in.read(r3, r4, r5);
        if (r6 == (-1)) goto L5;
        this.f37624a += (long) r6;
    L5:
        return r6;
    }
}
