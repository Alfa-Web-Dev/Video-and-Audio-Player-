package com.google.crypto.tink.subtle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class StreamingAeadDecryptingChannel implements ReadableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ReadableByteChannel f41597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f41598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f41599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f41600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f41601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f41602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f41603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f41604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f41605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f41606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final StreamSegmentDecrypter f41607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f41608l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f41609m;

    public StreamingAeadDecryptingChannel(NonceBasedStreamingAead r3, ReadableByteChannel r4, byte[] r5) {
        this.f41607k = r3.i();
        this.f41597a = r4;
        this.f41600d = ByteBuffer.allocate(r3.g());
        this.f41605i = Arrays.copyOf(r5, r5.length);
        int r6 = r3.f();
        this.f41608l = r6;
        ByteBuffer r7 = ByteBuffer.allocate(r6 + 1);
        this.f41598b = r7;
        r7.limit(0);
        this.f41609m = r6 - r3.d();
        ByteBuffer r8 = ByteBuffer.allocate(r3.h() + 16);
        this.f41599c = r8;
        r8.limit(0);
        this.f41601e = false;
        this.f41602f = false;
        this.f41603g = false;
        this.f41606j = 0;
        this.f41604h = true;
    }

    private void a(ByteBuffer r3) {
    L2:
        int r4 = this.f41597a.read(r3);
        if (r4 <= 0) goto L7;
        if (r3.remaining() > 0) goto L2;
    L7:
        if (r4 < (-1)) goto L12;
        if (r4 != (-1)) goto L16;
        this.f41602f = true;
        return;
    L16:
        return;
    L12:
        throw new IOException("Unexpected return value from ciphertextChannel.read");
    }

    private void d() {
        this.f41604h = false;
        this.f41599c.limit(0);
    }

    private boolean h() {
        if (this.f41602f == true) goto L5;
        a(this.f41598b);
    L5:
        byte r3 = 0;
        if (this.f41598b.remaining() <= 0) goto L11;
        if (this.f41602f == true) goto L11;
        return false;
    L11:
        if (this.f41602f == true) goto L13;
        ByteBuffer r4 = this.f41598b;
        r3 = r4.get(r4.position() - 1);
        ByteBuffer r5 = this.f41598b;
        r5.position(r5.position() - 1);
    L13:
        this.f41598b.flip();
        this.f41599c.clear();
        this.f41607k.b(this.f41598b, this.f41606j, this.f41602f, this.f41599c);     // Catch: GeneralSecurityException -> L19
        this.f41606j++;
        this.f41599c.flip();
        this.f41598b.clear();
        if (this.f41602f == true) goto L18;
        this.f41598b.clear();
        this.f41598b.limit(this.f41608l + 1);
        this.f41598b.put(r3);
    L18:
        return true;
    L19:
        e = move-exception;
        d();
        throw new IOException(e.getMessage() + "\n" + toString() + "\nsegmentNr:" + this.f41606j + " endOfCiphertext:" + this.f41602f, e);
    }

    private boolean k() {
        if (this.f41602f == true) goto L15;
        a(this.f41600d);
        if (this.f41600d.remaining() <= 0) goto L8;
        return false;
    L8:
        this.f41600d.flip();
        this.f41607k.a(this.f41600d, this.f41605i);     // Catch: GeneralSecurityException -> L11
        this.f41601e = true;     // Catch: GeneralSecurityException -> L11
        return true;
    L11:
        e = move-exception;
        d();
        throw new IOException(e);
    L15:
        throw new IOException("Ciphertext is too short");
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        this.f41597a.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        monitor-enter(this);
        boolean r3 = this.f41597a.isOpen();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer r7) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.f41604h == false) goto L44;
        if (this.f41601e == true) goto L17;
        if (k() == true) goto L12;
        monitor-exit(this);
        return 0;
    L12:
        this.f41598b.clear();     // Catch: Throwable -> L13
        this.f41598b.limit(this.f41609m + 1);     // Catch: Throwable -> L13
    L17:
        if (this.f41603g == false) goto L20;
        monitor-exit(this);
        return -1;
    L20:
        int r3 = r7.position();     // Catch: Throwable -> L13
    L22:
        if (r7.remaining() <= 0) goto L35;
        if (this.f41599c.remaining() != 0) goto L32;
        if (this.f41602f == true) goto L27;
        if (h() == true) goto L32;
    L27:
        this.f41603g = true;     // Catch: Throwable -> L13
    L32:
        if (this.f41599c.remaining() <= r7.remaining()) goto L33;
        int r4 = r7.remaining();     // Catch: Throwable -> L13
        ByteBuffer r5 = this.f41599c.duplicate();     // Catch: Throwable -> L13
        r5.limit(r5.position() + r4);     // Catch: Throwable -> L13
        r7.put(r5);     // Catch: Throwable -> L13
        ByteBuffer r6 = this.f41599c;     // Catch: Throwable -> L13
        r6.position(r6.position() + r4);     // Catch: Throwable -> L13
        goto L22
    L33:
        r7.put(this.f41599c);     // Catch: Throwable -> L13
    L35:
        int r8 = r7.position() - r3;     // Catch: Throwable -> L13
        if (r8 == 0) goto L38;
    L41:
        monitor-exit(this);
        return r8;
    L38:
        if (this.f41603g == false) goto L41;
        monitor-exit(this);
        return -1;
    L44:
        throw new IOException("This StreamingAeadDecryptingChannel is in an undefined state");     // Catch: Throwable -> L13
    }

    public synchronized String toString() {
        monitor-enter(this);
        String r3 = "StreamingAeadDecryptingChannel\nsegmentNr:" + this.f41606j + "\nciphertextSegmentSize:" + this.f41608l + "\nheaderRead:" + this.f41601e + "\nendOfCiphertext:" + this.f41602f + "\nendOfPlaintext:" + this.f41603g + "\ndefinedState:" + this.f41604h + "\nHeader position:" + this.f41600d.position() + " limit:" + this.f41600d.position() + "\nciphertextSgement position:" + this.f41598b.position() + " limit:" + this.f41598b.limit() + "\nplaintextSegment position:" + this.f41599c.position() + " limit:" + this.f41599c.limit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
