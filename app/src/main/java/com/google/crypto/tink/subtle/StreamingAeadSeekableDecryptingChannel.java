package com.google.crypto.tink.subtle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class StreamingAeadSeekableDecryptingChannel implements SeekableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SeekableByteChannel f41633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteBuffer f41634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f41635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteBuffer f41636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f41637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f41638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f41639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f41640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final StreamSegmentDecrypter f41641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f41642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f41643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f41644l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f41645m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f41646n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f41647o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f41648p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f41649q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f41650r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f41651s;

    public StreamingAeadSeekableDecryptingChannel(NonceBasedStreamingAead r9, SeekableByteChannel r10, byte[] r11) {
        this.f41641i = r9.i();
        this.f41633a = r10;
        this.f41636d = ByteBuffer.allocate(r9.g());
        int r3 = r9.f();
        this.f41649q = r3;
        this.f41634b = ByteBuffer.allocate(r3);
        int r4 = r9.h();
        this.f41648p = r4;
        this.f41635c = ByteBuffer.allocate(r4 + 16);
        this.f41642j = 0;
        this.f41644l = false;
        this.f41646n = -1;
        this.f41645m = false;
        long r5 = r10.size();
        this.f41637e = r5;
        this.f41640h = Arrays.copyOf(r11, r11.length);
        this.f41647o = r10.isOpen();
        int r12 = (int) (r5 / ((long) r3));
        int r13 = (int) (r5 % ((long) r3));
        int r6 = r9.e();
        if (r13 <= 0) goto L9;
        this.f41638f = r12 + 1;
        if (r13 < r6) goto L8;
        this.f41639g = r13;
    L10:
        int r14 = r9.d();
        this.f41650r = r14;
        int r15 = r14 - r9.g();
        this.f41651s = r15;
        if (r15 < 0) goto L19;
        long r7 = (((long) this.f41638f) * ((long) r6)) + ((long) r14);
        if (r7 > r5) goto L17;
        this.f41643k = r5 - r7;
        return;
    L17:
        throw new IOException("Ciphertext is too short");
    L19:
        throw new IOException("Invalid ciphertext offset or header length");
    L8:
        throw new IOException("Invalid ciphertext size");
    L9:
        this.f41638f = r12;
        this.f41639g = r3;
        goto L10
    }

    private int g(long r3) {
        return (int) ((r3 + ((long) this.f41650r)) / ((long) this.f41648p));
    }

    private boolean h() {
        if (this.f41642j >= this.f41643k) goto L5;
        return false;
    L5:
        if (this.f41645m == true) goto L7;
        return false;
    L7:
        if (this.f41646n == (this.f41638f - 1)) goto L9;
        return false;
    L9:
        if (this.f41635c.remaining() != 0) goto L15;
        return true;
    L15:
        return false;
    }

    private boolean j(int r9) {
        if (r9 < 0) goto L42;
        int r3 = this.f41638f;
        if (r9 >= r3) goto L42;
        if (r9 != (r3 - 1)) goto L8;
        boolean r4 = true;
    L10:
        if (r9 == this.f41646n) goto L12;
        int r5 = this.f41649q;
        long r6 = ((long) r9) * ((long) r5);
        if (r4 == false) goto L17;
        r5 = this.f41639g;
    L17:
        if (r9 != 0) goto L19;
        int r7 = this.f41650r;
        r5 = r5 - r7;
        r6 = r7;
    L19:
        this.f41633a.position(r6);
        this.f41634b.clear();
        this.f41634b.limit(r5);
        this.f41646n = r9;
        this.f41645m = false;
    L21:
        if (this.f41634b.remaining() <= 0) goto L32;
        int r8 = this.f41634b.remaining();
        int r10 = this.f41633a.read(this.f41634b);
        if (r10 == (-1)) goto L30;
        if (r10 == (r8 - this.f41634b.remaining())) goto L32;
        throw new IOException("Unexpected return value from ciphertextChannel.read(ciphertextSegment). remainingDataBeforeRead = " + r8 + ", ciphertextSegment.remaining() = " + this.f41634b.remaining() + ", but read returned " + r10);
    L30:
        throw new IOException("Unexpected end-of-stream: ciphertextChannel.read(ciphertextSegment) returned -1");
    L32:
        if (this.f41634b.remaining() <= 0) goto L34;
        return false;
    L34:
        this.f41634b.flip();
        this.f41635c.clear();
        this.f41641i.b(this.f41634b, r9, r4, this.f41635c);     // Catch: GeneralSecurityException -> L38
        this.f41635c.flip();
        this.f41645m = true;
        return true;
    L38:
        e = move-exception;
        this.f41646n = -1;
        throw new IOException("Failed to decrypt", e);
    L12:
        if (this.f41645m == false) goto L21;
        return true;
    L8:
        r4 = false;
    L42:
        throw new IOException("Invalid position");
    }

    private boolean k() {
        this.f41633a.position(this.f41636d.position() + this.f41651s);
        int r3 = this.f41636d.remaining();
        int r4 = this.f41633a.read(this.f41636d);
        if (r4 == (-1)) goto L19;
        if (r4 != (r3 - this.f41636d.remaining())) goto L17;
        if (this.f41636d.remaining() <= 0) goto L10;
        return false;
    L10:
        this.f41636d.flip();
        this.f41641i.a(this.f41636d, this.f41640h);     // Catch: GeneralSecurityException -> L13
        this.f41644l = true;     // Catch: GeneralSecurityException -> L13
        return true;
    L13:
        e = move-exception;
        throw new IOException(e);
    L17:
        throw new IOException("Unexpected return value from ciphertextChannel.read(header). headerSize = " + r3 + ", header.remaining() = " + this.f41636d.remaining() + ", but read returned " + r4);
    L19:
        throw new IOException("Unexpected end-of-stream: ciphertextChannel.read(header) returned -1");
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        this.f41633a.close();     // Catch: Throwable -> L6
        this.f41647o = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        monitor-enter(this);
        boolean r3 = this.f41647o;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized long position() {
        monitor-enter(this);
        long r3 = this.f41642j;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer r7) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.f41647o == false) goto L46;
        if (this.f41644l == false) goto L8;
    L14:
        int r3 = r7.position();     // Catch: Throwable -> L12
    L16:
        if (r7.remaining() <= 0) goto L30;
        long r4 = this.f41642j;     // Catch: Throwable -> L12
        if (r4 >= this.f41643k) goto L30;
        int r5 = g(r4);     // Catch: Throwable -> L12
        if (r5 != 0) goto L23;
        long r6 = this.f41642j;     // Catch: Throwable -> L12
    L22:
        int r8 = (int) r6;     // Catch: Throwable -> L12
        if (j(r5) == false) goto L30;
        this.f41635c.position(r8);     // Catch: Throwable -> L12
        if (this.f41635c.remaining() <= r7.remaining()) goto L28;
        int r9 = r7.remaining();     // Catch: Throwable -> L12
        ByteBuffer r10 = this.f41635c.duplicate();     // Catch: Throwable -> L12
        r10.limit(r10.position() + r9);     // Catch: Throwable -> L12
        r7.put(r10);     // Catch: Throwable -> L12
        this.f41642j += (long) r9;     // Catch: Throwable -> L12
        ByteBuffer r11 = this.f41635c;     // Catch: Throwable -> L12
        r11.position(r11.position() + r9);     // Catch: Throwable -> L12
        goto L16
    L28:
        this.f41642j += (long) this.f41635c.remaining();     // Catch: Throwable -> L12
        r7.put(this.f41635c);     // Catch: Throwable -> L12
        goto L16
    L23:
        r6 = (this.f41642j + ((long) this.f41650r)) % ((long) this.f41648p);     // Catch: Throwable -> L12
    L30:
        int r12 = r7.position() - r3;     // Catch: Throwable -> L12
        if (this.f41642j >= this.f41643k) goto L33;
    L37:
        if (r12 == 0) goto L39;
    L43:
        monitor-exit(this);
        return r12;
    L39:
        if (h() == false) goto L43;
        monitor-exit(this);
        return -1;
    L33:
        if (h() == true) goto L37;
        if (j(this.f41638f - 1) == false) goto L37;
        ByteBuffer r13 = this.f41635c;     // Catch: Throwable -> L12
        r13.position(r13.limit());     // Catch: Throwable -> L12
        goto L37
    L8:
        if (k() == true) goto L14;
        monitor-exit(this);
        return 0;
    L46:
        throw new ClosedChannelException();     // Catch: Throwable -> L12
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long size() {
        return this.f41643k;
    }

    public synchronized String toString() {
        monitor-enter(this);
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L6
        String r4 = "position:" + this.f41633a.position();     // Catch: Throwable -> L6 IOException -> L8
    L9:
        r3.append("StreamingAeadSeekableDecryptingChannel");     // Catch: Throwable -> L6
        r3.append("\nciphertextChannel");     // Catch: Throwable -> L6
        r3.append(r4);     // Catch: Throwable -> L6
        r3.append("\nciphertextChannelSize:");     // Catch: Throwable -> L6
        r3.append(this.f41637e);     // Catch: Throwable -> L6
        r3.append("\nplaintextSize:");     // Catch: Throwable -> L6
        r3.append(this.f41643k);     // Catch: Throwable -> L6
        r3.append("\nciphertextSegmentSize:");     // Catch: Throwable -> L6
        r3.append(this.f41649q);     // Catch: Throwable -> L6
        r3.append("\nnumberOfSegments:");     // Catch: Throwable -> L6
        r3.append(this.f41638f);     // Catch: Throwable -> L6
        r3.append("\nheaderRead:");     // Catch: Throwable -> L6
        r3.append(this.f41644l);     // Catch: Throwable -> L6
        r3.append("\nplaintextPosition:");     // Catch: Throwable -> L6
        r3.append(this.f41642j);     // Catch: Throwable -> L6
        r3.append("\nHeader");     // Catch: Throwable -> L6
        r3.append(" position:");     // Catch: Throwable -> L6
        r3.append(this.f41636d.position());     // Catch: Throwable -> L6
        r3.append(" limit:");     // Catch: Throwable -> L6
        r3.append(this.f41636d.limit());     // Catch: Throwable -> L6
        r3.append("\ncurrentSegmentNr:");     // Catch: Throwable -> L6
        r3.append(this.f41646n);     // Catch: Throwable -> L6
        r3.append("\nciphertextSgement");     // Catch: Throwable -> L6
        r3.append(" position:");     // Catch: Throwable -> L6
        r3.append(this.f41634b.position());     // Catch: Throwable -> L6
        r3.append(" limit:");     // Catch: Throwable -> L6
        r3.append(this.f41634b.limit());     // Catch: Throwable -> L6
        r3.append("\nisCurrentSegmentDecrypted:");     // Catch: Throwable -> L6
        r3.append(this.f41645m);     // Catch: Throwable -> L6
        r3.append("\nplaintextSegment");     // Catch: Throwable -> L6
        r3.append(" position:");     // Catch: Throwable -> L6
        r3.append(this.f41635c.position());     // Catch: Throwable -> L6
        r3.append(" limit:");     // Catch: Throwable -> L6
        r3.append(this.f41635c.limit());     // Catch: Throwable -> L6
        String r5 = r3.toString();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L8:
        r4 = "position: n/a";
    L6:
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
    public synchronized SeekableByteChannel position(long r3) {
        monitor-enter(this);
        this.f41642j = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return this;
    L6:
        th = move-exception;
        throw th;
    }
}
