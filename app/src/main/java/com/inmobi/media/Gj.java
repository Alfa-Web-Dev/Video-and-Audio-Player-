package com.inmobi.media;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public final class Gj implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f46658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f46659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f46660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f46661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f46662e;

    public Gj(FileInputStream r3, Charset r4) {
        r4.getClass();
        if (r4.equals(AbstractC2817bl.f47990a) == false) goto L7;
        this.f46658a = r3;
        this.f46659b = r4;
        this.f46660c = new byte[8192];
        return;
    L7:
        throw new IllegalArgumentException("Unsupported encoding");
    }

    public final String a() {
        FileInputStream r3 = this.f46658a;
        monitor-enter(r3);
        byte[] r4 = this.f46660c;     // Catch: Throwable -> L11
        if (r4 == null) goto L48;
        if (this.f46661d < this.f46662e) goto L15;
        int r5 = this.f46658a.read(r4, 0, r4.length);     // Catch: Throwable -> L11
        if (r5 == (-1)) goto L14;
        this.f46661d = 0;     // Catch: Throwable -> L11
        this.f46662e = r5;     // Catch: Throwable -> L11
        goto L15
    L14:
        throw new EOFException();     // Catch: Throwable -> L11
    L15:
        int r6 = this.f46661d;     // Catch: Throwable -> L11
    L17:
        if (r6 == this.f46662e) goto L30;
        byte[] r7 = this.f46660c;     // Catch: Throwable -> L11
        if (r7[r6] == 10) goto L20;
        r6 = r6 + 1;     // Catch: Throwable -> L11
        goto L17
    L20:
        int r8 = this.f46661d;     // Catch: Throwable -> L11
        if (r6 == r8) goto L25;
        int r9 = r6 - 1;     // Catch: Throwable -> L11
        if (r7[r9] != 13) goto L25;
    L26:
        String r10 = new String(r7, r8, r9 - r8, this.f46659b.name());     // Catch: Throwable -> L11
        this.f46661d = r6 + 1;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r10;
    L25:
        r9 = r6;
        goto L26
    L30:
        Fj r11 = new Fj(this, (this.f46662e - this.f46661d) + 80);     // Catch: Throwable -> L11
    L31:
        byte[] r12 = this.f46660c;     // Catch: Throwable -> L11
        int r13 = this.f46661d;     // Catch: Throwable -> L11
        r11.write(r12, r13, this.f46662e - r13);     // Catch: Throwable -> L11
        this.f46662e = -1;     // Catch: Throwable -> L11
        FileInputStream r14 = this.f46658a;     // Catch: Throwable -> L11
        byte[] r15 = this.f46660c;     // Catch: Throwable -> L11
        int r16 = r14.read(r15, 0, r15.length);     // Catch: Throwable -> L11
        if (r16 == (-1)) goto L46;
        this.f46661d = 0;     // Catch: Throwable -> L11
        this.f46662e = r16;     // Catch: Throwable -> L11
        int r17 = 0;
    L35:
        if (r17 == this.f46662e) goto L31;
        byte[] r18 = this.f46660c;     // Catch: Throwable -> L11
        if (r18[r17] == 10) goto L38;
        r17 = r17 + 1;     // Catch: Throwable -> L11
        goto L35
    L38:
        int r19 = this.f46661d;     // Catch: Throwable -> L11
        if (r17 == r19) goto L41;
        r11.write(r18, r19, r17 - r19);     // Catch: Throwable -> L11
    L41:
        this.f46661d = r17 + 1;     // Catch: Throwable -> L11
        String r20 = r11.toString();     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return r20;
    L46:
        throw new EOFException();     // Catch: Throwable -> L11
    L48:
        throw new IOException("LineReader is closed");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileInputStream r3 = this.f46658a;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.f46660c == null) goto L9;
        this.f46660c = null;     // Catch: Throwable -> L7
        this.f46658a.close();     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
    }
}
