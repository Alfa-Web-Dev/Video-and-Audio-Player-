package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
final class MarkableInputStream extends InputStream {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int DEFAULT_LIMIT_INCREMENT = 1024;
    private boolean allowExpire;
    private long defaultMark;
    private final InputStream in;
    private long limit;
    private int limitIncrement;
    private long offset;
    private long reset;

    MarkableInputStream(InputStream r3) {
        this(r3, 4096);
    }

    private void setLimit(long r5) {
        long r3 = this.reset;     // Catch: IOException -> L7
        long r4 = this.offset;     // Catch: IOException -> L7
        if (r3 < r4) goto L5;
    L9:
        this.reset = r4;     // Catch: IOException -> L7
        this.in.mark((int) (r5 - r4));     // Catch: IOException -> L7
    L10:
        this.limit = r5;     // Catch: IOException -> L7
        return;
    L5:
        if (r4 > this.limit) goto L9;
        this.in.reset();     // Catch: IOException -> L7
        this.in.mark((int) (r5 - this.reset));     // Catch: IOException -> L7
        skip(this.reset, this.offset);     // Catch: IOException -> L7
    L7:
        e = move-exception;
        throw new IllegalStateException("Unable to mark: " + e);
    }

    private void skip(long r5, long r7) throws IOException {
    L3:
        if (r5 >= r7) goto L11;
        long r3 = this.in.skip(r7 - r5);
        if (r3 != 0) goto L10;
        if (read() == (-1)) goto L16;
        r3 = 1;
        goto L10
    L16:
        return;
    L10:
        r5 = r5 + r3;
        goto L3
    }

    public void allowMarksToExpire(boolean r3) {
        this.allowExpire = r3;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    @Override // java.io.InputStream
    public void mark(int r3) {
        this.defaultMark = savePosition(r3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.in.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.allowExpire == true) goto L7;
        long r3 = this.offset + 1;
        long r5 = this.limit;
        if (r3 <= r5) goto L7;
        setLimit(r5 + ((long) this.limitIncrement));
    L7:
        int r4 = this.in.read();
        if (r4 == (-1)) goto L10;
        this.offset++;
    L10:
        return r4;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        reset(this.defaultMark);
    }

    public long savePosition(int r5) {
        long r3 = this.offset + ((long) r5);
        if (this.limit >= r3) goto L6;
        setLimit(r3);
    L6:
        return this.offset;
    }

    MarkableInputStream(InputStream r3, int r4) {
        this(r3, r4, 1024);
    }

    public void reset(long r5) throws IOException {
        if (this.offset > this.limit) goto L9;
        if (r5 < this.reset) goto L9;
        this.in.reset();
        skip(this.reset, r5);
        this.offset = r5;
        return;
    L9:
        throw new IOException("Cannot reset");
    }

    private MarkableInputStream(InputStream r3, int r4, int r5) {
        this.defaultMark = -1;
        this.allowExpire = true;
        this.limitIncrement = -1;
        if (r3.markSupported() == true) goto L5;
        r3 = new BufferedInputStream(r3, r4);
    L5:
        this.in = r3;
        this.limitIncrement = r5;
    }

    @Override // java.io.InputStream
    public long skip(long r7) throws IOException {
        if (this.allowExpire == true) goto L7;
        long r3 = this.offset;
        if ((r3 + r7) <= this.limit) goto L7;
        setLimit((r3 + r7) + ((long) this.limitIncrement));
    L7:
        long r8 = this.in.skip(r7);
        this.offset += r8;
        return r8;
    }

    @Override // java.io.InputStream
    public int read(byte[] r7) throws IOException {
        if (this.allowExpire == true) goto L7;
        long r3 = this.offset;
        if ((((long) r7.length) + r3) <= this.limit) goto L7;
        setLimit((r3 + ((long) r7.length)) + ((long) this.limitIncrement));
    L7:
        int r8 = this.in.read(r7);
        if (r8 == (-1)) goto L10;
        this.offset += (long) r8;
    L10:
        return r8;
    }

    @Override // java.io.InputStream
    public int read(byte[] r9, int r10, int r11) throws IOException {
        if (this.allowExpire == true) goto L7;
        long r3 = this.offset;
        long r4 = r11;
        if ((r3 + r4) <= this.limit) goto L7;
        setLimit((r3 + r4) + ((long) this.limitIncrement));
    L7:
        int r12 = this.in.read(r9, r10, r11);
        if (r12 == (-1)) goto L10;
        this.offset += (long) r12;
    L10:
        return r12;
    }
}
