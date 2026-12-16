package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedBytes;
import java.io.InputStream;
import java.io.Reader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class ReaderInputStream extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Reader f37659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetEncoder f37660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f37661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharBuffer f37662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ByteBuffer f37663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f37664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f37665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f37666h;

    ReaderInputStream(Reader r3, Charset r4, int r5) {
        CharsetEncoder r6 = r4.newEncoder();
        CodingErrorAction r7 = CodingErrorAction.REPLACE;
        this(r3, r6.onMalformedInput(r7).onUnmappableCharacter(r7), r5);
    }

    private static int a(Buffer r3) {
        return r3.capacity() - r3.limit();
    }

    private int b(byte[] r3, int r4, int r5) {
        int r6 = Math.min(r5, this.f37663e.remaining());
        this.f37663e.get(r3, r4, r6);
        return r6;
    }

    private static CharBuffer c(CharBuffer r3) {
        CharBuffer r4 = CharBuffer.wrap(Arrays.copyOf(r3.array(), r3.capacity() * 2));
        Java8Compatibility.d(r4, r3.position());
        Java8Compatibility.c(r4, r3.limit());
        return r4;
    }

    private void d() {
        if (a(this.f37662d) == 0) goto L5;
    L8:
        int r3 = this.f37662d.limit();
        int r4 = this.f37659a.read(this.f37662d.array(), r3, a(this.f37662d));
        if (r4 != (-1)) goto L12;
        this.f37664f = true;
        return;
    L12:
        Java8Compatibility.c(this.f37662d, r3 + r4);
        return;
    L5:
        if (this.f37662d.position() <= 0) goto L7;
        Java8Compatibility.b(this.f37662d.compact());
        goto L8
    L7:
        this.f37662d = c(this.f37662d);
        goto L8
    }

    private void e(boolean r3) {
        Java8Compatibility.b(this.f37663e);
        if (r3 == true) goto L5;
    L8:
        this.f37665g = true;
        return;
    L5:
        if (this.f37663e.remaining() != 0) goto L8;
        this.f37663e = ByteBuffer.allocate(this.f37663e.capacity() * 2);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f37659a.close();
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f37661c) == 1) goto L5;
        return -1;
    L5:
        return UnsignedBytes.d(this.f37661c[0]);
    }

    @Override // java.io.InputStream
    public int read(byte[] r8, int r9, int r10) {
        Preconditions.y(r9, r9 + r10, r8.length);
        if (r10 != 0) goto L5;
        return 0;
    L5:
        boolean r3 = this.f37664f;
        int r4 = 0;
    L7:
        if (this.f37665g == false) goto L19;
        r4 = r4 + b(r8, r9 + r4, r10 - r4);
        if (r4 == r10) goto L14;
        if (this.f37666h == true) goto L14;
        this.f37665g = false;
        Java8Compatibility.a(this.f37663e);
    L14:
        if (r4 <= 0) goto L16;
        return r4;
    L16:
        return -1;
    L19:
        if (this.f37666h == false) goto L21;
        CoderResult r5 = CoderResult.UNDERFLOW;
    L25:
        if (r5.isOverflow() == true) goto L26;
        if (r5.isUnderflow() == true) goto L29;
        if (r5.isError() == false) goto L19;
        r5.throwException();
        return 0;
    L29:
        if (r3 == true) goto L30;
        if (this.f37664f == true) goto L33;
        d();
        goto L19
    L33:
        r3 = true;
        goto L19
    L30:
        this.f37666h = true;
        e(false);
        goto L7
    L26:
        e(true);
        goto L7
    L21:
        if (r3 == false) goto L23;
        r5 = this.f37660b.flush(this.f37663e);
        goto L25
    L23:
        r5 = this.f37660b.encode(this.f37662d, this.f37663e, this.f37664f);
        goto L25
    }

    ReaderInputStream(Reader r3, CharsetEncoder r4, int r5) {
        boolean r6 = true;
        this.f37661c = new byte[1];
        this.f37659a = (Reader) Preconditions.t(r3);
        this.f37660b = (CharsetEncoder) Preconditions.t(r4);
        if (r5 > 0) goto L6;
        r6 = false;
    L6:
        Preconditions.g(r6, "bufferSize must be positive: %s", r5);
        r4.reset();
        CharBuffer r7 = CharBuffer.allocate(r5);
        this.f37662d = r7;
        Java8Compatibility.b(r7);
        this.f37663e = ByteBuffer.allocate(r5);
    }
}
