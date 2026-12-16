package com.google.crypto.tink.subtle;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
class StreamingAeadEncryptingStream extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StreamSegmentEncrypter f41628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ByteBuffer f41630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ByteBuffer f41631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f41632e;

    private static Buffer a(ByteBuffer r3) {
        return r3;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f41632e == true) goto L18;
        monitor-exit(this);
        return;
    L18:
        a(this.f41630c).flip();     // Catch: Throwable -> L11 GeneralSecurityException -> L13
        a(this.f41631d).clear();     // Catch: Throwable -> L11 GeneralSecurityException -> L13
        this.f41628a.a(this.f41630c, true, this.f41631d);     // Catch: Throwable -> L11 GeneralSecurityException -> L13
        a(this.f41631d).flip();     // Catch: Throwable -> L11
        ((FilterOutputStream) this).out.write(this.f41631d.array(), this.f41631d.position(), this.f41631d.remaining());     // Catch: Throwable -> L11
        this.f41632e = false;     // Catch: Throwable -> L11
        super.close();     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L13:
        e = move-exception;
        throw new IOException("ptBuffer.remaining():" + this.f41630c.remaining() + " ctBuffer.remaining():" + this.f41631d.remaining(), e);     // Catch: Throwable -> L11
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int r3) {
        write(new byte[]{(byte) r3});
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] r3) {
        write(r3, 0, r3.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] r6, int r7, int r8) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f41632e == false) goto L20;
    L6:
        if (r8 <= this.f41630c.remaining()) goto L16;
        int r3 = this.f41630c.remaining();     // Catch: Throwable -> L11
        ByteBuffer r4 = ByteBuffer.wrap(r6, r7, r3);     // Catch: Throwable -> L11
        r7 = r7 + r3;
        r8 = r8 - r3;
        a(this.f41630c).flip();     // Catch: Throwable -> L11 GeneralSecurityException -> L13
        a(this.f41631d).clear();     // Catch: Throwable -> L11 GeneralSecurityException -> L13
        this.f41628a.b(this.f41630c, r4, false, this.f41631d);     // Catch: Throwable -> L11 GeneralSecurityException -> L13
        a(this.f41631d).flip();     // Catch: Throwable -> L11
        ((FilterOutputStream) this).out.write(this.f41631d.array(), a(this.f41631d).position(), this.f41631d.remaining());     // Catch: Throwable -> L11
        a(this.f41630c).clear();     // Catch: Throwable -> L11
        a(this.f41630c).limit(this.f41629b);     // Catch: Throwable -> L11
        goto L6
    L13:
        e = move-exception;
        throw new IOException(e);     // Catch: Throwable -> L11
    L16:
        this.f41630c.put(r6, r7, r8);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L20:
        throw new IOException("Trying to write to closed stream");     // Catch: Throwable -> L11
    }
}
