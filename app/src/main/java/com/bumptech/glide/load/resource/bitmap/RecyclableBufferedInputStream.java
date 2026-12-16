package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f25207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayPool f25212f;

    static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        InvalidMarkException(String r3) {
            super(r3);
        }
    }

    public RecyclableBufferedInputStream(InputStream r3, ArrayPool r4) {
        this(r3, r4, 65536);
    }

    private int a(InputStream r6, byte[] r7) {
        int r3 = this.f25210d;
        if (r3 == (-1)) goto L25;
        int r4 = this.f25211e - r3;
        int r5 = this.f25209c;
        if (r4 >= r5) goto L25;
        if (r3 == 0) goto L9;
    L17:
        if (r3 <= 0) goto L19;
        System.arraycopy(r7, r3, r7, 0, r7.length - r3);
    L19:
        int r8 = this.f25211e - this.f25210d;
        this.f25211e = r8;
        this.f25210d = 0;
        this.f25208b = 0;
        int r9 = r6.read(r7, r8, r7.length - r8);
        int r10 = this.f25211e;
        if (r9 <= 0) goto L23;
        r10 = r10 + r9;
    L23:
        this.f25208b = r10;
        return r9;
    L9:
        if (r5 <= r7.length) goto L17;
        if (this.f25208b != r7.length) goto L17;
        int r11 = r7.length * 2;
        if (r11 > r5) goto L16;
        r5 = r11;
    L16:
        byte[] r12 = (byte[]) this.f25212f.c(r5, byte[].class);
        System.arraycopy(r7, 0, r12, 0, r7.length);
        this.f25207a = r12;
        this.f25212f.put(r7);
        r7 = r12;
    L25:
        int r13 = r6.read(r7);
        if (r13 <= 0) goto L28;
        this.f25210d = -1;
        this.f25211e = 0;
        this.f25208b = r13;
    L28:
        return r13;
    }

    private static IOException h() {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        monitor-enter(this);
        InputStream r3 = ((FilterInputStream) this).in;     // Catch: Throwable -> L10
        if (this.f25207a == null) goto L13;
        if (r3 == null) goto L13;
        int r4 = (this.f25208b - this.f25211e) + r3.available();
        monitor-exit(this);
        return r4;
    L13:
        throw h();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f25207a == null) goto L5;
        this.f25212f.put(this.f25207a);
        this.f25207a = null;
    L5:
        InputStream r3 = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (r3 == null) goto L9;
        r3.close();
        return;
    }

    public synchronized void d() {
        monitor-enter(this);
        this.f25209c = this.f25207a.length;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int r3) {
        monitor-enter(this);
        this.f25209c = Math.max(this.f25209c, r3);     // Catch: Throwable -> L6
        this.f25210d = this.f25211e;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        monitor-enter(this);
        byte[] r3 = this.f25207a;     // Catch: Throwable -> L12
        InputStream r4 = ((FilterInputStream) this).in;     // Catch: Throwable -> L12
        if (r3 == null) goto L30;
        if (r4 == null) goto L30;
        if (this.f25211e < this.f25208b) goto L15;
        if (a(r4, r3) != (-1)) goto L15;
        monitor-exit(this);
        return -1;
    L15:
        if (r3 == this.f25207a) goto L21;
        r3 = this.f25207a;     // Catch: Throwable -> L12
        if (r3 != null) goto L21;
        throw h();     // Catch: Throwable -> L12
    L21:
        int r5 = this.f25208b;     // Catch: Throwable -> L12
        int r6 = this.f25211e;     // Catch: Throwable -> L12
        if ((r5 - r6) <= 0) goto L27;
        this.f25211e = r6 + 1;     // Catch: Throwable -> L12
        int r7 = r3[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        monitor-exit(this);
        return r7;
    L27:
        monitor-exit(this);
        return -1;
    L30:
        throw h();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized void release() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f25207a == null) goto L9;
        this.f25212f.put(this.f25207a);     // Catch: Throwable -> L7
        this.f25207a = null;     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f25207a == null) goto L15;
        int r3 = this.f25210d;     // Catch: Throwable -> L10
        if ((-1) == r3) goto L13;
        this.f25211e = r3;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L13:
        throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f25211e + " markLimit: " + this.f25209c);     // Catch: Throwable -> L10
    L15:
        throw new IOException("Stream is closed");     // Catch: Throwable -> L10
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long r11) {
        monitor-enter(this);
        if (r11 >= 1) goto L49;
        monitor-exit(this);
        return 0;
    L49:
        byte[] r3 = this.f25207a;     // Catch: Throwable -> L16
        if (r3 == null) goto L46;
        InputStream r4 = ((FilterInputStream) this).in;     // Catch: Throwable -> L16
        if (r4 == null) goto L44;
        int r5 = this.f25208b;     // Catch: Throwable -> L16
        int r6 = this.f25211e;     // Catch: Throwable -> L16
        if ((r5 - r6) < r11) goto L18;
        this.f25211e = (int) (((long) r6) + r11);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r11;
    L18:
        long r7 = ((long) r5) - ((long) r6);
        this.f25211e = r5;     // Catch: Throwable -> L16
        if (this.f25210d == (-1)) goto L37;
        if (r11 > this.f25209c) goto L37;
        if (a(r4, r3) != (-1)) goto L27;
        monitor-exit(this);
        return r7;
    L27:
        int r8 = this.f25208b;     // Catch: Throwable -> L16
        int r9 = this.f25211e;     // Catch: Throwable -> L16
        if ((r8 - r9) < (r11 - r7)) goto L32;
        this.f25211e = (int) ((((long) r9) + r11) - r7);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r11;
    L32:
        long r10 = (r7 + ((long) r8)) - ((long) r9);
        this.f25211e = r8;     // Catch: Throwable -> L16
        monitor-exit(this);
        return r10;
    L37:
        long r12 = r4.skip(r11 - r7);     // Catch: Throwable -> L16
        if (r12 <= 0) goto L40;
        this.f25210d = -1;     // Catch: Throwable -> L16
    L40:
        long r13 = r7 + r12;
        monitor-exit(this);
        return r13;
    L44:
        throw h();     // Catch: Throwable -> L16
    L46:
        throw h();     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    RecyclableBufferedInputStream(InputStream r3, ArrayPool r4, int r5) {
        super(r3);
        this.f25210d = -1;
        this.f25212f = r4;
        this.f25207a = (byte[]) r4.c(r5, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] r7, int r8, int r9) {
        monitor-enter(this);
        byte[] r3 = this.f25207a;     // Catch: Throwable -> L23
        if (r3 == null) goto L71;
        if (r9 != 0) goto L9;
        monitor-exit(this);
        return 0;
    L9:
        InputStream r4 = ((FilterInputStream) this).in;     // Catch: Throwable -> L23
        if (r4 == null) goto L69;
        int r5 = this.f25211e;     // Catch: Throwable -> L23
        int r6 = this.f25208b;     // Catch: Throwable -> L23
        if (r5 < r6) goto L14;
        int r10 = r9;
    L28:
        int r11 = -1;
        if (this.f25210d != (-1)) goto L40;
        if (r10 < r3.length) goto L40;
        int r12 = r4.read(r7, r8, r10);     // Catch: Throwable -> L23
        if (r12 == (-1)) goto L34;
    L58:
        r10 = r10 - r12;
        if (r10 == 0) goto L60;
        if (r4.available() == 0) goto L64;
        r8 = r8 + r12;
        goto L28
    L64:
        int r13 = r9 - r10;
        monitor-exit(this);
        return r13;
    L60:
        monitor-exit(this);
        return r9;
    L34:
        if (r10 == r9) goto L37;
        r11 = r9 - r10;
    L37:
        monitor-exit(this);
        return r11;
    L40:
        if (a(r4, r3) == (-1)) goto L41;
        if (r3 == this.f25207a) goto L53;
        r3 = this.f25207a;     // Catch: Throwable -> L23
        if (r3 != null) goto L53;
        throw h();     // Catch: Throwable -> L23
    L53:
        int r14 = this.f25208b;     // Catch: Throwable -> L23
        int r15 = this.f25211e;     // Catch: Throwable -> L23
        if ((r14 - r15) < r10) goto L56;
        r12 = r10;
    L57:
        System.arraycopy(r3, r15, r7, r8, r12);     // Catch: Throwable -> L23
        this.f25211e += r12;     // Catch: Throwable -> L23
        goto L58
    L56:
        r12 = r14 - r15;     // Catch: Throwable -> L23
        goto L57
    L41:
        if (r10 == r9) goto L44;
        r11 = r9 - r10;
    L44:
        monitor-exit(this);
        return r11;
    L14:
        if ((r6 - r5) < r9) goto L16;
        int r16 = r9;
    L17:
        System.arraycopy(r3, r5, r7, r8, r16);     // Catch: Throwable -> L23
        this.f25211e += r16;     // Catch: Throwable -> L23
        if (r16 != r9) goto L20;
    L25:
        monitor-exit(this);
        return r16;
    L20:
        if (r4.available() == 0) goto L25;
        r8 = r8 + r16;
        r10 = r9 - r16;
        goto L28
    L16:
        r16 = r6 - r5;     // Catch: Throwable -> L23
        goto L17
    L69:
        throw h();     // Catch: Throwable -> L23
    L71:
        throw h();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }
}
