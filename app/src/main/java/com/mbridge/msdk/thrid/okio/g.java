package com.mbridge.msdk.thrid.okio;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f56897a;

    public g(r r3) {
        if (r3 == null) goto L7;
        this.f56897a = r3;
        return;
    L7:
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public void a(c r3, long r4) throws IOException {
        this.f56897a.a(r3, r4);
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public t b() {
        return this.f56897a.b();
    }

    @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f56897a.close();
    }

    @Override // com.mbridge.msdk.thrid.okio.r, java.io.Flushable
    public void flush() throws IOException {
        this.f56897a.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f56897a.toString() + ")";
    }
}
