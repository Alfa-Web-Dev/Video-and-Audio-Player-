package com.loopj.android.http;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class Base64OutputStream extends FilterOutputStream {
    private static final byte[] EMPTY = null;
    private int bpos;
    private byte[] buffer;
    private final Base64.Coder coder;
    private final int flags;

    static {
        EMPTY = new byte[0];
    }

    public Base64OutputStream(OutputStream r3, int r4) {
        this(r3, r4, true);
    }

    private byte[] embiggen(byte[] r3, int r4) {
        if (r3 == null) goto L8;
        if (r3.length < r4) goto L8;
        return r3;
    L8:
        return new byte[r4];
    }

    private void flushBuffer() throws IOException {
        int r3 = this.bpos;
        if (r3 <= 0) goto L6;
        internalWrite(this.buffer, 0, r3, false);
        this.bpos = 0;
        return;
    }

    private void internalWrite(byte[] r4, int r5, int r6, boolean r7) throws IOException {
        Base64.Coder r3 = this.coder;
        r3.output = embiggen(r3.output, r3.maxOutputSize(r6));
        if (this.coder.process(r4, r5, r6, r7) == false) goto L7;
        OutputStream r8 = ((FilterOutputStream) this).out;
        Base64.Coder r9 = this.coder;
        r8.write(r9.output, 0, r9.op);
        return;
    L7:
        throw new Base64DataException("bad base-64");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flushBuffer();     // Catch: IOException -> L4
        internalWrite(EMPTY, 0, 0, true);     // Catch: IOException -> L4
        e = null;
    L17:
    L8:
        e = move-exception;
        if (e == null) goto L14;
        e = e;
    L14:
        if (e != null) goto L16;
        return;
    L16:
        throw e;
    L6:
        if ((this.flags & 16) != 0) goto L10;
        ((FilterOutputStream) this).out.close();     // Catch: IOException -> L8
        goto L14
    L10:
        ((FilterOutputStream) this).out.flush();     // Catch: IOException -> L8
    L4:
        e = e;
        goto L17
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int r4) throws IOException {
        if (this.buffer != null) goto L5;
        this.buffer = new byte[1024];
    L5:
        int r3 = this.bpos;
        byte[] r5 = this.buffer;
        if (r3 < r5.length) goto L8;
        internalWrite(r5, 0, r3, false);
        this.bpos = 0;
    L8:
        byte[] r6 = this.buffer;
        int r7 = this.bpos;
        this.bpos = r7 + 1;
        r6[r7] = (byte) r4;
    }

    public Base64OutputStream(OutputStream r3, int r4, boolean r5) {
        super(r3);
        this.buffer = null;
        this.bpos = 0;
        this.flags = r4;
        if (r5 == false) goto L6;
        this.coder = new Base64.Encoder(r4, null);
        return;
    L6:
        this.coder = new Base64.Decoder(r4, null);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) throws IOException {
        if (r5 > 0) goto L4;
        return;
    L4:
        flushBuffer();
        internalWrite(r3, r4, r5, false);
    }
}
