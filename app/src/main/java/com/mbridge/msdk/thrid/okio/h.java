package com.mbridge.msdk.thrid.okio;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f56898a;

    public h(s r3) {
        if (r3 == null) goto L7;
        this.f56898a = r3;
        return;
    L7:
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return this.f56898a.b();
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f56898a.close();
    }

    public final s d() {
        return this.f56898a;
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f56898a.toString() + ")";
    }
}
