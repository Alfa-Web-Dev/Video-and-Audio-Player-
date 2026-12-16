package org.jaudiotagger.audio.asf.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
class CountingInputStream extends FilterInputStream {
    private long markPos;
    private long readCount;

    public CountingInputStream(InputStream r3) {
        super(r3);
        this.markPos = 0;
        this.readCount = 0;
    }

    private synchronized void bytesRead(long r3) {
        monitor-enter(this);
        if (r3 >= 0) goto L11;
    L9:
        monitor-exit(this);
        return;
    L11:
        this.readCount += r3;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized long getReadCount() {
        monitor-enter(this);
        long r3 = this.readCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int r3) {
        monitor-enter(this);
        super.mark(r3);     // Catch: Throwable -> L6
        this.markPos = this.readCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int r3 = super.read();
        bytesRead(1);
        return r3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        monitor-enter(this);
        super.reset();     // Catch: Throwable -> L12
        monitor-enter(this);     // Catch: Throwable -> L12
        this.readCount = this.markPos;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r3) throws IOException {
        long r4 = super.skip(r3);
        bytesRead(r4);
        return r4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3, int r4, int r5) throws IOException {
        int r6 = super.read(r3, r4, r5);
        bytesRead(r6);
        return r6;
    }
}
