package com.google.api.client.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ByteStreams {

    private static final class LimitedInputStream extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f35523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f35524b;

        LimitedInputStream(InputStream r3, long r4) {
            super(r3);
            this.f35524b = -1;
            Preconditions.d(r3);
            if (r4 < 0) goto L5;
            boolean r5 = true;
        L6:
            Preconditions.b(r5, "limit must be non-negative");
            this.f35523a = r4;
            return;
        L5:
            r5 = false;
            goto L6
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() {
            return (int) Math.min(((FilterInputStream) this).in.available(), this.f35523a);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int r3) {
            monitor-enter(this);
            ((FilterInputStream) this).in.mark(r3);     // Catch: Throwable -> L6
            this.f35524b = this.f35523a;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            if (this.f35523a != 0) goto L5;
            return -1;
        L5:
            int r3 = ((FilterInputStream) this).in.read();
            if (r3 == (-1)) goto L8;
            this.f35523a--;
        L8:
            return r3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (((FilterInputStream) this).in.markSupported() == false) goto L15;
            if (this.f35524b == (-1)) goto L13;
            ((FilterInputStream) this).in.reset();     // Catch: Throwable -> L10
            this.f35523a = this.f35524b;     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L13:
            throw new IOException("Mark not set");     // Catch: Throwable -> L10
        L15:
            throw new IOException("Mark not supported");     // Catch: Throwable -> L10
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long r3) {
            long r4 = ((FilterInputStream) this).in.skip(Math.min(r3, this.f35523a));
            this.f35523a -= r4;
            return r4;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] r7, int r8, int r9) {
            long r3 = this.f35523a;
            if (r3 != 0) goto L5;
            return -1;
        L5:
            int r10 = ((FilterInputStream) this).in.read(r7, r8, (int) Math.min(r9, r3));
            if (r10 == (-1)) goto L8;
            this.f35523a -= (long) r10;
        L8:
            return r10;
        }
    }

    public static long a(InputStream r5, OutputStream r6) {
        Preconditions.d(r5);
        Preconditions.d(r6);
        byte[] r3 = new byte[4096];
        long r4 = 0;
    L3:
        int r7 = r5.read(r3);
        if (r7 == (-1)) goto L5;
        r6.write(r3, 0, r7);
        r4 = r4 + ((long) r7);
        goto L3
    L5:
        return r4;
    }

    public static InputStream b(InputStream r3, long r4) {
        return new LimitedInputStream(r3, r4);
    }

    public static int c(InputStream r3, byte[] r4, int r5, int r6) {
        Preconditions.d(r3);
        Preconditions.d(r4);
        if (r6 < 0) goto L12;
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L10;
        int r8 = r3.read(r4, r5 + r7, r6 - r7);
        if (r8 == (-1)) goto L10;
        r7 = r7 + r8;
    L10:
        return r7;
    L12:
        throw new IndexOutOfBoundsException("len is negative");
    }
}
