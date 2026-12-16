package com.google.crypto.tink.streamingaead.internal;

import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.subtle.RewindableReadableByteChannel;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ReadableByteChannelDecrypter implements ReadableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ReadableByteChannel f41377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ReadableByteChannel f41378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    RewindableReadableByteChannel f41379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Deque f41380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte[] f41381e;

    public ReadableByteChannelDecrypter(List r3, ReadableByteChannel r4, byte[] r5) {
        this.f41377a = null;
        this.f41378b = null;
        this.f41380d = new ArrayDeque();
        Iterator r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        StreamingAead r7 = (StreamingAead) r6.next();
        this.f41380d.add(r7);
        goto L4
    L6:
        this.f41379c = new RewindableReadableByteChannel(r4);
        this.f41381e = (byte[]) r5.clone();
    }

    private synchronized ReadableByteChannel d() {
        monitor-enter(this);
    L18:
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.f41380d.isEmpty() == true) goto L13;
        StreamingAead r3 = (StreamingAead) this.f41380d.removeFirst();     // Catch: Throwable -> L9
        ReadableByteChannel r4 = r3.b(this.f41379c, this.f41381e);     // Catch: Throwable -> L9 GeneralSecurityException -> L11
    L7:
        monitor-exit(this);
        return r4;
    L11:
        this.f41379c.h();     // Catch: Throwable -> L9
        goto L18
    L13:
        throw new IOException("No matching key found for the ciphertext in the stream.");     // Catch: Throwable -> L9
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        this.f41379c.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        monitor-enter(this);
        boolean r3 = this.f41379c.isOpen();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.ReadableByteChannel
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
        ReadableByteChannel r3 = this.f41378b;     // Catch: Throwable -> L13
        if (r3 == null) goto L16;
        int r5 = r3.read(r4);     // Catch: Throwable -> L13
        monitor-exit(this);
        return r5;
    L16:
        if (this.f41377a != null) goto L28;
        this.f41377a = d();     // Catch: Throwable -> L13
    L28:
        int r6 = this.f41377a.read(r4);     // Catch: Throwable -> L13 IOException -> L25
        if (r6 == 0) goto L20;
        this.f41378b = this.f41377a;     // Catch: Throwable -> L13 IOException -> L25
        this.f41377a = null;     // Catch: Throwable -> L13 IOException -> L25
        this.f41379c.d();     // Catch: Throwable -> L13 IOException -> L25
    L23:
        monitor-exit(this);
        return r6;
    L20:
        monitor-exit(this);
        return 0;
    L25:
        this.f41379c.h();     // Catch: Throwable -> L13
        this.f41377a = d();     // Catch: Throwable -> L13
        goto L28
    }
}
