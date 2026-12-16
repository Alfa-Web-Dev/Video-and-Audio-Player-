package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.InputStream;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class MultiInputStream extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator f37654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f37655b;

    public MultiInputStream(Iterator r3) {
        this.f37654a = (Iterator) Preconditions.t(r3);
        d();
    }

    private void d() {
        close();
        if (this.f37654a.hasNext() == false) goto L6;
        this.f37655b = ((ByteSource) this.f37654a.next()).c();
        return;
    }

    @Override // java.io.InputStream
    public int available() {
        InputStream r3 = this.f37655b;
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream r3 = this.f37655b;
        if (r3 != null) goto L12;
        return;
    L12:
        r3.close();     // Catch: Throwable -> L8
        this.f37655b = null;
        return;
    L8:
        th = move-exception;
        this.f37655b = null;
        throw th;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() {
    L2:
        InputStream r3 = this.f37655b;
        if (r3 == null) goto L8;
        int r4 = r3.read();
        if (r4 != (-1)) goto L6;
        d();
        goto L2
    L6:
        return r4;
    L8:
        return -1;
    }

    @Override // java.io.InputStream
    public long skip(long r6) {
        InputStream r3 = this.f37655b;
        if (r3 != null) goto L5;
    L15:
        return 0;
    L5:
        if (r6 <= 0) goto L15;
        long r4 = r3.skip(r6);
        if (r4 == 0) goto L11;
        return r4;
    L11:
        if (read() != (-1)) goto L14;
        return 0;
    L14:
        return this.f37655b.skip(r6 - 1) + 1;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        Preconditions.t(r3);
    L3:
        InputStream r6 = this.f37655b;
        if (r6 == null) goto L9;
        int r7 = r6.read(r3, r4, r5);
        if (r7 != (-1)) goto L7;
        d();
        goto L3
    L7:
        return r7;
    L9:
        return -1;
    }
}
