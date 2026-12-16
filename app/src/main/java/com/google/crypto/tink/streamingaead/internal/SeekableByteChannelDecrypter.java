package com.google.crypto.tink.streamingaead.internal;

import com.google.crypto.tink.StreamingAead;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class SeekableByteChannelDecrypter implements SeekableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SeekableByteChannel f41382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    SeekableByteChannel f41383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    SeekableByteChannel f41384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f41385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f41386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Deque f41387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f41388g;

    public SeekableByteChannelDecrypter(List r3, SeekableByteChannel r4, byte[] r5) {
        this.f41382a = null;
        this.f41383b = null;
        this.f41387f = new ArrayDeque();
        Iterator r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        StreamingAead r7 = (StreamingAead) r6.next();
        this.f41387f.add(r7);
        goto L4
    L6:
        this.f41384c = r4;
        this.f41385d = -1;
        this.f41386e = r4.position();
        this.f41388g = (byte[]) r5.clone();
    }

    private synchronized SeekableByteChannel d() {
        monitor-enter(this);
    L21:
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f41387f.isEmpty() == true) goto L15;
        this.f41384c.position(this.f41386e);     // Catch: Throwable -> L10
        StreamingAead r3 = (StreamingAead) this.f41387f.removeFirst();     // Catch: Throwable -> L10
        SeekableByteChannel r4 = r3.a(this.f41384c, this.f41388g);     // Catch: GeneralSecurityException -> L18 Throwable -> L10
        long r5 = this.f41385d;     // Catch: GeneralSecurityException -> L18 Throwable -> L10
        if (r5 < 0) goto L12;
        r4.position(r5);     // Catch: GeneralSecurityException -> L18 Throwable -> L10
    L12:
        monitor-exit(this);
        return r4;
    L15:
        throw new IOException("No matching key found for the ciphertext in the stream.");     // Catch: Throwable -> L10
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        this.f41384c.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        monitor-enter(this);
        boolean r3 = this.f41384c.isOpen();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized SeekableByteChannel position(long r3) {
        monitor-enter(this);
        SeekableByteChannel r4 = this.f41383b;     // Catch: Throwable -> L6
        if (r4 == null) goto L9;
        r4.position(r3);     // Catch: Throwable -> L6
    L13:
        monitor-exit(this);
        return this;
    L9:
        if (r3 < 0) goto L16;
        this.f41385d = r3;     // Catch: Throwable -> L6
        SeekableByteChannel r5 = this.f41382a;     // Catch: Throwable -> L6
        if (r5 == null) goto L13;
        r5.position(r3);     // Catch: Throwable -> L6
        goto L13
    L16:
        throw new IllegalArgumentException("Position must be non-negative");     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer r4) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (r4.remaining() != 0) goto L8;
        monitor-exit(this);
        return 0;
    L8:
        SeekableByteChannel r3 = this.f41383b;     // Catch: Throwable -> L13
        if (r3 == null) goto L16;
        int r5 = r3.read(r4);     // Catch: Throwable -> L13
        monitor-exit(this);
        return r5;
    L16:
        if (this.f41382a != null) goto L29;
        this.f41382a = d();     // Catch: Throwable -> L13
    L29:
        int r6 = this.f41382a.read(r4);     // Catch: Throwable -> L13 IOException -> L25
        if (r6 == 0) goto L20;
        this.f41383b = this.f41382a;     // Catch: Throwable -> L13 IOException -> L25
        this.f41382a = null;     // Catch: Throwable -> L13 IOException -> L25
    L23:
        monitor-exit(this);
        return r6;
    L20:
        monitor-exit(this);
        return 0;
    L25:
        this.f41382a = d();     // Catch: Throwable -> L13
        goto L29
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized long size() {
        monitor-enter(this);
        SeekableByteChannel r3 = this.f41383b;     // Catch: Throwable -> L8
        if (r3 == null) goto L11;
        long r4 = r3.size();     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    L11:
        throw new IOException("Cannot determine size before first read()-call.");     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public SeekableByteChannel truncate(long r3) {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer r3) {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized long position() {
        monitor-enter(this);
        SeekableByteChannel r3 = this.f41383b;     // Catch: Throwable -> L8
        if (r3 == null) goto L10;
        long r4 = r3.position();     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    L10:
        long r5 = this.f41385d;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r5;
    L8:
        th = move-exception;
        throw th;
    }
}
