package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements e, d, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f56888c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    o f56889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f56890b;

    class a extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f56891a;

        a(c r3) {
            this.f56891a = r3;
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(this.f56891a.f56890b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c r3 = this.f56891a;
            if (r3.f56890b > 0) goto L5;
            return -1;
        L5:
            return r3.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        public String toString() {
            return this.f56891a + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] r3, int r4, int r5) {
            return this.f56891a.read(r3, r4, r5);
        }
    }

    static {
        f56888c = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    }

    public c() {
    }

    @Override // com.mbridge.msdk.thrid.okio.e, com.mbridge.msdk.thrid.okio.d
    public c a() {
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public f b(long r3) throws EOFException {
        return new f(c(r3));
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String c() throws EOFException {
        return d(Long.MAX_VALUE);
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return l();
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String d(long r11) throws EOFException {
        if (r11 < 0) goto L23;
        long r3 = Long.MAX_VALUE;
        if (r11 != Long.MAX_VALUE) goto L7;
    L6:
        long r4 = r3;
        long r5 = a((byte) 10, 0, r4);
        if (r5 == (-1)) goto L13;
        return h(r5);
    L13:
        if (r4 < size()) goto L15;
    L20:
        c r6 = new c();
        a(r6, 0, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), r11) + " content=" + r6.o().g() + 8230);
    L15:
        if (f(r4 - 1) != 13) goto L20;
        if (f(r4) != 10) goto L20;
        return h(r4);
    L7:
        r3 = r11 + 1;
        goto L6
    L23:
        throw new IllegalArgumentException("limit < 0: " + r11);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void e(long r3) throws EOFException {
        if (this.f56890b < r3) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    public boolean equals(Object r14) {
        if (this != r14) goto L6;
        return true;
    L6:
        if ((r14 instanceof c) == true) goto L8;
        return false;
    L8:
        c r15 = (c) r14;
        long r3 = this.f56890b;
        if (r3 == r15.f56890b) goto L11;
        return false;
    L11:
        long r5 = 0;
        if (r3 != 0) goto L14;
        return true;
    L14:
        o r4 = this.f56889a;
        o r16 = r15.f56889a;
        int r6 = r4.f56923b;
        int r7 = r16.f56923b;
    L16:
        if (r5 >= this.f56890b) goto L31;
        long r8 = Math.min(r4.f56924c - r6, r16.f56924c - r7);
        int r9 = 0;
    L19:
        if (r9 >= r8) goto L25;
        int r11 = r6 + 1;
        int r12 = r7 + 1;
        if (r4.f56922a[r6] != r16.f56922a[r7]) goto L22;
        r9 = r9 + 1;
        r6 = r11;
        r7 = r12;
        goto L19
    L22:
        return false;
    L25:
        if (r6 != r4.f56924c) goto L28;
        r4 = r4.f56927f;
        r6 = r4.f56923b;
    L28:
        if (r7 != r16.f56924c) goto L30;
        r16 = r16.f56927f;
        r7 = r16.f56923b;
    L30:
        r5 = r5 + r8;
        goto L16
    L31:
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public boolean f() {
        if (this.f56890b != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.mbridge.msdk.thrid.okio.d, com.mbridge.msdk.thrid.okio.r, java.io.Flushable
    public void flush() {
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short g() {
        return u.a(readShort());
    }

    String h(long r7) throws EOFException {
        if (r7 <= 0) goto L8;
        long r3 = r7 - 1;
        if (f(r3) != 13) goto L8;
        String r8 = g(r3);
        skip(2);
        return r8;
    L8:
        String r9 = g(r7);
        skip(1);
        return r9;
    }

    public int hashCode() {
        o r3 = this.f56889a;
        if (r3 != null) goto L6;
        return 0;
    L6:
        int r4 = 1;
    L7:
        int r5 = r3.f56923b;
        int r6 = r3.f56924c;
    L8:
        if (r5 >= r6) goto L10;
        r4 = (r4 * 31) + r3.f56922a[r5];
        r5 = r5 + 1;
        goto L8
    L10:
        r3 = r3.f56927f;
        if (r3 != this.f56889a) goto L7;
        return r4;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public long i() {
        if (this.f56890b == 0) goto L40;
        int r3 = 0;
        boolean r4 = false;
        long r5 = 0;
    L5:
        o r6 = this.f56889a;
        byte[] r7 = r6.f56922a;
        int r8 = r6.f56923b;
        int r9 = r6.f56924c;
    L6:
        if (r8 >= r9) goto L31;
        byte r10 = r7[r8];
        if (r10 < 48) goto L13;
        if (r10 > 57) goto L13;
        int r11 = r10 - 48;
    L23:
        if (((-1152921504606846976L) & r5) != 0) goto L26;
        r5 = (r5 << 4) | ((long) r11);
        r8 = r8 + 1;
        r3 = r3 + 1;
        goto L6
    L26:
        throw new NumberFormatException("Number too large: " + new c().i(r5).c(r10).p());
    L13:
        if (r10 < 97) goto L18;
        if (r10 > 102) goto L18;
        r11 = r10 - 87;
    L18:
        if (r10 < 65) goto L27;
        if (r10 > 70) goto L27;
        r11 = r10 - 55;
    L27:
        if (r3 == 0) goto L30;
        r4 = true;
        goto L31
    L30:
        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(r10));
    L31:
        if (r8 != r9) goto L33;
        this.f56889a = r6.b();
        p.a(r6);
    L34:
        if (r4 == true) goto L37;
        if (this.f56889a != null) goto L5;
    L37:
        this.f56890b -= (long) r3;
        return r5;
    L33:
        r6.f56923b = r8;
        goto L34
    L40:
        throw new IllegalStateException("size == 0");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public InputStream j() {
        return new a(this);
    }

    public final void k() {
        skip(this.f56890b);     // Catch: EOFException -> L4
        return;
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public c l() {
        c r3 = new c();
        if (this.f56890b != 0) goto L5;
        return r3;
    L5:
        o r4 = this.f56889a.c();
        r3.f56889a = r4;
        r4.f56928g = r4;
        r4.f56927f = r4;
        o r5 = this.f56889a.f56927f;
    L7:
        if (r5 == this.f56889a) goto L9;
        r3.f56889a.f56928g.a(r5.c());
        r5 = r5.f56927f;
        goto L7
    L9:
        r3.f56890b = this.f56890b;
        return r3;
    }

    public final long m() {
        long r3 = this.f56890b;
        if (r3 != 0) goto L5;
        return 0;
    L5:
        o r4 = this.f56889a.f56928g;
        int r5 = r4.f56924c;
        if (r5 < 8192) goto L8;
        return r3;
    L8:
        if (r4.f56926e == true) goto L10;
        return r3;
    L10:
        return r3 - ((long) (r5 - r4.f56923b));
    }

    public byte[] n() {
        return c(this.f56890b);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public f o() {
        return new f(n());
    }

    public String p() {
        return a(this.f56890b, u.f56937a);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public final f q() {
        long r3 = this.f56890b;
        if (r3 > 2147483647L) goto L7;
        return a((int) r3);
    L7:
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f56890b);
    }

    public int read(byte[] r8, int r9, int r10) {
        u.a(r8.length, r9, r10);
        o r3 = this.f56889a;
        if (r3 != null) goto L6;
        return -1;
    L6:
        int r11 = Math.min(r10, r3.f56924c - r3.f56923b);
        System.arraycopy(r3.f56922a, r3.f56923b, r8, r9, r11);
        int r12 = r3.f56923b + r11;
        r3.f56923b = r12;
        this.f56890b -= (long) r11;
        if (r12 != r3.f56924c) goto L9;
        this.f56889a = r3.b();
        p.a(r3);
    L9:
        return r11;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte readByte() {
        long r3 = this.f56890b;
        if (r3 == 0) goto L11;
        o r4 = this.f56889a;
        int r5 = r4.f56923b;
        int r6 = r4.f56924c;
        int r7 = r5 + 1;
        byte r8 = r4.f56922a[r5];
        this.f56890b = r3 - 1;
        if (r7 != r6) goto L8;
        this.f56889a = r4.b();
        p.a(r4);
        return r8;
    L8:
        r4.f56923b = r7;
        return r8;
    L11:
        throw new IllegalStateException("size == 0");
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void readFully(byte[] r4) throws EOFException {
        int r3 = 0;
    L4:
        if (r3 >= r4.length) goto L10;
        int r5 = read(r4, r3, r4.length - r3);
        if (r5 == (-1)) goto L9;
        r3 = r3 + r5;
        goto L4
    L9:
        throw new EOFException();
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int readInt() {
        long r3 = this.f56890b;
        if (r3 < 4) goto L15;
        o r4 = this.f56889a;
        int r5 = r4.f56923b;
        int r6 = r4.f56924c;
        if ((r6 - r5) < 4) goto L7;
        byte[] r7 = r4.f56922a;
        int r9 = ((r7[r5 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r7[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        int r10 = r5 + 3;
        int r11 = r9 | ((r7[r5 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int r8 = r5 + 4;
        int r12 = (r7[r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r11;
        this.f56890b = r3 - 4;
        if (r8 != r6) goto L12;
        this.f56889a = r4.b();
        p.a(r4);
        return r12;
    L12:
        r4.f56923b = r8;
        return r12;
    L7:
        return ((((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L15:
        throw new IllegalStateException("size < 4: " + this.f56890b);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public short readShort() {
        long r3 = this.f56890b;
        if (r3 < 2) goto L15;
        o r4 = this.f56889a;
        int r5 = r4.f56923b;
        int r6 = r4.f56924c;
        if ((r6 - r5) < 2) goto L7;
        byte[] r7 = r4.f56922a;
        int r9 = r5 + 1;
        int r10 = (r7[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r8 = r5 + 2;
        int r11 = (r7[r9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r10;
        this.f56890b = r3 - 2;
        if (r8 != r6) goto L11;
        this.f56889a = r4.b();
        p.a(r4);
    L13:
        return (short) r11;
    L11:
        r4.f56923b = r8;
        goto L13
    L7:
        return (short) (((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    L15:
        throw new IllegalStateException("size < 2: " + this.f56890b);
    }

    public final long size() {
        return this.f56890b;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public void skip(long r6) throws EOFException {
    L3:
        if (r6 <= 0) goto L11;
        o r3 = this.f56889a;
        if (r3 == null) goto L10;
        int r4 = (int) Math.min(r6, r3.f56924c - r3.f56923b);
        long r5 = r4;
        this.f56890b -= r5;
        r6 = r6 - r5;
        o r7 = this.f56889a;
        int r8 = r7.f56923b + r4;
        r7.f56923b = r8;
        if (r8 != r7.f56924c) goto L3;
        this.f56889a = r7.b();
        p.a(r7);
        goto L3
    L10:
        throw new EOFException();
    }

    public String toString() {
        return q().toString();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public /* bridge */ /* synthetic */ d write(byte[] r3) throws IOException {
        return a(r3);
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public /* bridge */ /* synthetic */ d writeByte(int r3) throws IOException {
        return c(r3);
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public /* bridge */ /* synthetic */ d writeInt(int r3) throws IOException {
        return d(r3);
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public /* bridge */ /* synthetic */ d writeShort(int r3) throws IOException {
        return e(r3);
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public /* bridge */ /* synthetic */ d a(long r3) throws IOException {
        return i(r3);
    }

    public c b(String r3) {
        return a(r3, 0, r3.length());
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public byte[] c(long r7) throws EOFException {
        u.a(this.f56890b, 0, r7);
        if (r7 > 2147483647L) goto L7;
        byte[] r8 = new byte[(int) r7];
        readFully(r8);
        return r8;
    L7:
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + r7);
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public int e() {
        return u.a(readInt());
    }

    public final byte f(long r7) {
        u.a(this.f56890b, r7, 1);
        long r8 = this.f56890b;
        if ((r8 - r7) <= r7) goto L10;
        o r3 = this.f56889a;
        long r9 = r7;
    L5:
        int r4 = r3.f56924c;
        int r5 = r3.f56923b;
        long r6 = r4 - r5;
        if (r9 < r6) goto L8;
        r9 = r9 - r6;
        r3 = r3.f56927f;
        goto L5
    L8:
        return r3.f56922a[r5 + ((int) r9)];
    L10:
        long r10 = r7 - r8;
        o r11 = this.f56889a.f56928g;
    L11:
        int r12 = r11.f56924c;
        int r13 = r11.f56923b;
        r10 = r10 + ((long) (r12 - r13));
        if (r10 >= 0) goto L14;
        r11 = r11.f56928g;
        goto L11
    L14:
        return r11.f56922a[r13 + ((int) r10)];
    }

    public String g(long r3) throws EOFException {
        return a(r3, u.f56937a);
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public /* bridge */ /* synthetic */ d write(byte[] r3, int r4, int r5) throws IOException {
        return a(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public /* bridge */ /* synthetic */ d a(String r3) throws IOException {
        return b(r3);
    }

    o b(int r4) {
        if (r4 < 1) goto L19;
        if (r4 > 8192) goto L19;
        o r3 = this.f56889a;
        if (r3 != null) goto L10;
        o r5 = p.a();
        this.f56889a = r5;
        r5.f56928g = r5;
        r5.f56927f = r5;
        return r5;
    L10:
        o r6 = r3.f56928g;
        if ((r6.f56924c + r4) > 8192) goto L17;
        if (r6.f56926e == false) goto L17;
        return r6;
    L17:
        return r6.a(p.a());
    L19:
        throw new IllegalArgumentException();
    }

    public c e(int r7) {
        o r3 = b(2);
        byte[] r4 = r3.f56922a;
        int r5 = r3.f56924c;
        r4[r5] = (byte) ((r7 >>> 8) & 255);
        r4[r5 + 1] = (byte) (r7 & 255);
        r3.f56924c = r5 + 2;
        this.f56890b += 2;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer r7) throws IOException {
        if (r7 == null) goto L9;
        int r3 = r7.remaining();
        int r4 = r3;
    L4:
        if (r4 <= 0) goto L6;
        o r5 = b(1);
        int r6 = Math.min(r4, 8192 - r5.f56924c);
        r7.get(r5.f56922a, r5.f56924c, r6);
        r4 = r4 - r6;
        r5.f56924c += r6;
        goto L4
    L6:
        this.f56890b += (long) r3;
        return r3;
    L9:
        throw new IllegalArgumentException("source == null");
    }

    public final c a(c r7, long r8, long r10) {
        if (r7 == null) goto L20;
        long r3 = r8;
        u.a(this.f56890b, r3, r10);
        if (r10 == 0) goto L18;
        r7.f56890b += r10;
        o r11 = this.f56889a;
    L7:
        long r4 = r11.f56924c - r11.f56923b;
        if (r3 < r4) goto L10;
        r3 = r3 - r4;
        r11 = r11.f56927f;
        goto L7
    L10:
        o r5 = r11;
        long r12 = r10;
    L12:
        if (r12 <= 0) goto L18;
        o r6 = r5.c();
        int r9 = (int) (((long) r6.f56923b) + r3);
        r6.f56923b = r9;
        r6.f56924c = Math.min(r9 + ((int) r12), r6.f56924c);
        o r13 = r7.f56889a;
        if (r13 != null) goto L16;
        r6.f56928g = r6;
        r6.f56927f = r6;
        r7.f56889a = r6;
    L17:
        r12 = r12 - ((long) (r6.f56924c - r6.f56923b));
        r5 = r5.f56927f;
        r3 = 0;
        goto L12
    L16:
        r13.f56928g.a(r6);
    L18:
        return this;
    L20:
        throw new IllegalArgumentException("out == null");
    }

    public c c(int r5) {
        o r3 = b(1);
        byte[] r4 = r3.f56922a;
        int r6 = r3.f56924c;
        r3.f56924c = r6 + 1;
        r4[r6] = (byte) r5;
        this.f56890b++;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c r5, long r6) {
        if (r5 == null) goto L17;
        if (r6 < 0) goto L15;
        long r3 = this.f56890b;
        if (r3 != 0) goto L10;
        return -1;
    L10:
        if (r6 <= r3) goto L12;
        r6 = r3;
    L12:
        r5.a(this, r6);
        return r6;
    L15:
        throw new IllegalArgumentException("byteCount < 0: " + r6);
    L17:
        throw new IllegalArgumentException("sink == null");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer r7) throws IOException {
        o r3 = this.f56889a;
        if (r3 != null) goto L6;
        return -1;
    L6:
        int r4 = Math.min(r7.remaining(), r3.f56924c - r3.f56923b);
        r7.put(r3.f56922a, r3.f56923b, r4);
        int r8 = r3.f56923b + r4;
        r3.f56923b = r8;
        this.f56890b -= (long) r4;
        if (r8 != r3.f56924c) goto L9;
        this.f56889a = r3.b();
        p.a(r3);
    L9:
        return r4;
    }

    public c d(int r8) {
        o r3 = b(4);
        byte[] r4 = r3.f56922a;
        int r5 = r3.f56924c;
        r4[r5] = (byte) ((r8 >>> 24) & 255);
        r4[r5 + 1] = (byte) ((r8 >>> 16) & 255);
        r4[r5 + 2] = (byte) ((r8 >>> 8) & 255);
        r4[r5 + 3] = (byte) (r8 & 255);
        r3.f56924c = r5 + 4;
        this.f56890b += 4;
        return this;
    }

    public c f(int r4) {
        if (r4 >= 128) goto L7;
        c(r4);
        return this;
    L7:
        if (r4 >= 2048) goto L11;
        c((r4 >> 6) | 192);
        c((r4 & 63) | 128);
        return this;
    L11:
        if (r4 >= 65536) goto L21;
        if (r4 >= 55296) goto L15;
    L18:
        c((r4 >> 12) | 224);
        c(((r4 >> 6) & 63) | 128);
        c((r4 & 63) | 128);
        return this;
    L15:
        if (r4 > 57343) goto L18;
        c(63);
        return this;
    L21:
        if (r4 > 1114111) goto L25;
        c((r4 >> 18) | 240);
        c(((r4 >> 12) & 63) | 128);
        c(((r4 >> 6) & 63) | 128);
        c((r4 & 63) | 128);
        return this;
    L25:
        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(r4));
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return t.f56933d;
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public String a(Charset r3) {
        return a(this.f56890b, r3);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public c i(long r10) {
        if (r10 == 0) goto L5;
        int r3 = (Long.numberOfTrailingZeros(Long.highestOneBit(r10)) / 4) + 1;
        o r4 = b(r3);
        byte[] r5 = r4.f56922a;
        int r6 = r4.f56924c;
        int r7 = (r6 + r3) - 1;
    L7:
        if (r7 < r6) goto L9;
        r5[r7] = f56888c[(int) (15 & r10)];
        r10 = r10 >>> 4;
        r7 = r7 - 1;
        goto L7
    L9:
        r4.f56924c += r3;
        this.f56890b += (long) r3;
        return this;
    L5:
        return c(48);
    }

    public String a(long r7, Charset r9) throws EOFException {
        u.a(this.f56890b, 0, r7);
        if (r9 == null) goto L21;
        if (r7 > 2147483647L) goto L19;
        if (r7 != 0) goto L10;
        return "";
    L10:
        o r8 = this.f56889a;
        int r10 = r8.f56923b;
        if ((((long) r10) + r7) > r8.f56924c) goto L13;
        String r3 = new String(r8.f56922a, r10, (int) r7, r9);
        int r11 = (int) (((long) r8.f56923b) + r7);
        r8.f56923b = r11;
        this.f56890b -= r7;
        if (r11 != r8.f56924c) goto L17;
        this.f56889a = r8.b();
        p.a(r8);
    L17:
        return r3;
    L13:
        return new String(c(r7), r9);
    L19:
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + r7);
    L21:
        throw new IllegalArgumentException("charset == null");
    }

    public c a(f r3) {
        if (r3 == null) goto L6;
        r3.a(this);
        return this;
    L6:
        throw new IllegalArgumentException("byteString == null");
    }

    public c a(String r8, int r9, int r10) {
        if (r8 == null) goto L48;
        if (r9 < 0) goto L46;
        if (r10 < r9) goto L44;
        if (r10 > r8.length()) goto L42;
    L7:
        if (r9 >= r10) goto L40;
        char r3 = r8.charAt(r9);
        if (r3 < 128) goto L10;
        if (r3 < 2048) goto L20;
        if (r3 < 55296) goto L39;
        if (r3 > 57343) goto L39;
        int r4 = r9 + 1;
        if (r4 >= r10) goto L30;
        char r5 = r8.charAt(r4);
    L32:
        if (r3 > 56319) goto L38;
        if (r5 < 56320) goto L38;
        if (r5 > 57343) goto L38;
        int r6 = (((r3 & 10239) << 10) | (9215 & r5)) + 65536;
        c((r6 >> 18) | 240);
        c(((r6 >> 12) & 63) | 128);
        c(((r6 >> 6) & 63) | 128);
        c((r6 & 63) | 128);
        r9 = r9 + 2;
    L38:
        c(63);
        r9 = r4;
        goto L7
    L30:
        r5 = 0;
    L39:
        c((r3 >> '\f') | 224);
        c(((r3 >> 6) & 63) | 128);
        c((r3 & '?') | 128);
    L21:
        r9 = r9 + 1;
        goto L7
    L20:
        c((r3 >> 6) | 192);
        c((r3 & '?') | 128);
        goto L21
    L10:
        o r7 = b(1);
        byte[] r11 = r7.f56922a;
        int r12 = r7.f56924c - r9;
        int r13 = Math.min(r10, 8192 - r12);
        int r14 = r9 + 1;
        r11[r9 + r12] = (byte) r3;
    L11:
        r9 = r14;
        if (r9 >= r13) goto L17;
        char r15 = r8.charAt(r9);
        if (r15 >= 128) goto L17;
        r14 = r9 + 1;
        r11[r9 + r12] = (byte) r15;
    L17:
        int r16 = r7.f56924c;
        int r17 = (r12 + r9) - r16;
        r7.f56924c = r16 + r17;
        this.f56890b += (long) r17;
        goto L7
    L40:
        return this;
    L42:
        throw new IllegalArgumentException("endIndex > string.length: " + r10 + " > " + r8.length());
    L44:
        throw new IllegalArgumentException("endIndex < beginIndex: " + r10 + " < " + r9);
    L46:
        throw new IllegalArgumentException("beginIndex < 0: " + r9);
    L48:
        throw new IllegalArgumentException("string == null");
    }

    public c a(String r3, int r4, int r5, Charset r6) {
        if (r3 == null) goto L23;
        if (r4 < 0) goto L21;
        if (r5 < r4) goto L19;
        if (r5 > r3.length()) goto L17;
        if (r6 == null) goto L15;
        if (r6.equals(u.f56937a) == true) goto L11;
        byte[] r7 = r3.substring(r4, r5).getBytes(r6);
        return a(r7, 0, r7.length);
    L11:
        return a(r3, r4, r5);
    L15:
        throw new IllegalArgumentException("charset == null");
    L17:
        throw new IllegalArgumentException("endIndex > string.length: " + r5 + " > " + r3.length());
    L19:
        throw new IllegalArgumentException("endIndex < beginIndex: " + r5 + " < " + r4);
    L21:
        throw new IllegalAccessError("beginIndex < 0: " + r4);
    L23:
        throw new IllegalArgumentException("string == null");
    }

    public c a(byte[] r3) {
        if (r3 == null) goto L6;
        return a(r3, 0, r3.length);
    L6:
        throw new IllegalArgumentException("source == null");
    }

    public c a(byte[] r8, int r9, int r10) {
        if (r8 == null) goto L9;
        long r5 = r10;
        u.a(r8.length, r9, r5);
        int r11 = r10 + r9;
    L4:
        if (r9 >= r11) goto L6;
        o r3 = b(1);
        int r4 = Math.min(r11 - r9, 8192 - r3.f56924c);
        System.arraycopy(r8, r9, r3.f56922a, r3.f56924c, r4);
        r9 = r9 + r4;
        r3.f56924c += r4;
        goto L4
    L6:
        this.f56890b += r5;
        return this;
    L9:
        throw new IllegalArgumentException("source == null");
    }

    public long a(s r7) throws IOException {
        if (r7 == null) goto L9;
        long r3 = 0;
    L4:
        long r4 = r7.b(this, 8192);
        if (r4 == (-1)) goto L7;
        r3 = r3 + r4;
        goto L4
    L7:
        return r3;
    L9:
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public void a(c r7, long r8) {
        if (r7 == null) goto L34;
        if (r7 == this) goto L32;
        u.a(r7.f56890b, 0, r8);
    L6:
        if (r8 <= 0) goto L30;
        o r3 = r7.f56889a;
        if (r8 >= (r3.f56924c - r3.f56923b)) goto L25;
        o r4 = this.f56889a;
        if (r4 == null) goto L12;
        o r5 = r4.f56928g;
    L13:
        if (r5 != null) goto L15;
    L24:
        r7.f56889a = r3.a((int) r8);
        goto L25
    L15:
        if (r5.f56926e == false) goto L24;
        long r6 = ((long) r5.f56924c) + r8;
        if (r5.f56925d == false) goto L19;
        int r9 = 0;
    L21:
        if ((r6 - ((long) r9)) > 8192) goto L24;
        r3.a(r5, (int) r8);
        r7.f56890b -= r8;
        this.f56890b += r8;
        return;
    L19:
        r9 = r5.f56923b;
        goto L21
    L12:
        r5 = null;
    L25:
        o r10 = r7.f56889a;
        long r11 = r10.f56924c - r10.f56923b;
        r7.f56889a = r10.b();
        o r12 = this.f56889a;
        if (r12 != null) goto L28;
        this.f56889a = r10;
        r10.f56928g = r10;
        r10.f56927f = r10;
    L29:
        r7.f56890b -= r11;
        this.f56890b += r11;
        r8 = r8 - r11;
        goto L6
    L28:
        r12.f56928g.a(r10).a();
        goto L29
    L30:
        return;
    L32:
        throw new IllegalArgumentException("source == this");
    L34:
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public long a(byte r7) {
        return a(r7, 0, Long.MAX_VALUE);
    }

    public long a(byte r15, long r16, long r18) {
        long r3 = 0;
        if (r16 < 0) goto L38;
        if (r18 < r16) goto L38;
        long r4 = this.f56890b;
        if (r18 <= r4) goto L9;
        long r5 = r4;
    L11:
        if (r16 != r5) goto L13;
        return -1;
    L13:
        o r6 = this.f56889a;
        if (r6 != null) goto L17;
        return -1;
    L17:
        if ((r4 - r16) < r16) goto L19;
    L22:
        long r7 = ((long) (r6.f56924c - r6.f56923b)) + r3;
        if (r7 >= r16) goto L25;
        r6 = r6.f56927f;
        r3 = r7;
        goto L22
    L25:
        r4 = r3;
    L21:
        long r8 = r16;
    L27:
        if (r4 >= r5) goto L36;
        byte[] r9 = r6.f56922a;
        int r10 = (int) Math.min(r6.f56924c, (((long) r6.f56923b) + r5) - r4);
        int r11 = (int) ((((long) r6.f56923b) + r8) - r4);
    L29:
        if (r11 >= r10) goto L35;
        if (r9[r11] == r15) goto L33;
        r11 = r11 + 1;
        goto L29
    L33:
        return ((long) (r11 - r6.f56923b)) + r4;
    L35:
        r4 = r4 + ((long) (r6.f56924c - r6.f56923b));
        r6 = r6.f56927f;
        r8 = r4;
        goto L27
    L36:
        return -1;
    L19:
        if (r4 <= r16) goto L21;
        r6 = r6.f56928g;
        r4 = r4 - ((long) (r6.f56924c - r6.f56923b));
        goto L19
    L9:
        r5 = r18;
    L38:
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", new Object[]{Long.valueOf(this.f56890b), Long.valueOf(r16), Long.valueOf(r18)}));
    }

    @Override // com.mbridge.msdk.thrid.okio.e
    public boolean a(long r7, f r9) {
        return a(r7, r9, 0, r9.j());
    }

    public boolean a(long r7, f r9, int r10, int r11) {
        if (r7 < 0) goto L19;
        if (r10 < 0) goto L19;
        if (r11 < 0) goto L19;
        if ((this.f56890b - r7) < r11) goto L19;
        if ((r9.j() - r10) < r11) goto L19;
        int r3 = 0;
    L12:
        if (r3 >= r11) goto L17;
        if (f(((long) r3) + r7) != r9.a(r10 + r3)) goto L15;
        r3 = r3 + 1;
        goto L12
    L15:
        return false;
    L17:
        return true;
    L19:
        return false;
    }

    public final f a(int r3) {
        if (r3 != 0) goto L6;
        return f.f56893e;
    L6:
        return new q(this, r3);
    }
}
