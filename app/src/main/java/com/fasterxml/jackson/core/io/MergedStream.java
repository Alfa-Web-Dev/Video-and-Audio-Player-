package com.fasterxml.jackson.core.io;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class MergedStream extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final IOContext f31913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InputStream f31914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f31915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f31916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f31917e;

    public MergedStream(IOContext r3, InputStream r4, byte[] r5, int r6, int r7) {
        this.f31913a = r3;
        this.f31914b = r4;
        this.f31915c = r5;
        this.f31916d = r6;
        this.f31917e = r7;
    }

    private void d() {
        byte[] r3 = this.f31915c;
        if (r3 == null) goto L8;
        this.f31915c = null;
        IOContext r4 = this.f31913a;
        if (r4 == null) goto L9;
        r4.k(r3);
        return;
    L9:
        return;
    }

    @Override // java.io.InputStream
    public int available() {
        if (this.f31915c == null) goto L7;
        return this.f31917e - this.f31916d;
    L7:
        return this.f31914b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        d();
        this.f31914b.close();
    }

    @Override // java.io.InputStream
    public void mark(int r3) {
        if (this.f31915c != null) goto L6;
        this.f31914b.mark(r3);
        return;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        if (this.f31915c == null) goto L5;
        return false;
    L5:
        if (this.f31914b.markSupported() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] r3 = this.f31915c;
        if (r3 == null) goto L9;
        int r4 = this.f31916d;
        int r5 = r4 + 1;
        this.f31916d = r5;
        int r6 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r5 < this.f31917e) goto L7;
        d();
    L7:
        return r6;
    L9:
        return this.f31914b.read();
    }

    @Override // java.io.InputStream
    public void reset() {
        if (this.f31915c != null) goto L6;
        this.f31914b.reset();
        return;
    }

    @Override // java.io.InputStream
    public long skip(long r7) {
        if (this.f31915c == null) goto L9;
        int r3 = this.f31917e;
        int r4 = this.f31916d;
        long r5 = r3 - r4;
        if (r5 <= r7) goto L8;
        this.f31916d = r4 + ((int) r7);
        return r7;
    L8:
        d();
        r7 = r7 - r5;
    L11:
        if (r7 > 0) goto L13;
        return r5;
    L13:
        return r5 + this.f31914b.skip(r7);
    L9:
        r5 = 0;
        goto L11
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) {
        return read(r3, 0, r3.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] r4, int r5, int r6) {
        byte[] r3 = this.f31915c;
        if (r3 == null) goto L12;
        int r7 = this.f31917e;
        int r8 = this.f31916d;
        int r9 = r7 - r8;
        if (r6 <= r9) goto L7;
        r6 = r9;
    L7:
        System.arraycopy(r3, r8, r4, r5, r6);
        int r10 = this.f31916d + r6;
        this.f31916d = r10;
        if (r10 < this.f31917e) goto L10;
        d();
    L10:
        return r6;
    L12:
        return this.f31914b.read(r4, r5, r6);
    }
}
