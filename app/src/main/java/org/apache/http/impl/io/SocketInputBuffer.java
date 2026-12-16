package org.apache.http.impl.io;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import org.apache.http.io.EofSensor;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public class SocketInputBuffer extends AbstractSessionInputBuffer implements EofSensor {
    private static final Class SOCKET_TIMEOUT_CLASS = null;
    private boolean eof;
    private final Socket socket;

    static {
        SOCKET_TIMEOUT_CLASS = SocketTimeoutExceptionClass();
    }

    public SocketInputBuffer(Socket r3, int r4, HttpParams r5) throws IOException {
        if (r3 == null) goto L13;
        this.socket = r3;
        this.eof = false;
        if (r4 >= 0) goto L8;
        r4 = r3.getReceiveBufferSize();
    L8:
        if (r4 >= 1024) goto L10;
        r4 = 1024;
    L10:
        init(r3.getInputStream(), r4, r5);
        return;
    L13:
        throw new IllegalArgumentException("Socket may not be null");
    }

    private static Class SocketTimeoutExceptionClass() {
        return Class.forName("java.net.SocketTimeoutException");
    L4:
        return null;
    }

    private static boolean isSocketTimeoutException(InterruptedIOException r3) {
        Class r4 = SOCKET_TIMEOUT_CLASS;
        if (r4 != null) goto L5;
        return true;
    L5:
        return r4.isInstance(r3);
    }

    @Override // org.apache.http.impl.io.AbstractSessionInputBuffer
    protected int fillBuffer() throws IOException {
        int r3 = super.fillBuffer();
        if (r3 != (-1)) goto L5;
        boolean r4 = true;
    L6:
        this.eof = r4;
        return r3;
    L5:
        r4 = false;
        goto L6
    }

    @Override // org.apache.http.io.SessionInputBuffer
    public boolean isDataAvailable(int r4) throws IOException {
        boolean r3 = hasBufferedData();
        if (r3 == true) goto L17;
        int r5 = this.socket.getSoTimeout();
        this.socket.setSoTimeout(r4);     // Catch: Throwable -> L8 InterruptedIOException -> L10
        fillBuffer();     // Catch: Throwable -> L8 InterruptedIOException -> L10
        boolean r6 = hasBufferedData();     // Catch: Throwable -> L8 InterruptedIOException -> L10
        this.socket.setSoTimeout(r5);
        return r6;
    L10:
        e = move-exception;
        if (isSocketTimeoutException(e) == false) goto L14;
        this.socket.setSoTimeout(r5);
        goto L17
    L14:
        throw e;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        this.socket.setSoTimeout(r5);
        throw th;
    L17:
        return r3;
    }

    @Override // org.apache.http.io.EofSensor
    public boolean isEof() {
        return this.eof;
    }
}
