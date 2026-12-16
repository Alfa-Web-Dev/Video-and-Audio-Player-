package com.bumptech.glide.disklrucache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
class StrictLineReader implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f24478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f24479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f24480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24482e;

    public StrictLineReader(InputStream r3, Charset r4) {
        this(r3, 8192, r4);
    }

    static /* synthetic */ Charset a(StrictLineReader r3) {
        return r3.f24479b;
    }

    private void d() {
        InputStream r3 = this.f24478a;
        byte[] r4 = this.f24480c;
        int r5 = r3.read(r4, 0, r4.length);
        if (r5 == (-1)) goto L7;
        this.f24481d = 0;
        this.f24482e = r5;
        return;
    L7:
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream r3 = this.f24478a;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f24480c == null) goto L9;
        this.f24480c = null;     // Catch: Throwable -> L7
        this.f24478a.close();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
    }

    public boolean h() {
        if (this.f24482e != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public String k() {
        InputStream r3 = this.f24478a;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f24480c == null) goto L40;
        if (this.f24481d < this.f24482e) goto L11;
        d();     // Catch: Throwable -> L9
    L11:
        int r4 = this.f24481d;     // Catch: Throwable -> L9
    L13:
        if (r4 == this.f24482e) goto L26;
        byte[] r5 = this.f24480c;     // Catch: Throwable -> L9
        if (r5[r4] == 10) goto L16;
        r4 = r4 + 1;     // Catch: Throwable -> L9
        goto L13
    L16:
        int r6 = this.f24481d;     // Catch: Throwable -> L9
        if (r4 == r6) goto L21;
        int r7 = r4 - 1;     // Catch: Throwable -> L9
        if (r5[r7] != 13) goto L21;
    L22:
        String r8 = new String(r5, r6, r7 - r6, this.f24479b.name());     // Catch: Throwable -> L9
        this.f24481d = r4 + 1;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r8;
    L21:
        r7 = r4;
        goto L22
    L26:
        final int r9 = (this.f24482e - this.f24481d) + 80;     // Catch: Throwable -> L9
        ByteArrayOutputStream r10 = new AnonymousClass1(this, r9);     // Catch: Throwable -> L9
    L27:
        byte[] r11 = this.f24480c;     // Catch: Throwable -> L9
        int r12 = this.f24481d;     // Catch: Throwable -> L9
        r10.write(r11, r12, this.f24482e - r12);     // Catch: Throwable -> L9
        this.f24482e = -1;     // Catch: Throwable -> L9
        d();     // Catch: Throwable -> L9
        int r13 = this.f24481d;     // Catch: Throwable -> L9
    L29:
        if (r13 == this.f24482e) goto L27;
        byte[] r14 = this.f24480c;     // Catch: Throwable -> L9
        if (r14[r13] == 10) goto L32;
        r13 = r13 + 1;     // Catch: Throwable -> L9
        goto L29
    L32:
        int r15 = this.f24481d;     // Catch: Throwable -> L9
        if (r13 == r15) goto L35;
        r10.write(r14, r15, r13 - r15);     // Catch: Throwable -> L9
    L35:
        this.f24481d = r13 + 1;     // Catch: Throwable -> L9
        String r16 = r10.toString();     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r16;
    L40:
        throw new IOException("LineReader is closed");     // Catch: Throwable -> L9
    }

    public StrictLineReader(InputStream r3, int r4, Charset r5) {
        if (r3 == null) goto L15;
        if (r5 == null) goto L15;
        if (r4 < 0) goto L13;
        if (r5.equals(Util.f24484a) == false) goto L11;
        this.f24478a = r3;
        this.f24479b = r5;
        this.f24480c = new byte[r4];
        return;
    L11:
        throw new IllegalArgumentException("Unsupported encoding");
    L13:
        throw new IllegalArgumentException("capacity <= 0");
    L15:
        throw null;
    }
}
