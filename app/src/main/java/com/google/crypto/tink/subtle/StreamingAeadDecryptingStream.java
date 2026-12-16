package com.google.crypto.tink.subtle;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class StreamingAeadDecryptingStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f41610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteBuffer f41611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f41612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f41613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f41614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f41615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f41616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f41617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f41618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final StreamSegmentDecrypter f41619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f41620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f41621l;

    public StreamingAeadDecryptingStream(NonceBasedStreamingAead r3, InputStream r4, byte[] r5) {
        super(r4);
        this.f41619j = r3.i();
        this.f41612c = r3.g();
        this.f41617h = Arrays.copyOf(r5, r5.length);
        int r6 = r3.f();
        this.f41620k = r6;
        ByteBuffer r7 = ByteBuffer.allocate(r6 + 1);
        this.f41610a = r7;
        l(r7).limit(0);
        this.f41621l = r6 - r3.d();
        ByteBuffer r8 = ByteBuffer.allocate(r3.h() + 16);
        this.f41611b = r8;
        l(r8).limit(0);
        this.f41613d = false;
        this.f41614e = false;
        this.f41615f = false;
        this.f41618i = 0;
        this.f41616g = false;
    }

    private void d() {
    L3:
        if (this.f41614e == true) goto L18;
        if (this.f41610a.remaining() <= 0) goto L18;
        int r3 = ((FilterInputStream) this).in.read(this.f41610a.array(), this.f41610a.position(), this.f41610a.remaining());
        if (r3 > 0) goto L8;
        if (r3 != (-1)) goto L12;
        this.f41614e = true;
        goto L3
    L12:
        if (r3 != 0) goto L16;
        throw new IOException("Could not read bytes from the ciphertext stream");
    L16:
        throw new IOException("Unexpected return value from in.read");
    L8:
        l(this.f41610a).position(l(this.f41610a).position() + r3);
    L18:
        if (this.f41614e == true) goto L20;
        ByteBuffer r4 = this.f41610a;
        byte r5 = r4.get(l(r4).position() - 1);
        l(this.f41610a).position(l(this.f41610a).position() - 1);
    L21:
        l(this.f41610a).flip();
        l(this.f41611b).clear();
        this.f41619j.b(this.f41610a, this.f41618i, this.f41614e, this.f41611b);     // Catch: GeneralSecurityException -> L27
        this.f41618i++;
        l(this.f41611b).flip();
        l(this.f41610a).clear();
        if (this.f41614e == true) goto L40;
        l(this.f41610a).clear();
        l(this.f41610a).limit(this.f41620k + 1);
        this.f41610a.put(r5);
        return;
    L40:
        return;
    L27:
        e = move-exception;
        k();
        throw new IOException(e.getMessage() + "\n" + toString() + "\nsegmentNr:" + this.f41618i + " endOfCiphertext:" + this.f41614e, e);
    L20:
        r5 = 0;
        goto L21
    }

    private void h() {
        if (this.f41613d == true) goto L22;
        ByteBuffer r3 = ByteBuffer.allocate(this.f41612c);
    L6:
        if (r3.remaining() <= 0) goto L15;
        int r4 = ((FilterInputStream) this).in.read(r3.array(), l(r3).position(), r3.remaining());
        if (r4 < 0) goto L13;
        if (r4 == 0) goto L12;
        l(r3).position(l(r3).position() + r4);
        goto L6
    L12:
        throw new IOException("Could not read bytes from the ciphertext stream");
    L13:
        k();
        throw new IOException("Ciphertext is too short");
    L15:
        l(r3).flip();
        this.f41619j.a(r3, this.f41617h);     // Catch: GeneralSecurityException -> L19
        this.f41613d = true;
        return;
    L19:
        e = move-exception;
        throw new IOException(e);
    L22:
        k();
        throw new IOException("Decryption failed.");
    }

    private void k() {
        this.f41616g = true;
        l(this.f41611b).limit(0);
    }

    private static Buffer l(ByteBuffer r3) {
        return r3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        monitor-enter(this);
        int r3 = this.f41611b.remaining();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        super.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int r3) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        byte[] r3 = new byte[1];
        int r4 = read(r3, 0, 1);
        if (r4 != 1) goto L7;
        return r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L7:
        if (r4 != (-1)) goto L10;
        return r4;
    L10:
        throw new IOException("Reading failed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r9) {
        long r3 = this.f41620k;
        if (r9 > 0) goto L5;
        return 0;
    L5:
        int r4 = (int) Math.min(r3, r9);
        byte[] r5 = new byte[r4];
        long r6 = r9;
    L7:
        if (r6 <= 0) goto L13;
        int r7 = read(r5, 0, (int) Math.min(r4, r6));
        if (r7 <= 0) goto L13;
        r6 = r6 - ((long) r7);
    L13:
        return r9 - r6;
    }

    public synchronized String toString() {
        monitor-enter(this);
        String r3 = "StreamingAeadDecryptingStream\nsegmentNr:" + this.f41618i + "\nciphertextSegmentSize:" + this.f41620k + "\nheaderRead:" + this.f41613d + "\nendOfCiphertext:" + this.f41614e + "\nendOfPlaintext:" + this.f41615f + "\ndecryptionErrorOccured:" + this.f41616g + "\nciphertextSgement position:" + this.f41610a.position() + " limit:" + this.f41610a.limit() + "\nplaintextSegment position:" + this.f41611b.position() + " limit:" + this.f41611b.limit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3) {
        return read(r3, 0, r3.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] r7, int r8, int r9) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f41616g == true) goto L32;
        if (this.f41613d == true) goto L12;
        h();     // Catch: Throwable -> L8
        l(this.f41610a).clear();     // Catch: Throwable -> L8
        l(this.f41610a).limit(this.f41621l + 1);     // Catch: Throwable -> L8
    L12:
        if (this.f41615f == false) goto L15;
        monitor-exit(this);
        return -1;
    L15:
        int r3 = 0;
    L16:
        if (r3 >= r9) goto L24;
        if (this.f41611b.remaining() != 0) goto L23;
        if (this.f41614e == true) goto L21;
        d();     // Catch: Throwable -> L8
        goto L23
    L21:
        this.f41615f = true;     // Catch: Throwable -> L8
    L23:
        int r4 = Math.min(this.f41611b.remaining(), r9 - r3);     // Catch: Throwable -> L8
        this.f41611b.get(r7, r3 + r8, r4);     // Catch: Throwable -> L8
        r3 = r3 + r4;     // Catch: Throwable -> L8
    L24:
        if (r3 == 0) goto L26;
    L29:
        monitor-exit(this);
        return r3;
    L26:
        if (this.f41615f == false) goto L29;
        monitor-exit(this);
        return -1;
    L32:
        throw new IOException("Decryption failed.");     // Catch: Throwable -> L8
    }
}
