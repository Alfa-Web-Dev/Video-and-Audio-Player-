package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class CharSequenceReader extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f37605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f37607c;

    public CharSequenceReader(CharSequence r3) {
        this.f37605a = (CharSequence) Preconditions.t(r3);
    }

    private void d() {
        if (this.f37605a == null) goto L6;
        return;
    L6:
        throw new IOException("reader closed");
    }

    private boolean h() {
        if (k() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    private int k() {
        Objects.requireNonNull(this.f37605a);
        return this.f37605a.length() - this.f37606b;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        this.f37605a = null;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Reader
    public synchronized void mark(int r3) {
        monitor-enter(this);
        if (r3 < 0) goto L5;
        boolean r4 = true;
    L12:
        Preconditions.g(r4, "readAheadLimit (%s) may not be negative", r3);     // Catch: Throwable -> L9
        d();     // Catch: Throwable -> L9
        this.f37607c = this.f37606b;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L5:
        r4 = false;
        goto L12
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public synchronized int read(CharBuffer r6) {
        monitor-enter(this);
        Preconditions.t(r6);     // Catch: Throwable -> L12
        d();     // Catch: Throwable -> L12
        Objects.requireNonNull(this.f37605a);     // Catch: Throwable -> L12
        if (h() == true) goto L8;
        monitor-exit(this);
        return -1;
    L8:
        int r3 = Math.min(r6.remaining(), k());     // Catch: Throwable -> L12
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L14;
        CharSequence r5 = this.f37605a;     // Catch: Throwable -> L12
        int r7 = this.f37606b;     // Catch: Throwable -> L12
        this.f37606b = r7 + 1;     // Catch: Throwable -> L12
        r6.put(r5.charAt(r7));     // Catch: Throwable -> L12
        r4 = r4 + 1;
        goto L9
    L14:
        monitor-exit(this);
        return r3;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Reader
    public synchronized boolean ready() {
        monitor-enter(this);
        d();     // Catch: Throwable -> L7
        monitor-exit(this);
        return true;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Reader
    public synchronized void reset() {
        monitor-enter(this);
        d();     // Catch: Throwable -> L6
        this.f37606b = this.f37607c;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Reader
    public synchronized long skip(long r3) {
        monitor-enter(this);
        if (r3 < 0) goto L6;
        boolean r4 = true;
    L14:
        Preconditions.i(r4, "n (%s) may not be negative", r3);     // Catch: Throwable -> L11
        d();     // Catch: Throwable -> L11
        int r5 = (int) Math.min(k(), r3);     // Catch: Throwable -> L11
        this.f37606b += r5;     // Catch: Throwable -> L11
        long r6 = r5;
        monitor-exit(this);
        return r6;
    L11:
        th = move-exception;
        throw th;
    L6:
        r4 = false;
        goto L14
    }

    @Override // java.io.Reader
    public synchronized int read() {
        monitor-enter(this);
        d();     // Catch: Throwable -> L7
        Objects.requireNonNull(this.f37605a);     // Catch: Throwable -> L7
        if (h() == false) goto L9;
        CharSequence r3 = this.f37605a;     // Catch: Throwable -> L7
        int r4 = this.f37606b;     // Catch: Throwable -> L7
        this.f37606b = r4 + 1;     // Catch: Throwable -> L7
        int r5 = r3.charAt(r4);     // Catch: Throwable -> L7
    L10:
        monitor-exit(this);
        return r5;
    L9:
        r5 = -1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Reader
    public synchronized int read(char[] r6, int r7, int r8) {
        monitor-enter(this);
        int r3 = r7 + r8;
        Preconditions.y(r7, r3, r6.length);     // Catch: Throwable -> L13
        d();     // Catch: Throwable -> L13
        Objects.requireNonNull(this.f37605a);     // Catch: Throwable -> L13
        if (h() == true) goto L9;
        monitor-exit(this);
        return -1;
    L9:
        int r9 = Math.min(r8, k());     // Catch: Throwable -> L13
        int r4 = 0;
    L10:
        if (r4 >= r9) goto L15;
        CharSequence r5 = this.f37605a;     // Catch: Throwable -> L13
        int r10 = this.f37606b;     // Catch: Throwable -> L13
        this.f37606b = r10 + 1;     // Catch: Throwable -> L13
        r6[r7 + r4] = r5.charAt(r10);     // Catch: Throwable -> L13
        r4 = r4 + 1;
        goto L10
    L15:
        monitor-exit(this);
        return r9;
    L13:
        th = move-exception;
        throw th;
    }
}
