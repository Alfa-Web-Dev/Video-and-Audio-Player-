package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f56915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f56916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f56917c;

    m(r r3) {
        this.f56915a = new c();
        if (r3 == null) goto L7;
        this.f56916b = r3;
        return;
    L7:
        throw new NullPointerException("sink == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public c a() {
        return this.f56915a;
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public t b() {
        return this.f56916b.b();
    }

    @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f56917c == true) goto L26;
        c r3 = this.f56915a;     // Catch: Throwable -> L9
        long r4 = r3.f56890b;     // Catch: Throwable -> L9
        if (r4 <= 0) goto L11;
        this.f56916b.a(r3, r4);     // Catch: Throwable -> L9
    L11:
        th = null;
    L23:
        this.f56916b.close();     // Catch: Throwable -> L14
    L17:
        this.f56917c = true;
        if (th == null) goto L25;
        u.a(th);
        return;
    L25:
        return;
    L14:
        th = move-exception;
        if (th != null) goto L17;
        th = th;
    L9:
        th = th;
        goto L23
    }

    public d d() throws IOException {
        if (this.f56917c == true) goto L9;
        long r3 = this.f56915a.m();
        if (r3 <= 0) goto L7;
        this.f56916b.a(this.f56915a, r3);
    L7:
        return this;
    L9:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d, com.mbridge.msdk.thrid.okio.r, java.io.Flushable
    public void flush() throws IOException {
        if (this.f56917c == true) goto L10;
        c r3 = this.f56915a;
        long r4 = r3.f56890b;
        if (r4 <= 0) goto L7;
        this.f56916b.a(r3, r4);
    L7:
        this.f56916b.flush();
        return;
    L10:
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f56917c;
    }

    public String toString() {
        return "buffer(" + this.f56916b + ")";
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d write(byte[] r3) throws IOException {
        if (this.f56917c == true) goto L7;
        this.f56915a.a(r3);
        return d();
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d writeByte(int r3) throws IOException {
        if (this.f56917c == true) goto L7;
        this.f56915a.c(r3);
        return d();
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d writeInt(int r3) throws IOException {
        if (this.f56917c == true) goto L7;
        this.f56915a.d(r3);
        return d();
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d writeShort(int r3) throws IOException {
        if (this.f56917c == true) goto L7;
        this.f56915a.e(r3);
        return d();
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public void a(c r3, long r4) throws IOException {
        if (this.f56917c == true) goto L7;
        this.f56915a.a(r3, r4);
        d();
        return;
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d write(byte[] r3, int r4, int r5) throws IOException {
        if (this.f56917c == true) goto L7;
        this.f56915a.a(r3, r4, r5);
        return d();
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d a(String r3) throws IOException {
        if (this.f56917c == true) goto L7;
        this.f56915a.b(r3);
        return d();
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer r3) throws IOException {
        if (this.f56917c == true) goto L7;
        int r4 = this.f56915a.write(r3);
        d();
        return r4;
    L7:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d a(long r3) throws IOException {
        if (this.f56917c == true) goto L7;
        this.f56915a.i(r3);
        return d();
    L7:
        throw new IllegalStateException("closed");
    }
}
