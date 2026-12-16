package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes3.dex */
abstract class BaseReader extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final IOContext f31883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected InputStream f31884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected byte[] f31885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f31886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f31887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected char[] f31888f;

    protected BaseReader(IOContext r3, InputStream r4, byte[] r5, int r6, int r7) {
        this.f31888f = null;
        this.f31883a = r3;
        this.f31884b = r4;
        this.f31885c = r5;
        this.f31886d = r6;
        this.f31887e = r7;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream r3 = this.f31884b;
        if (r3 == null) goto L6;
        this.f31884b = null;
        d();
        r3.close();
        return;
    }

    public final void d() {
        byte[] r3 = this.f31885c;
        if (r3 == null) goto L6;
        this.f31885c = null;
        this.f31883a.k(r3);
        return;
    }

    protected void e(char[] r4, int r5, int r6) {
        throw new ArrayIndexOutOfBoundsException("read(buf," + r5 + "," + r6 + "), cbuf[" + r4.length + "]");
    }

    protected void h() {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    @Override // java.io.Reader
    public int read() {
        if (this.f31888f != null) goto L6;
        this.f31888f = new char[1];
    L6:
        if (read(this.f31888f, 0, 1) >= 1) goto L10;
        return -1;
    L10:
        return this.f31888f[0];
    }
}
