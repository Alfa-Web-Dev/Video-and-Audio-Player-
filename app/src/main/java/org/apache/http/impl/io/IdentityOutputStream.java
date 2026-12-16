package org.apache.http.impl.io;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.io.SessionOutputBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class IdentityOutputStream extends OutputStream {
    private boolean closed;
    private final SessionOutputBuffer out;

    public IdentityOutputStream(SessionOutputBuffer r3) {
        this.closed = false;
        if (r3 == null) goto L7;
        this.out = r3;
        return;
    L7:
        throw new IllegalArgumentException("Session output buffer may not be null");
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed == true) goto L6;
        this.closed = true;
        this.out.flush();
        return;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) throws IOException {
        if (this.closed == true) goto L7;
        this.out.write(r3, r4, r5);
        return;
    L7:
        throw new IOException("Attempted write to closed stream.");
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3) throws IOException {
        write(r3, 0, r3.length);
    }

    @Override // java.io.OutputStream
    public void write(int r3) throws IOException {
        if (this.closed == true) goto L7;
        this.out.write(r3);
        return;
    L7:
        throw new IOException("Attempted write to closed stream.");
    }
}
