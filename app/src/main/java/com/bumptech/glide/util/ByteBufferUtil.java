package com.bumptech.glide.util;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ByteBufferUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReference f25570a = null;

    private static class ByteBufferStream extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f25571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f25572b;

        ByteBufferStream(ByteBuffer r3) {
            this.f25572b = -1;
            this.f25571a = r3;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f25571a.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int r3) {
            monitor-enter(this);
            this.f25572b = this.f25571a.position();     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f25571a.hasRemaining() == true) goto L7;
            return -1;
        L7:
            return this.f25571a.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            monitor-enter(this);
            int r3 = this.f25572b;     // Catch: Throwable -> L8
            if (r3 == (-1)) goto L11;
            this.f25571a.position(r3);     // Catch: Throwable -> L8
            monitor-exit(this);
            return;
        L11:
            throw new IOException("Cannot reset to unset mark position");     // Catch: Throwable -> L8
        L8:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public long skip(long r4) {
            if (this.f25571a.hasRemaining() == true) goto L6;
            return -1;
        L6:
            long r5 = Math.min(r4, available());
            ByteBuffer r3 = this.f25571a;
            r3.position((int) (((long) r3.position()) + r5));
            return r5;
        }

        @Override // java.io.InputStream
        public int read(byte[] r3, int r4, int r5) {
            if (this.f25571a.hasRemaining() == true) goto L6;
            return -1;
        L6:
            int r6 = Math.min(r5, available());
            this.f25571a.get(r3, r4, r6);
            return r6;
        }
    }

    static final class SafeArray {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f25573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f25574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final byte[] f25575c;

        SafeArray(byte[] r3, int r4, int r5) {
            this.f25575c = r3;
            this.f25573a = r4;
            this.f25574b = r5;
        }
    }

    static {
        f25570a = new AtomicReference();
    }

    public static ByteBuffer a(File r9) {
        FileChannel r3 = null;
        long r6 = r9.length();     // Catch: Throwable -> L17
        if (r6 > 2147483647L) goto L22;
        if (r6 == 0) goto L20;
        RandomAccessFile r8 = new RandomAccessFile(r9, "r");     // Catch: Throwable -> L17
        FileChannel r4 = r8.getChannel();     // Catch: Throwable -> L15
        MappedByteBuffer r10 = r4.map(FileChannel.MapMode.READ_ONLY, 0, r6).load();     // Catch: Throwable -> L13
        r4.close();     // Catch: IOException -> L28
    L39:
        r8.close();     // Catch: IOException -> L29
    L12:
        return r10;
    L13:
        th = move-exception;
        Throwable r11 = th;
        r3 = r4;
    L23:
        if (r3 != null) goto L41;
    L25:
        if (r8 == null) goto L45;
        r8.close();     // Catch: IOException -> L31
        throw r11;
    L46:
        throw r11;
    L45:
        throw r11;
    L41:
        r3.close();     // Catch: IOException -> L30
    L15:
        th = move-exception;
        r11 = th;
        goto L23
    L20:
        throw new IOException("File unsuitable for memory mapping");     // Catch: Throwable -> L17
    L22:
        throw new IOException("File too large to map into memory");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r11 = th;
        r8 = null;
        goto L23
    }

    public static ByteBuffer b(InputStream r4) {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream(16384);
        byte[] r5 = (byte[]) f25570a.getAndSet(null);
        if (r5 != null) goto L5;
        r5 = new byte[16384];
    L5:
        int r6 = r4.read(r5);
        if (r6 < 0) goto L8;
        r3.write(r5, 0, r6);
        goto L5
    L8:
        f25570a.set(r5);
        byte[] r7 = r3.toByteArray();
        return d(ByteBuffer.allocateDirect(r7.length).put(r7));
    }

    private static SafeArray c(ByteBuffer r3) {
        if (r3.isReadOnly() == false) goto L5;
        return null;
    L5:
        if (r3.hasArray() == true) goto L7;
        return null;
    L7:
        return new SafeArray(r3.array(), r3.arrayOffset(), r3.limit());
    }

    public static ByteBuffer d(ByteBuffer r3) {
        return (ByteBuffer) r3.position(0);
    }

    public static byte[] e(ByteBuffer r3) {
        SafeArray r4 = c(r3);
        if (r4 != null) goto L5;
    L10:
        ByteBuffer r5 = r3.asReadOnlyBuffer();
        byte[] r6 = new byte[r5.limit()];
        d(r5);
        r5.get(r6);
        return r6;
    L5:
        if (r4.f25573a != 0) goto L10;
        if (r4.f25574b != r4.f25575c.length) goto L10;
        return r3.array();
    }

    public static void f(ByteBuffer r3, File r4) {
        d(r3);
        FileChannel r5 = null;
        RandomAccessFile r6 = new RandomAccessFile(r4, "rw");     // Catch: Throwable -> L10
        r5 = r6.getChannel();     // Catch: Throwable -> L8
        r5.write(r3);     // Catch: Throwable -> L8
        r5.force(false);     // Catch: Throwable -> L8
        r5.close();     // Catch: Throwable -> L8
        r6.close();     // Catch: Throwable -> L8
        r5.close();     // Catch: IOException -> L17
    L27:
        r6.close();     // Catch: IOException -> L18
        return;
    L33:
        return;
    L8:
        th = th;
    L12:
        if (r5 != null) goto L31;
    L14:
        if (r6 == null) goto L34;
        r6.close();     // Catch: IOException -> L20
        throw th;
    L35:
        throw th;
    L34:
        throw th;
    L31:
        r5.close();     // Catch: IOException -> L19
    L10:
        th = th;
        r6 = null;
        goto L12
    }

    public static InputStream g(ByteBuffer r3) {
        return new ByteBufferStream(r3);
    }
}
