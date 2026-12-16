package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.annotation.NotThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class EofSensorInputStream extends InputStream implements ConnectionReleaseTrigger {
    private final EofSensorWatcher eofWatcher;
    private boolean selfClosed;
    protected InputStream wrappedStream;

    public EofSensorInputStream(InputStream r3, EofSensorWatcher r4) {
        if (r3 == null) goto L7;
        this.wrappedStream = r3;
        this.selfClosed = false;
        this.eofWatcher = r4;
        return;
    L7:
        throw new IllegalArgumentException("Wrapped stream may not be null.");
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    public void abortConnection() throws IOException {
        this.selfClosed = true;
        checkAbort();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (isReadAllowed() == true) goto L11;
        return 0;
    L11:
        return this.wrappedStream.available();
    L6:
        e = move-exception;
        checkAbort();
        throw e;
    }

    protected void checkAbort() throws IOException {
        InputStream r3 = this.wrappedStream;
        if (r3 != null) goto L18;
        return;
    L18:
        EofSensorWatcher r4 = this.eofWatcher;     // Catch: Throwable -> L8
        if (r4 == null) goto L10;
        boolean r5 = r4.streamAbort(r3);     // Catch: Throwable -> L8
    L11:
        if (r5 == false) goto L13;
        this.wrappedStream.close();     // Catch: Throwable -> L8
    L13:
        this.wrappedStream = null;
        return;
    L10:
        r5 = true;
    L8:
        th = move-exception;
        this.wrappedStream = null;
        throw th;
    }

    protected void checkClose() throws IOException {
        InputStream r3 = this.wrappedStream;
        if (r3 != null) goto L18;
        return;
    L18:
        EofSensorWatcher r4 = this.eofWatcher;     // Catch: Throwable -> L8
        if (r4 == null) goto L10;
        boolean r5 = r4.streamClosed(r3);     // Catch: Throwable -> L8
    L11:
        if (r5 == false) goto L13;
        this.wrappedStream.close();     // Catch: Throwable -> L8
    L13:
        this.wrappedStream = null;
        return;
    L10:
        r5 = true;
    L8:
        th = move-exception;
        this.wrappedStream = null;
        throw th;
    }

    protected void checkEOF(int r3) throws IOException {
        InputStream r4 = this.wrappedStream;
        if (r4 == null) goto L18;
        if (r3 < 0) goto L19;
        return;
    L19:
        EofSensorWatcher r5 = this.eofWatcher;     // Catch: Throwable -> L9
        if (r5 == null) goto L11;
        boolean r6 = r5.eofDetected(r4);     // Catch: Throwable -> L9
    L12:
        if (r6 == false) goto L14;
        this.wrappedStream.close();     // Catch: Throwable -> L9
    L14:
        this.wrappedStream = null;
        return;
    L11:
        r6 = true;
    L9:
        th = move-exception;
        this.wrappedStream = null;
        throw th;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.selfClosed = true;
        checkClose();
    }

    protected boolean isReadAllowed() throws IOException {
        if (this.selfClosed == true) goto L11;
        if (this.wrappedStream == null) goto L8;
        return true;
    L8:
        return false;
    L11:
        throw new IOException("Attempted read on closed stream.");
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (isReadAllowed() == true) goto L11;
        return -1;
    L11:
        int r3 = this.wrappedStream.read();     // Catch: IOException -> L6
        checkEOF(r3);     // Catch: IOException -> L6
        return r3;
    L6:
        e = move-exception;
        checkAbort();
        throw e;
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    public void releaseConnection() throws IOException {
        close();
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) throws IOException {
        if (isReadAllowed() == true) goto L11;
        return -1;
    L11:
        int r6 = this.wrappedStream.read(r3, r4, r5);     // Catch: IOException -> L6
        checkEOF(r6);     // Catch: IOException -> L6
        return r6;
    L6:
        e = move-exception;
        checkAbort();
        throw e;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) throws IOException {
        if (isReadAllowed() == true) goto L11;
        return -1;
    L11:
        int r4 = this.wrappedStream.read(r3);     // Catch: IOException -> L6
        checkEOF(r4);     // Catch: IOException -> L6
        return r4;
    L6:
        e = move-exception;
        checkAbort();
        throw e;
    }
}
