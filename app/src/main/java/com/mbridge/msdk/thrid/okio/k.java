package com.mbridge.msdk.thrid.okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f56905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Inflater f56906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f56908d;

    k(e r3, Inflater r4) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L8;
        this.f56905a = r3;
        this.f56906b = r4;
        return;
    L8:
        throw new IllegalArgumentException("inflater == null");
    L10:
        throw new IllegalArgumentException("source == null");
    }

    private void h() throws IOException {
        int r3 = this.f56907c;
        if (r3 != 0) goto L5;
        return;
    L5:
        int r4 = r3 - this.f56906b.getRemaining();
        this.f56907c -= r4;
        this.f56905a.skip(r4);
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c r7, long r8) throws IOException {
        if (r8 < 0) goto L34;
        if (this.f56908d == true) goto L32;
        if (r8 != 0) goto L8;
        return 0;
    L8:
        boolean r3 = d();
        o r4 = r7.b(1);     // Catch: DataFormatException -> L13
        int r5 = this.f56906b.inflate(r4.f56922a, r4.f56924c, (int) Math.min(r8, 8192 - r4.f56924c));     // Catch: DataFormatException -> L13
        if (r5 > 0) goto L11;
        if (this.f56906b.finished() == true) goto L24;
        if (this.f56906b.needsDictionary() == true) goto L24;
        if (r3 == false) goto L8;
        throw new EOFException("source exhausted prematurely");     // Catch: DataFormatException -> L13
    L24:
        h();     // Catch: DataFormatException -> L13
        if (r4.f56923b != r4.f56924c) goto L40;
        r7.f56889a = r4.b();     // Catch: DataFormatException -> L13
        p.a(r4);     // Catch: DataFormatException -> L13
        return -1;
    L40:
        return -1;
    L11:
        r4.f56924c += r5;     // Catch: DataFormatException -> L13
        long r6 = r5;
        r7.f56890b += r6;     // Catch: DataFormatException -> L13
        return r6;
    L13:
        e = move-exception;
        throw new IOException(e);
    L32:
        throw new IllegalStateException("closed");
    L34:
        throw new IllegalArgumentException("byteCount < 0: " + r8);
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f56908d == false) goto L5;
        return;
    L5:
        this.f56906b.end();
        this.f56908d = true;
        this.f56905a.close();
    }

    public final boolean d() throws IOException {
        if (this.f56906b.needsInput() == true) goto L5;
        return false;
    L5:
        h();
        if (this.f56906b.getRemaining() != 0) goto L14;
        if (this.f56905a.f() == false) goto L11;
        return true;
    L11:
        o r3 = this.f56905a.a().f56889a;
        int r4 = r3.f56924c;
        int r5 = r3.f56923b;
        int r6 = r4 - r5;
        this.f56907c = r6;
        this.f56906b.setInput(r3.f56922a, r5, r6);
        return false;
    L14:
        throw new IllegalStateException("?");
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return this.f56905a.b();
    }
}
