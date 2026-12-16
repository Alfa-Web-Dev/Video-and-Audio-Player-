package com.google.crypto.tink.subtle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: loaded from: classes4.dex */
public final class RewindableReadableByteChannel implements ReadableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ReadableByteChannel f41562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ByteBuffer f41563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f41564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f41565d;

    public RewindableReadableByteChannel(ReadableByteChannel r3) {
        this.f41562a = r3;
        this.f41563b = null;
        this.f41564c = true;
        this.f41565d = false;
    }

    private synchronized void j(int r4) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f41563b.capacity() >= r4) goto L8;
        int r3 = this.f41563b.position();     // Catch: Throwable -> L6
        ByteBuffer r5 = ByteBuffer.allocate(Math.max(this.f41563b.capacity() * 2, r4));     // Catch: Throwable -> L6
        this.f41563b.rewind();     // Catch: Throwable -> L6
        r5.put(this.f41563b);     // Catch: Throwable -> L6
        r5.position(r3);     // Catch: Throwable -> L6
        this.f41563b = r5;     // Catch: Throwable -> L6
    L8:
        this.f41563b.limit(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        this.f41564c = false;     // Catch: Throwable -> L7
        this.f41565d = true;     // Catch: Throwable -> L7
        this.f41562a.close();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void d() {
        monitor-enter(this);
        this.f41564c = false;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void h() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.f41564c == false) goto L14;
        ByteBuffer r3 = this.f41563b;     // Catch: Throwable -> L9
        if (r3 == null) goto L11;
        r3.position(0);     // Catch: Throwable -> L9
    L11:
        monitor-exit(this);
        return;
    L14:
        throw new IOException("Cannot rewind anymore.");     // Catch: Throwable -> L9
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        monitor-enter(this);
        boolean r3 = this.f41562a.isOpen();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer r7) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f41565d == false) goto L10;
        int r8 = this.f41562a.read(r7);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r8;
    L10:
        int r3 = r7.remaining();     // Catch: Throwable -> L8
        if (r3 != 0) goto L15;
        monitor-exit(this);
        return 0;
    L15:
        ByteBuffer r4 = this.f41563b;     // Catch: Throwable -> L8
        if (r4 != null) goto L28;
        if (this.f41564c == true) goto L22;
        this.f41565d = true;     // Catch: Throwable -> L8
        int r9 = this.f41562a.read(r7);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r9;
    L22:
        ByteBuffer r5 = ByteBuffer.allocate(r3);     // Catch: Throwable -> L8
        this.f41563b = r5;     // Catch: Throwable -> L8
        int r6 = this.f41562a.read(r5);     // Catch: Throwable -> L8
        this.f41563b.flip();     // Catch: Throwable -> L8
        if (r6 <= 0) goto L25;
        r7.put(this.f41563b);     // Catch: Throwable -> L8
    L25:
        monitor-exit(this);
        return r6;
    L28:
        if (r4.remaining() < r3) goto L36;
        int r10 = this.f41563b.limit();     // Catch: Throwable -> L8
        ByteBuffer r11 = this.f41563b;     // Catch: Throwable -> L8
        r11.limit(r11.position() + r3);     // Catch: Throwable -> L8
        r7.put(this.f41563b);     // Catch: Throwable -> L8
        this.f41563b.limit(r10);     // Catch: Throwable -> L8
        if (this.f41564c == false) goto L32;
    L34:
        monitor-exit(this);
        return r3;
    L32:
        if (this.f41563b.hasRemaining() == true) goto L34;
        this.f41563b = null;     // Catch: Throwable -> L8
        this.f41565d = true;     // Catch: Throwable -> L8
        goto L34
    L36:
        int r12 = this.f41563b.remaining();     // Catch: Throwable -> L8
        int r13 = this.f41563b.position();     // Catch: Throwable -> L8
        int r14 = this.f41563b.limit();     // Catch: Throwable -> L8
        j((r3 - r12) + r14);     // Catch: Throwable -> L8
        this.f41563b.position(r14);     // Catch: Throwable -> L8
        int r15 = this.f41562a.read(this.f41563b);     // Catch: Throwable -> L8
        this.f41563b.flip();     // Catch: Throwable -> L8
        this.f41563b.position(r13);     // Catch: Throwable -> L8
        r7.put(this.f41563b);     // Catch: Throwable -> L8
        if (r12 != 0) goto L42;
        if (r15 >= 0) goto L42;
        monitor-exit(this);
        return -1;
    L42:
        int r16 = this.f41563b.position() - r13;     // Catch: Throwable -> L8
        if (this.f41564c == false) goto L45;
    L47:
        monitor-exit(this);
        return r16;
    L45:
        if (this.f41563b.hasRemaining() == true) goto L47;
        this.f41563b = null;     // Catch: Throwable -> L8
        this.f41565d = true;     // Catch: Throwable -> L8
        goto L47
    }
}
