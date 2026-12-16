package cz.msebera.android.httpclient.impl.conn;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
class LoggingInputStream extends InputStream {
    private final InputStream in;
    private final Wire wire;

    public LoggingInputStream(InputStream r3, Wire r4) {
        this.in = r3;
        this.wire = r4;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.in.available();
    L4:
        e = move-exception;
        this.wire.input("[available] I/O error : " + e.getMessage());
        throw e;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        this.wire.input("[close] I/O error: " + e.getMessage());
        throw e;
    }

    @Override // java.io.InputStream
    public void mark(int r3) {
        super.mark(r3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int r3 = this.in.read();     // Catch: IOException -> L6
        if (r3 != (-1)) goto L8;
        this.wire.input("end of stream");     // Catch: IOException -> L6
        return r3;
    L8:
        this.wire.input(r3);     // Catch: IOException -> L6
        return r3;
    L6:
        e = move-exception;
        this.wire.input("[read] I/O error: " + e.getMessage());
        throw e;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        super.reset();
    }

    @Override // java.io.InputStream
    public long skip(long r3) throws IOException {
        return super.skip(r3);
    L4:
        e = move-exception;
        this.wire.input("[skip] I/O error: " + e.getMessage());
        throw e;
    }

    @Override // java.io.InputStream
    public int read(byte[] r4) throws IOException {
        int r3 = this.in.read(r4);     // Catch: IOException -> L6
        if (r3 != (-1)) goto L8;
        this.wire.input("end of stream");     // Catch: IOException -> L6
        return r3;
    L8:
        if (r3 <= 0) goto L10;
        this.wire.input(r4, 0, r3);     // Catch: IOException -> L6
    L10:
        return r3;
    L6:
        e = move-exception;
        this.wire.input("[read] I/O error: " + e.getMessage());
        throw e;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) throws IOException {
        int r6 = this.in.read(r3, r4, r5);     // Catch: IOException -> L6
        if (r6 != (-1)) goto L8;
        this.wire.input("end of stream");     // Catch: IOException -> L6
        return r6;
    L8:
        if (r6 <= 0) goto L10;
        this.wire.input(r3, r4, r6);     // Catch: IOException -> L6
    L10:
        return r6;
    L6:
        e = move-exception;
        this.wire.input("[read] I/O error: " + e.getMessage());
        throw e;
    }
}
