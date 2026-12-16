package cz.msebera.android.httpclient.client.entity;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
class LazyDecompressingInputStream extends InputStream {
    private final InputStreamFactory inputStreamFactory;
    private final InputStream wrappedStream;
    private InputStream wrapperStream;

    public LazyDecompressingInputStream(InputStream r3, InputStreamFactory r4) {
        this.wrappedStream = r3;
        this.inputStreamFactory = r4;
    }

    private void initWrapper() throws IOException {
        if (this.wrapperStream != null) goto L6;
        this.wrapperStream = this.inputStreamFactory.create(this.wrappedStream);
        return;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        initWrapper();
        return this.wrapperStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream r3 = this.wrapperStream;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.close();     // Catch: Throwable -> L6
    L8:
        this.wrappedStream.close();
        return;
    L6:
        th = move-exception;
        this.wrappedStream.close();
        throw th;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        initWrapper();
        return this.wrapperStream.read();
    }

    @Override // java.io.InputStream
    public long skip(long r3) throws IOException {
        initWrapper();
        return this.wrapperStream.skip(r3);
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) throws IOException {
        initWrapper();
        return this.wrapperStream.read(r3);
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) throws IOException {
        initWrapper();
        return this.wrapperStream.read(r3, r4, r5);
    }
}
