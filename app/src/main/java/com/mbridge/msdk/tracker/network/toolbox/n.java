package com.mbridge.msdk.tracker.network.toolbox;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class n extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f57136a;

    public n(c r3, int r4) {
        this.f57136a = r3;
        ((ByteArrayOutputStream) this).buf = r3.a(Math.max(r4, 256));
    }

    private void a(int r4) {
        int r3 = ((ByteArrayOutputStream) this).count + r4;
        if (r3 > ((ByteArrayOutputStream) this).buf.length) goto L5;
        return;
    L5:
        byte[] r5 = this.f57136a.a(r3 * 2);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, r5, 0, ((ByteArrayOutputStream) this).count);
        this.f57136a.a(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = r5;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f57136a.a(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public void finalize() {
        this.f57136a.a(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] r3, int r4, int r5) {
        monitor-enter(this);
        a(r5);     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        super.write(r3, r4, r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int r3) {
        monitor-enter(this);
        a(1);     // Catch: Throwable -> L7
        super.write(r3);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
