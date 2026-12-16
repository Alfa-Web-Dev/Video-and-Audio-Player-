package com.fasterxml.jackson.core.util;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public final class ByteArrayBuilder extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f32061f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BufferRecycler f32062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedList f32063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f32065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32066e;

    static {
        f32061f = new byte[0];
    }

    public ByteArrayBuilder(BufferRecycler r3) {
        this(r3, 500);
    }

    private void d() {
        int r3 = this.f32064c + this.f32065d.length;
        this.f32064c = r3;
        int r4 = Math.max(r3 >> 1, 1000);
        if (r4 <= 262144) goto L5;
        r4 = 262144;
    L5:
        this.f32063b.add(this.f32065d);
        this.f32065d = new byte[r4];
        this.f32066e = 0;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public void e(int r4) {
        if (this.f32066e < this.f32065d.length) goto L5;
        d();
    L5:
        byte[] r3 = this.f32065d;
        int r5 = this.f32066e;
        this.f32066e = r5 + 1;
        r3[r5] = (byte) r4;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    public byte[] g(int r3) {
        this.f32066e = r3;
        return l();
    }

    public byte[] h() {
        d();
        return this.f32065d;
    }

    public byte[] k() {
        reset();
        return this.f32065d;
    }

    public byte[] l() {
        int r3 = this.f32064c + this.f32066e;
        if (r3 == 0) goto L5;
        byte[] r4 = new byte[r3];
        Iterator r5 = this.f32063b.iterator();
        int r6 = 0;
    L8:
        if (r5.hasNext() == false) goto L10;
        byte[] r7 = (byte[]) r5.next();
        int r8 = r7.length;
        System.arraycopy(r7, 0, r4, r6, r8);
        r6 = r6 + r8;
        goto L8
    L10:
        System.arraycopy(this.f32065d, 0, r4, r6, this.f32066e);
        int r9 = r6 + this.f32066e;
        if (r9 != r3) goto L17;
        if (this.f32063b.isEmpty() == true) goto L15;
        reset();
    L15:
        return r4;
    L17:
        throw new RuntimeException("Internal error: total len assumed to be " + r3 + ", copied " + r9 + " bytes");
    L5:
        return f32061f;
    }

    public void reset() {
        this.f32064c = 0;
        this.f32066e = 0;
        if (this.f32063b.isEmpty() == true) goto L6;
        this.f32063b.clear();
        return;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3) {
        write(r3, 0, r3.length);
    }

    public ByteArrayBuilder(BufferRecycler r3, int r4) {
        this.f32063b = new LinkedList();
        this.f32062a = r3;
        if (r3 != null) goto L6;
        this.f32065d = new byte[r4];
        return;
    L6:
        this.f32065d = r3.a(BufferRecycler.ByteBufferType.f32051d);
    }

    @Override // java.io.OutputStream
    public void write(byte[] r4, int r5, int r6) {
    L2:
        int r3 = Math.min(this.f32065d.length - this.f32066e, r6);
        if (r3 <= 0) goto L5;
        System.arraycopy(r4, r5, this.f32065d, this.f32066e, r3);
        r5 = r5 + r3;
        this.f32066e += r3;
        r6 = r6 - r3;
    L5:
        if (r6 <= 0) goto L6;
        d();
        goto L2
    }

    @Override // java.io.OutputStream
    public void write(int r3) {
        e(r3);
    }
}
