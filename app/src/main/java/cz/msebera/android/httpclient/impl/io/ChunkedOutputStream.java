package cz.msebera.android.httpclient.impl.io;

import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class ChunkedOutputStream extends OutputStream {
    private final byte[] cache;
    private int cachePosition;
    private boolean closed;
    private final SessionOutputBuffer out;
    private boolean wroteLastChunk;

    @Deprecated
    public ChunkedOutputStream(SessionOutputBuffer r3, int r4) throws IOException {
        this(r4, r3);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed == true) goto L6;
        this.closed = true;
        finish();
        this.out.flush();
        return;
    }

    public void finish() throws IOException {
        if (this.wroteLastChunk == true) goto L6;
        flushCache();
        writeClosingChunk();
        this.wroteLastChunk = true;
        return;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        flushCache();
        this.out.flush();
    }

    protected void flushCache() throws IOException {
        int r3 = this.cachePosition;
        if (r3 <= 0) goto L6;
        this.out.writeLine(Integer.toHexString(r3));
        this.out.write(this.cache, 0, this.cachePosition);
        this.out.writeLine("");
        this.cachePosition = 0;
        return;
    }

    protected void flushCacheWithAppend(byte[] r5, int r6, int r7) throws IOException {
        this.out.writeLine(Integer.toHexString(this.cachePosition + r7));
        this.out.write(this.cache, 0, this.cachePosition);
        this.out.write(r5, r6, r7);
        this.out.writeLine("");
        this.cachePosition = 0;
    }

    @Override // java.io.OutputStream
    public void write(int r3) throws IOException {
        if (this.closed == true) goto L9;
        byte[] r4 = this.cache;
        int r5 = this.cachePosition;
        r4[r5] = (byte) r3;
        int r6 = r5 + 1;
        this.cachePosition = r6;
        if (r6 != r4.length) goto L10;
        flushCache();
        return;
    L10:
        return;
    L9:
        throw new IOException("Attempted write to closed stream.");
    }

    protected void writeClosingChunk() throws IOException {
        this.out.writeLine("0");
        this.out.writeLine("");
    }

    @Deprecated
    public ChunkedOutputStream(SessionOutputBuffer r3) throws IOException {
        this(2048, r3);
    }

    public ChunkedOutputStream(int r3, SessionOutputBuffer r4) {
        this.cachePosition = 0;
        this.wroteLastChunk = false;
        this.closed = false;
        this.cache = new byte[r3];
        this.out = r4;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3) throws IOException {
        write(r3, 0, r3.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] r4, int r5, int r6) throws IOException {
        if (this.closed == true) goto L11;
        byte[] r3 = this.cache;
        int r7 = r3.length;
        int r8 = this.cachePosition;
        if (r6 < (r7 - r8)) goto L8;
        flushCacheWithAppend(r4, r5, r6);
        return;
    L8:
        System.arraycopy(r4, r5, r3, r8, r6);
        this.cachePosition += r6;
        return;
    L11:
        throw new IOException("Attempted write to closed stream.");
    }
}
