package com.google.crypto.tink.subtle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
class StreamingAeadEncryptingChannel implements WritableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WritableByteChannel f41622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StreamSegmentEncrypter f41623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ByteBuffer f41624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ByteBuffer f41625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f41626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f41627f;

    private int a(WritableByteChannel r5, ByteBuffer r6) {
        int r3 = r6.remaining();
        int r7 = r5.write(r6);
        if (r7 < 0) goto L11;
        if (r7 > r3) goto L11;
        if (r6.remaining() != (r3 - r7)) goto L9;
        return r7;
    L9:
        throw new IOException("Unexpected state after of src after writing to dst:  src.remaining() = " + r6.remaining() + " != r - n = " + r3 + " - " + r7);
    L11:
        throw new IOException("Invalid return value from dst.write: n = " + r7 + ", r = " + r3);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.f41627f == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.f41625d.remaining() > 0) goto L10;
        this.f41625d.clear();     // Catch: Throwable -> L14 GeneralSecurityException -> L28
        this.f41624c.flip();     // Catch: Throwable -> L14 GeneralSecurityException -> L28
        this.f41623b.a(this.f41624c, true, this.f41625d);     // Catch: Throwable -> L14 GeneralSecurityException -> L28
        this.f41625d.flip();     // Catch: Throwable -> L14
    L19:
        if (this.f41625d.remaining() <= 0) goto L25;
        if (a(this.f41622a, this.f41625d) > 0) goto L19;
        throw new IOException("Failed to write ciphertext before closing");     // Catch: Throwable -> L14
    L25:
        this.f41622a.close();     // Catch: Throwable -> L14
        this.f41627f = false;     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L28:
        e = move-exception;
        throw new IOException(e);     // Catch: Throwable -> L14
    L10:
        if (a(this.f41622a, this.f41625d) > 0) goto L8;
        throw new IOException("Failed to write ciphertext before closing");     // Catch: Throwable -> L14
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f41627f;
    }

    @Override // java.nio.channels.WritableByteChannel
    public synchronized int write(ByteBuffer r7) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f41627f == false) goto L34;
        if (this.f41625d.remaining() <= 0) goto L10;
        a(this.f41622a, this.f41625d);     // Catch: Throwable -> L8
    L10:
        int r3 = r7.position();     // Catch: Throwable -> L8
    L12:
        if (r7.remaining() <= this.f41624c.remaining()) goto L29;
        if (this.f41625d.remaining() > 0) goto L16;
        int r4 = this.f41624c.remaining();     // Catch: Throwable -> L8
        ByteBuffer r5 = r7.slice();     // Catch: Throwable -> L8
        r5.limit(r4);     // Catch: Throwable -> L8
        r7.position(r7.position() + r4);     // Catch: Throwable -> L8
        this.f41624c.flip();     // Catch: Throwable -> L8 GeneralSecurityException -> L23
        this.f41625d.clear();     // Catch: Throwable -> L8 GeneralSecurityException -> L23
        if (r5.remaining() == 0) goto L25;
        this.f41623b.b(this.f41624c, r5, false, this.f41625d);     // Catch: Throwable -> L8 GeneralSecurityException -> L23
    L26:
        this.f41625d.flip();     // Catch: Throwable -> L8
        a(this.f41622a, this.f41625d);     // Catch: Throwable -> L8
        this.f41624c.clear();     // Catch: Throwable -> L8
        this.f41624c.limit(this.f41626e);     // Catch: Throwable -> L8
        goto L12
    L25:
        this.f41623b.a(this.f41624c, false, this.f41625d);     // Catch: Throwable -> L8 GeneralSecurityException -> L23
        goto L26
    L23:
        e = move-exception;
        throw new IOException(e);     // Catch: Throwable -> L8
    L16:
        int r8 = r7.position() - r3;
        monitor-exit(this);
        return r8;
    L29:
        this.f41624c.put(r7);     // Catch: Throwable -> L8
        int r9 = r7.position() - r3;
        monitor-exit(this);
        return r9;
    L34:
        throw new ClosedChannelException();     // Catch: Throwable -> L8
    }
}
