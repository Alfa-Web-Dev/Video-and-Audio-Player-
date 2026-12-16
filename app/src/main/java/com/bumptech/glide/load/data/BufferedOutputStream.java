package com.bumptech.glide.load.data;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class BufferedOutputStream extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f24576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f24577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayPool f24578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24579d;

    public BufferedOutputStream(OutputStream r3, ArrayPool r4) {
        this(r3, r4, 65536);
    }

    private void d() {
        int r3 = this.f24579d;
        if (r3 <= 0) goto L6;
        this.f24576a.write(this.f24577b, 0, r3);
        this.f24579d = 0;
        return;
    }

    private void h() {
        if (this.f24579d != this.f24577b.length) goto L6;
        d();
        return;
    }

    private void release() {
        byte[] r3 = this.f24577b;
        if (r3 == null) goto L6;
        this.f24578c.put(r3);
        this.f24577b = null;
        return;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        flush();     // Catch: Throwable -> L5
        this.f24576a.close();
        release();
        return;
    L5:
        th = move-exception;
        this.f24576a.close();
        throw th;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        d();
        this.f24576a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int r4) {
        byte[] r3 = this.f24577b;
        int r5 = this.f24579d;
        this.f24579d = r5 + 1;
        r3[r5] = (byte) r4;
        h();
    }

    BufferedOutputStream(OutputStream r3, ArrayPool r4, int r5) {
        this.f24576a = r3;
        this.f24578c = r4;
        this.f24577b = (byte[]) r4.c(r5, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3) {
        write(r3, 0, r3.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] r6, int r7, int r8) {
        int r3 = 0;
    L3:
        int r4 = r8 - r3;
        int r5 = r7 + r3;
        int r9 = this.f24579d;
        if (r9 == 0) goto L6;
    L9:
        int r10 = Math.min(r4, this.f24577b.length - r9);
        System.arraycopy(r6, r5, this.f24577b, this.f24579d, r10);
        this.f24579d += r10;
        r3 = r3 + r10;
        h();
        if (r3 < r8) goto L3;
        return;
    L6:
        if (r4 < this.f24577b.length) goto L9;
        this.f24576a.write(r6, r5, r4);
    }
}
