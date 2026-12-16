package com.bytedance.sdk.component.nf.qam.qam.qam;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class no extends InputStream {
    HttpURLConnection nf;
    InputStream qam;

    public no(InputStream r3, HttpURLConnection r4) {
        this.qam = r3;
        this.nf = r4;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream r3 = this.qam;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream r3 = this.qam;
        if (r3 == null) goto L5;
        r3.close();
        this.qam = null;
    L5:
        HttpURLConnection r4 = this.nf;
        if (r4 == null) goto L9;
        r4.disconnect();
        this.nf = null;
        return;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int r3) {
        monitor-enter(this);
        InputStream r4 = this.qam;     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        r4.mark(r3);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        InputStream r3 = this.qam;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        InputStream r3 = this.qam;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        InputStream r3 = this.qam;
        if (r3 == null) goto L6;
        r3.reset();
        return;
    }

    @Override // java.io.InputStream
    public long skip(long r3) throws IOException {
        InputStream r4 = this.qam;
        if (r4 != null) goto L5;
        return 0;
    L5:
        return r4.skip(r3);
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) throws IOException {
        InputStream r4 = this.qam;
        if (r4 != null) goto L5;
        return 0;
    L5:
        return r4.read(r3);
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) throws IOException {
        InputStream r6 = this.qam;
        if (r6 != null) goto L5;
        return 0;
    L5:
        return r6.read(r3, r4, r5);
    }
}
