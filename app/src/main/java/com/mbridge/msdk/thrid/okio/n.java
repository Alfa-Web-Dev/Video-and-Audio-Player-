package com.mbridge.msdk.thrid.okio;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
final class n implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f56918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f56919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f56920c;

    class a extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f56921a;

        a(n r3) {
            this.f56921a = r3;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            n r3 = this.f56921a;
            if (r3.f56920c == true) goto L7;
            return (int) Math.min(r3.f56918a.f56890b, 2147483647L);
        L7:
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f56921a.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            n r3 = this.f56921a;
            if (r3.f56920c == true) goto L13;
            c r4 = r3.f56918a;
            if (r4.f56890b != 0) goto L11;
            if (r3.f56919b.b(r4, 8192) != (-1)) goto L11;
            return -1;
        L11:
            return this.f56921a.f56918a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        L13:
            throw new IOException("closed");
        }

        public String toString() {
            return this.f56921a + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] r8, int r9, int r10) throws IOException {
            if (this.f56921a.f56920c == true) goto L13;
            u.a(r8.length, r9, r10);
            n r3 = this.f56921a;
            c r4 = r3.f56918a;
            if (r4.f56890b != 0) goto L11;
            if (r3.f56919b.b(r4, 8192) != (-1)) goto L11;
            return -1;
        L11:
            return this.f56921a.f56918a.read(r8, r9, r10);
        L13:
            throw new IOException("closed");
        }
    }

    n(s r3) {
        this.f56918a = new c();
        if (r3 == null) goto L7;
        this.f56919b = r3;
        return;
    L7:
        throw new NullPointerException("source == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.e, com.mbridge.msdk.thrid.okio.d
    public c a() {
        return this.f56918a;
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c r6, long r7) throws IOException {
        if (r6 == null) goto L19;
        if (r7 < 0) goto L17;
        if (this.f56920c == true) goto L15;
        c r3 = this.f56918a;
        if (r3.f56890b != 0) goto L13;
        if (this.f56919b.b(r3, 8192) != (-1)) goto L13;
        return -1;
    L13:
        return this.f56918a.b(r6, Math.min(r7, this.f56918a.f56890b));
    L15:
        throw new IllegalStateException("closed");
    L17:
        throw new IllegalArgumentException("byteCount < 0: " + r7);
    L19:
        throw new IllegalArgumentException("sink == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte[] c(long r3) throws IOException {
        e(r3);
        return this.f56918a.c(r3);
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f56920c == false) goto L5;
        return;
    L5:
        this.f56920c = true;
        this.f56919b.close();
        this.f56918a.k();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String d(long r14) throws IOException {
        if (r14 < 0) goto L27;
        if (r14 != Long.MAX_VALUE) goto L7;
        long r11 = Long.MAX_VALUE;
    L8:
        long r5 = a((byte) 10, 0, r11);
        if (r5 == (-1)) goto L13;
        return this.f56918a.h(r5);
    L13:
        if (r11 < Long.MAX_VALUE) goto L15;
    L24:
        c r3 = new c();
        c r4 = this.f56918a;
        r4.a(r3, 0, Math.min(32, r4.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f56918a.size(), r14) + " content=" + r3.o().g() + 8230);
    L15:
        if (f(r11) == false) goto L24;
        if (this.f56918a.f(r11 - 1) != 13) goto L24;
        if (f(r11 + 1) == false) goto L24;
        if (this.f56918a.f(r11) != 10) goto L24;
        return this.f56918a.h(r11);
    L7:
        r11 = r14 + 1;
        goto L8
    L27:
        throw new IllegalArgumentException("limit < 0: " + r14);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void e(long r3) throws IOException {
        if (f(r3) == false) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public boolean f() throws IOException {
        if (this.f56920c == true) goto L13;
        if (this.f56918a.f() == true) goto L7;
        return false;
    L7:
        if (this.f56919b.b(this.f56918a, 8192) != (-1)) goto L14;
        return true;
    L14:
        return false;
    L13:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short g() throws IOException {
        e(2);
        return this.f56918a.g();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public long i() throws IOException {
        e(1);
        int r3 = 0;
    L3:
        int r4 = r3 + 1;
        if (f(r4) == false) goto L24;
        byte r5 = this.f56918a.f(r3);
        if (r5 < 48) goto L10;
        if (r5 > 57) goto L10;
    L18:
        r3 = r4;
    L10:
        if (r5 < 97) goto L14;
        if (r5 <= 102) goto L18;
    L14:
        if (r5 < 65) goto L19;
        if (r5 <= 70) goto L18;
    L19:
        if (r3 != 0) goto L24;
        throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", new Object[]{Byte.valueOf(r5)}));
    L24:
        return this.f56918a.i();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f56920c;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public InputStream j() {
        return new a(this);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer r6) throws IOException {
        c r3 = this.f56918a;
        if (r3.f56890b != 0) goto L9;
        if (this.f56919b.b(r3, 8192) != (-1)) goto L9;
        return -1;
    L9:
        return this.f56918a.read(r6);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte readByte() throws IOException {
        e(1);
        return this.f56918a.readByte();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void readFully(byte[] r8) throws IOException {
        e(r8.length);     // Catch: EOFException -> L5
        this.f56918a.readFully(r8);
        return;
    L5:
        e = move-exception;
        int r3 = 0;
    L7:
        c r4 = this.f56918a;
        long r5 = r4.f56890b;
        if (r5 <= 0) goto L14;
        int r6 = r4.read(r8, r3, (int) r5);
        if (r6 == (-1)) goto L13;
        r3 = r3 + r6;
        goto L7
    L13:
        throw new AssertionError();
    L14:
        throw e;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int readInt() throws IOException {
        e(4);
        return this.f56918a.readInt();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short readShort() throws IOException {
        e(2);
        return this.f56918a.readShort();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void skip(long r6) throws IOException {
        if (this.f56920c == true) goto L16;
    L5:
        if (r6 <= 0) goto L14;
        c r3 = this.f56918a;
        if (r3.f56890b != 0) goto L13;
        if (this.f56919b.b(r3, 8192) != (-1)) goto L13;
        throw new EOFException();
    L13:
        long r4 = Math.min(r6, this.f56918a.size());
        this.f56918a.skip(r4);
        r6 = r6 - r4;
        goto L5
    L14:
        return;
    L16:
        throw new IllegalStateException("closed");
    }

    public String toString() {
        return "buffer(" + this.f56919b + ")";
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String a(Charset r3) throws IOException {
        if (r3 == null) goto L6;
        this.f56918a.a(this.f56919b);
        return this.f56918a.a(r3);
    L6:
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int e() throws IOException {
        e(4);
        return this.f56918a.e();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String c() throws IOException {
        return d(Long.MAX_VALUE);
    }

    public boolean f(long r5) throws IOException {
        if (r5 < 0) goto L17;
        if (this.f56920c == true) goto L15;
    L6:
        c r3 = this.f56918a;
        if (r3.f56890b >= r5) goto L12;
        if (this.f56919b.b(r3, 8192) != (-1)) goto L6;
        return false;
    L12:
        return true;
    L15:
        throw new IllegalStateException("closed");
    L17:
        throw new IllegalArgumentException("byteCount < 0: " + r5);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public long a(byte r7) throws IOException {
        return a(r7, 0, Long.MAX_VALUE);
    }

    public long a(byte r10, long r11, long r13) throws IOException {
        if (this.f56920c == true) goto L24;
        if (r11 < 0) goto L22;
        if (r13 < r11) goto L22;
        long r3 = r11;
    L10:
        if (r3 >= r13) goto L20;
        byte r4 = r10;
        long r5 = r13;
        long r12 = this.f56918a.a(r4, r3, r5);
        if (r12 != (-1)) goto L13;
        c r14 = this.f56918a;
        long r15 = r14.f56890b;
        if (r15 >= r5) goto L20;
        if (this.f56919b.b(r14, 8192) == (-1)) goto L20;
        r3 = Math.max(r3, r15);
        r10 = r4;
        r13 = r5;
        goto L10
    L13:
        return r12;
    L20:
        return -1;
    L22:
        throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", new Object[]{Long.valueOf(r11), Long.valueOf(r13)}));
    L24:
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public f b(long r3) throws IOException {
        e(r3);
        return this.f56918a.b(r3);
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return this.f56919b.b();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public boolean a(long r7, f r9) throws IOException {
        return a(r7, r9, 0, r9.j());
    }

    public boolean a(long r7, f r9, int r10, int r11) throws IOException {
        if (this.f56920c == true) goto L24;
        if (r7 < 0) goto L22;
        if (r10 < 0) goto L22;
        if (r11 < 0) goto L22;
        if ((r9.j() - r10) < r11) goto L22;
        int r3 = 0;
    L12:
        if (r3 >= r11) goto L20;
        long r4 = ((long) r3) + r7;
        if (f(1 + r4) == false) goto L15;
        if (this.f56918a.f(r4) != r9.a(r10 + r3)) goto L18;
        r3 = r3 + 1;
        goto L12
    L18:
        return false;
    L15:
        return false;
    L20:
        return true;
    L22:
        return false;
    L24:
        throw new IllegalStateException("closed");
    }
}
