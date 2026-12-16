package cz.msebera.android.httpclient.impl.io;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class EmptyInputStream extends InputStream {
    public static final EmptyInputStream INSTANCE = null;

    static {
        INSTANCE = new EmptyInputStream();
    }

    private EmptyInputStream() {
    }

    @Override // java.io.InputStream
    public int available() {
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.InputStream
    public void mark(int r3) {
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        return -1;
    }

    @Override // java.io.InputStream
    public void reset() {
    }

    @Override // java.io.InputStream
    public long skip(long r3) {
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) {
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        return -1;
    }
}
