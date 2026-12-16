package com.google.firebase.messaging;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
final class ByteStreams {

    private static final class LimitedInputStream extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f44207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f44208b;

        LimitedInputStream(InputStream r3, long r4) {
            super(r3);
            this.f44208b = -1;
            this.f44207a = r4;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() {
            return (int) Math.min(((FilterInputStream) this).in.available(), this.f44207a);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int r3) {
            monitor-enter(this);
            ((FilterInputStream) this).in.mark(r3);     // Catch: Throwable -> L6
            this.f44208b = this.f44207a;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            if (this.f44207a != 0) goto L5;
            return -1;
        L5:
            int r3 = ((FilterInputStream) this).in.read();
            if (r3 == (-1)) goto L8;
            this.f44207a--;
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
            if (this.f44208b == (-1)) goto L13;
            ((FilterInputStream) this).in.reset();     // Catch: Throwable -> L10
            this.f44207a = this.f44208b;     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L13:
            throw new IOException("Mark not set");     // Catch: Throwable -> L10
        L15:
            throw new IOException("Mark not supported");     // Catch: Throwable -> L10
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long r3) {
            long r4 = ((FilterInputStream) this).in.skip(Math.min(r3, this.f44207a));
            this.f44207a -= r4;
            return r4;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] r7, int r8, int r9) {
            long r3 = this.f44207a;
            if (r3 != 0) goto L5;
            return -1;
        L5:
            int r10 = ((FilterInputStream) this).in.read(r7, r8, (int) Math.min(r9, r3));
            if (r10 == (-1)) goto L8;
            this.f44207a -= (long) r10;
        L8:
            return r10;
        }
    }

    private static byte[] a(Queue r6, int r7) {
        if (r6.isEmpty() == true) goto L5;
        byte[] r3 = (byte[]) r6.remove();
        if (r3.length != r7) goto L9;
        return r3;
    L9:
        int r4 = r7 - r3.length;
        byte[] r5 = Arrays.copyOf(r3, r7);
    L10:
        if (r4 <= 0) goto L12;
        byte[] r8 = (byte[]) r6.remove();
        int r9 = Math.min(r4, r8.length);
        System.arraycopy(r8, 0, r5, r7 - r4, r9);
        r4 = r4 - r9;
        goto L10
    L12:
        return r5;
    L5:
        return new byte[0];
    }

    public static InputStream b(InputStream r3, long r4) {
        return new LimitedInputStream(r3, r4);
    }

    private static int c(long r3) {
        if (r3 <= 2147483647L) goto L7;
        return Integer.MAX_VALUE;
    L7:
        if (r3 >= (-2147483648L)) goto L11;
        return Integer.MIN_VALUE;
    L11:
        return (int) r3;
    }

    public static byte[] d(InputStream r3) {
        return e(r3, new ArrayDeque(20), 0);
    }

    private static byte[] e(InputStream r7, Queue r8, int r9) {
        int r3 = Math.min(8192, Math.max(128, Integer.highestOneBit(r9) * 2));
    L4:
        if (r9 >= 2147483639) goto L18;
        int r4 = Math.min(r3, 2147483639 - r9);
        byte[] r5 = new byte[r4];
        r8.add(r5);
        int r6 = 0;
    L6:
        if (r6 >= r4) goto L12;
        int r10 = r7.read(r5, r6, r4 - r6);
        if (r10 == (-1)) goto L10;
        r6 = r6 + r10;
        r9 = r9 + r10;
        goto L6
    L10:
        return a(r8, r9);
    L12:
        long r11 = r3;
        if (r3 >= 4096) goto L15;
        int r12 = 4;
    L16:
        r3 = c(r11 * ((long) r12));
        goto L4
    L15:
        r12 = 2;
        goto L16
    L18:
        if (r7.read() != (-1)) goto L22;
        return a(r8, 2147483639);
    L22:
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }
}
