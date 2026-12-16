package cz.msebera.android.httpclient.client.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes6.dex */
public class DeflateInputStream extends InputStream {
    private final InputStream sourceStream;

    static class DeflateStream extends InflaterInputStream {
        private boolean closed;

        public DeflateStream(InputStream r3, Inflater r4) {
            super(r3, r4);
            this.closed = false;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed == false) goto L5;
            return;
        L5:
            this.closed = true;
            ((InflaterInputStream) this).inf.end();
            super.close();
        }
    }

    public DeflateInputStream(InputStream r6) throws IOException {
        PushbackInputStream r3 = new PushbackInputStream(r6, 2);
        int r7 = r3.read();
        int r4 = r3.read();
        if (r7 == (-1)) goto L16;
        if (r4 == (-1)) goto L16;
        r3.unread(r4);
        r3.unread(r7);
        int r5 = r7 & 255;
        int r8 = (r5 >> 4) & 15;
        int r9 = r4 & 255;
        if ((r7 & 15) == 8) goto L8;
    L12:
        boolean r10 = true;
    L13:
        this.sourceStream = new DeflateStream(r3, new Inflater(r10));
        return;
    L8:
        if (r8 > 7) goto L12;
        if ((((r5 << 8) | r9) % 31) != 0) goto L12;
        r10 = false;
    L16:
        throw new ZipException("Unexpected end of stream");
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.sourceStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.sourceStream.close();
    }

    @Override // java.io.InputStream
    public void mark(int r3) {
        this.sourceStream.mark(r3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.sourceStream.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.sourceStream.read();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.sourceStream.reset();
    }

    @Override // java.io.InputStream
    public long skip(long r3) throws IOException {
        return this.sourceStream.skip(r3);
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) throws IOException {
        return this.sourceStream.read(r3);
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) throws IOException {
        return this.sourceStream.read(r3, r4, r5);
    }
}
